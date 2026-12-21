// Metadata-only Frida probe for Likee 5.52.1 ARM32 libexchangekey.so.
// Does not dump input bytes, output bytes, tokens, keys, or configured data.
'use strict';

const OFFSETS = {
  setContext: 0x129bd,       // Thumb JNI entry
  lazyInitializer: 0x24635, // Thumb function pointer passed to call_once
  sign2Core: 0x234b1,       // Thumb entry; ABI: len, input, outLen*, outPtr*
  configGlobal: 0x559d4     // ELF virtual address of global y.37
};

let installed = false;

function safe(label, fn) {
  try { return fn(); }
  catch (e) { return '<unavailable: ' + label + ': ' + e + '>'; }
}

function readConfig(module, label) {
  const globalAddress = module.base.add(OFFSETS.configGlobal);
  const descriptor = safe('global pointer', () => globalAddress.readPointer());
  if (typeof descriptor === 'string' || descriptor === null) {
    console.log('[sign2] ' + label + ' y.37=' + descriptor);
    return;
  }
  const isNull = safe('pointer null check', () => descriptor.isNull());
  if (isNull !== false) {
    console.log('[sign2] ' + label + ' y.37=' + descriptor);
    return;
  }

  // Only metadata is read. Never dereference or print the configured bytes.
  const mode = safe('mode', () => descriptor.readU8());
  const length = safe('length', () => descriptor.add(4).readU32());
  const dataPointer = safe('data pointer', () => descriptor.add(8).readPointer());
  console.log('[sign2] ' + label +
    ' descriptor=' + descriptor +
    ' mode=' + mode +
    ' configuredLength=' + length +
    ' dataPtr=' + dataPointer);
}

function attach(module, offset, name, callbacks) {
  const address = module.base.add(offset);
  if (address.compare(module.base) < 0 ||
      address.compare(module.base.add(module.size)) >= 0) {
    console.log('[sign2] skip ' + name + ': offset outside module: ' + address);
    return;
  }
  try {
    Interceptor.attach(address, callbacks);
    console.log('[sign2] hooked ' + name + ' at ' + address);
  } catch (e) {
    console.log('[sign2] failed to hook ' + name + ' at ' + address + ': ' + e);
  }
}

function install(module) {
  if (installed) return;
  if (Process.arch !== 'arm') {
    console.log('[sign2] unsupported process architecture: ' + Process.arch +
      ' (expected 32-bit ARM)');
    return;
  }
  installed = true;
  console.log('[sign2] module=' + module.name +
    ' base=' + module.base +
    ' size=0x' + module.size.toString(16) +
    ' path=' + module.path);

  attach(module, OFFSETS.setContext, 'SignUtil.setContext', {
    onEnter() { console.log('[sign2] setContext entered'); },
    onLeave() { readConfig(module, 'after setContext'); }
  });

  attach(module, OFFSETS.lazyInitializer, 'sign2 lazy initializer', {
    onEnter() { console.log('[sign2] lazy initializer entered'); },
    onLeave() { readConfig(module, 'after lazy initializer'); }
  });

  attach(module, OFFSETS.sign2Core, 'sign2 core', {
    onEnter(args) {
      this.outLength = args[2];
      this.outPointer = args[3];
      console.log('[sign2] core enter inputLength=' + args[0].toInt32());
      readConfig(module, 'at sign2 entry');
    },
    onLeave() {
      const outLength = safe('output length', () => this.outLength.readU32());
      const outPointer = safe('output pointer', () => this.outPointer.readPointer());
      console.log('[sign2] core leave outputLength=' + outLength +
        ' outputPtr=' + outPointer);
    }
  });
}

const existing = Process.findModuleByName('libexchangekey.so');
if (existing !== null) {
  install(existing);
} else {
  console.log('[sign2] waiting for libexchangekey.so');
  const observer = Process.attachModuleObserver({
    onAdded(module) {
      if (module.name === 'libexchangekey.so') {
        install(module);
      }
    }
  });
}
