// Frida probe for the Likee 5.52.1 ARM32 libexchangekey.so.
// Logs lengths/pointers only. It deliberately does NOT dump configured bytes,
// tokens, key material, request bodies, or signature contents.
'use strict';

function safe(fn) {
  try { return fn(); } catch (e) { return 'unavailable: ' + e; }
}

function describeConfig(base, label) {
  const slot = base.add(0x559d4); // ELF global object y.37
  const descriptor = safe(() => slot.readPointer());
  if (typeof descriptor === 'string') {
    console.log('[sign2] ' + label + ' y.37=' + descriptor);
    return;
  }
  if (descriptor.isNull()) {
    console.log('[sign2] ' + label + ' y.37=null');
    return;
  }
  const mode = safe(() => descriptor.readU8());
  const length = safe(() => descriptor.add(4).readU32());
  const data = safe(() => descriptor.add(8).readPointer());
  console.log('[sign2] ' + label +
    ' y.37=' + descriptor +
    ' mode=' + mode +
    ' configuredLength=' + length +
    ' dataPtr=' + data);
}

function install() {
  const base = Module.findBaseAddress('libexchangekey.so');
  if (base === null) {
    console.log('[sign2] libexchangekey.so not loaded yet; retrying');
    setTimeout(install, 500);
    return;
  }

  console.log('[sign2] module base=' + base);

  // SignUtil.setContext(Context), JNI entry (Thumb).
  Interceptor.attach(base.add(0x129bd), {
    onEnter() { console.log('[sign2] setContext entered'); },
    onLeave() { describeConfig(base, 'after setContext'); }
  });

  // std::call_once initializer passed by sign2 (Thumb function pointer).
  Interceptor.attach(base.add(0x24635), {
    onEnter() { console.log('[sign2] lazy initializer entered'); },
    onLeave() { describeConfig(base, 'after lazy initializer'); }
  });

  // Native sign2 core ABI: (inputLength, inputPtr, outputLengthPtr, outputPtrPtr).
  Interceptor.attach(base.add(0x234b1), {
    onEnter(args) {
      this.outLength = args[2];
      this.outPointer = args[3];
      console.log('[sign2] core enter inputLength=' + args[0].toInt32() +
        ' inputPtr=' + args[1]);
      describeConfig(base, 'at sign2 entry');
    },
    onLeave() {
      const outLen = safe(() => this.outLength.readU32());
      const outPtr = safe(() => this.outPointer.readPointer());
      console.log('[sign2] core leave outputLength=' + outLen +
        ' outputPtr=' + outPtr);
    }
  });
}

setImmediate(install);
