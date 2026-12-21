# Runtime probe for Likee sign2 (ARM32)

This probe complements the static analysis in `docs/LIKEE_PROFILE_VIDEO_PROTOCOL.md`.
It is intentionally metadata-only: it does not dump request bodies, token values,
configured bytes, key material, or signature contents.

## Requirements

- A test device/emulator running the original Likee 5.52.1 ARM32 process.
- Frida server matching the Frida client version.
- Authorized local debugging access to that process.
- The process must load `libexchangekey.so`.
- The target must be the 32-bit ARM build inspected here; the script refuses other process architectures.

## Run

1. Start the original Likee 5.52.1 ARM32 app.
2. Run:

   ```sh
   frida -U -n video.like -l tools/frida/trace-sign2-metadata.js
   ```

3. Trigger an app action that invokes `SignUtil.sign2(byte[])`.
4. Save the console output. The probe waits for `libexchangekey.so` if it has not loaded yet, then reports which hooks were installed.

## What it records

- Entry/exit of native `setContext`.
- Entry/exit of the `std::call_once` initializer at ELF offset `0x24635`.
- The pointer, mode, configured-data length and data pointer of global `y.37` at ELF offset `0x559d4`.
- Input length and output length/pointer for native `sign2` core at ELF offset `0x234b0`.

## Limits

Offsets are for the inspected ARM32 Likee 5.52.1 `libexchangekey.so` build only.
Do not use these offsets against another ABI or app version. A missing hook or
unreadable pointer means the binary layout differs or initialization has not run;
it is not evidence that the descriptor is absent.

The probe checks that each hook address falls inside the loaded module and reports hook-installation failures. It does not recover the secret/configuration bytes. It is intended to
establish initialization order, descriptor shape and the native output contract
without collecting credentials or key material.
