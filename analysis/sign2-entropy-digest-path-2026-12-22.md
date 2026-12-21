# sign2 entropy segment and digest path — 2026-12-22

This addendum is based on a fresh disassembly review of artifact `17478812944`, especially Thumb ranges `0x2bbd8–0x2be92`, `0x2bc7c–0x2bd3a`, and `0x2bd3c–0x2be46`.

## Confirmed callback read size: 128 bytes

In `0x2bc7c`, the iterator prepares callback arguments:

- `r0`: callback pointer from record +0;
- `r1`: 128-byte scratch buffer;
- `r2 = 0x80`: scratch capacity / callback requested byte count;
- `r3`: pointer to produced-length slot.

The registered callback at `0x2be48` copies `r2` to its local requested-count register, then calls `fread(destination, 1, requested_count, FILE*)`. The file path is `/dev/urandom`; mode is `rb`. It succeeds only when the returned byte count equals the requested count and writes that count to the produced-length slot.

Therefore, the observed callback reads exactly 128 random bytes on a successful invocation. The record's +0x0c literal `0x20` is not the fread count in this path. Its exact meaning remains unresolved.

## How those 128 bytes enter the digest

The iterator passes the produced buffer, record index, and produced length to `0x2bbd8`.

For input lengths at least 65 bytes, `0x2bbd8`:

1. invokes `0x31948(input, length, temp64, 0)`;
2. receives a 64-byte custom-IV SHA-512-width digest;
3. changes the effective data length to 64 and points at that digest;
4. writes a two-byte frame consisting of the one-byte record index and one-byte effective length;
5. updates the accumulator digest context with those two framing bytes, then with the 64-byte transformed data.

For the registered entropy callback, this means the observed segment is incorporated as:

`tag = 0x00`, `length = 0x40`, `payload = CustomIVHash64(random_128_bytes)`.

The custom-IV hash is the helper previously mapped at `0x31948`; its 64-byte output is not the raw entropy and the two framing bytes are part of the accumulator input.

## Accumulator finalization helper

`0x2bd3c` accepts an accumulator object, caller output pointer, and requested output length. It rejects requested lengths above 64. It repeatedly invokes `0x2bc7c` (up to 0x101 iterations), then finalizes the accumulator digest context at object offset +8 into a 64-byte temporary buffer.

After successful finalization, it resets the digest context, updates it with a 64-byte zero block, applies custom-IV helper `0x31948` in place to that block (variant 0), resets per-record running offsets, and copies the requested number of bytes from the temporary 64-byte result to the caller's output.

This establishes the internal order of operations. It does not yet prove that this helper's output is the final Java-visible `sign2` output: the surrounding flattened dispatcher and interface call path still need to be tied together with an unambiguous data-flow trace.

## Corrections and limits

- The successful entropy read is 128 bytes, not 32 bytes.
- The record field +0x0c contains 32, but this value is not passed as the callback's fread count in the observed iterator path.
- The random segment is transformed to 64 bytes using custom-IV SHA-512-width hashing, then framed with tag and effective length before accumulator update.
- No HMAC construction has been demonstrated.
- No secret key, token, or credential has been identified as the source of the entropy bytes.
- The connection between `0x2bd3c`'s output and the complete `sign2` return buffer remains unresolved.

No Android application source was changed, and no APK was built.
