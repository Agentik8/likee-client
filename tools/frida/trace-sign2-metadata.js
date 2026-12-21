// Metadata-only Frida probe for Likee 5.52.1 ARM32 libexchangekey.so.
// Does not dump input/output bytes, tokens, keys, or configured data.
'use strict';

const OFFSETS = {
  setContext: 0x129bd,   // Thumb JNI entry
  sign2Core: 0x234b1,    // Thumb entry: len, input, outLen*, outPtr*
  y37GotSlot: 0x54688    // ELF GOT relocation for global y.37
};

let installed = false;

function safe(fn) {
  try { return fn(); }
  catch (e) { return '<unavailable: ' + e + '>'; }
}

function logY37(module, label) {
  // y.37 is a symbol reached through a GOT relocation. Its semantic role
  // is not established by static evidence; do not interpret it as a
  // config descriptor or dereference its target.
  const slot = module.base.add(OFFSETS.y37GotSlot);
  const target = safe(() => slot.readPointer());
  console.log('[sign2] ' + label + ' y.37.got=' + slot + ' target=' + target);
}

function attach(module, offset, name, callbacks) {
  const address = module.base.add(offset);
  if (address.compare(module.base) < 0 ||
      address.compare(module.base.add(module.size)) >= 0) {
    console.log('[sign2] skip ' + name + ': address outside module');
    return;
  }
  try {
    Interceptor.attach(address, callbacks);
    console.log('[sign2] hooked ' + name + ' at ' + address);
  } catch (e) {
    console.log('[sign2] failed to hook ' + name + ': ' + e);
  }
}

function install(module) {
  if (installed) return;
  if (Process.arch !== 'arm') {
    console.log('[sign2] unsupported architecture: ' + Process.arch +
      '; expected 32-bit ARM');
    return;
  }
  installed = true;
  console.log('[sign2] module=' + module.name + ' base=' + module.base +
    ' size=0x' + module.size.toString(16));

  attach(module, OFFSETS.setContext, 'SignUtil.setContext', {
    onEnter() { console.log('[sign2] setContext entered'); },
    onLeave() { logY37(module, 'after setContext'); }
  });

  attach(module, OFFSETS.sign2Core, 'sign2 core', {
    onEnter(args) {
      this.outLength = args[2];
      this.outPointer = args[3];
      console.log('[sign2] core enter inputLength=' + args[0].toInt32());
      logY37(module, 'at sign2 entry');
    },
    onLeave() {
      const length = safe(() => this.outLength.readU32());
      const pointer = safe(() => this.outPointer.readPointer());
      console.log('[sign2] core leave outputLength=' + length +
        ' outputPtr=' + pointer);
    }
  });
}

const existing = Process.findModuleByName('libexchangekey.so');
if (existing !== null) {
  install(existing);
} else {
  console.log('[sign2] waiting for libexchangekey.so');
  Process.attachModuleObserver({
    onAdded(module) {
      if (module.name === 'libexchangekey.so') install(module);
    }
  });
}
