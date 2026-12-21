# sign2 segment-registration clarification — 2026-12-22

This note records a fresh instruction-level re-read of the native disassembly in artifact `17478812944` (`profile-exchangekey-disassembly-thumb.txt`).

## Registration is a one-time singleton initialization

The only direct call to `0x2bb88` in the Thumb disassembly is at `0x20754`. It occurs inside a guarded, mutex-protected initialization path:

- the caller checks a byte-valued initialized flag;
- acquires a mutex;
- checks the flag again;
- sets the flag;
- passes a global object pointer to `0x2bb88`.

This is materially different from saying that arbitrary callers repeatedly append many unrelated segment sources. In the observed registration path, the global accumulator is initialized once and one callback record is installed.

## Exact record written by 0x2bb88

The helper clears the accumulator count at `+0xe0`, clears the 20-record area at `+0xe4` (0x190 bytes), resets digest state at `+8`, and clears status at offset 0. It then writes one record:

| Record offset | Value |
|---|---|
| +0x00 | callback pointer loaded through GOT/relocation |
| +0x04 | zero context |
| +0x08 | zero running offset |
| +0x0c | literal 0x20 (32) |
| +0x10 | literal 1 |

The callback pointer resolves to Thumb entry `0x2be48`.

## Callback contract

At `0x2be48`, the callback receives destination, requested byte count, and output-length pointer. It opens `/dev/urandom` in `rb` mode, calls `fread(dst, 1, requested_count, fp)`, closes the stream, and succeeds only when the number of bytes read equals the requested count. On success it writes the requested count to the output-length slot; otherwise it returns the observed error value.

## Consequence for the segment iterator

The iterator `0x2bc7c` passes a 128-byte capacity to the callback. The record's +0x0c value is 32, but the callback invocation in the observed path uses the 128-byte capacity argument; the exact relationship between the 32-byte record field and the callback's requested length is not established by this call sequence alone. The field at +0x10 is tested against 1 and affects the iterator's local state, but its semantic name remains unknown.

The iterator frames callback output through `0x2bbd8`, using the record index as the tag. Because this initialization path registers one entropy callback, the established fact is that a random segment participates in this accumulator. Do not generalize this to multiple independently registered callbacks without further xrefs.

## Updated interpretation boundary

This narrows the source side: the accumulator's observed registered segment is OS entropy from `/dev/urandom`, installed during one-time native initialization. It does not by itself reveal whether the random bytes are a nonce, salt, blinding input, or another internal value. It also does not identify the complete sign2 result construction.

No Android application code was changed; no signer implementation or APK was produced.
