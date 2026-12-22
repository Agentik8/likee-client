# sign2 two-call comparison: what static evidence does and does not prove — 2026-12-22

## Confirmed common inputs

The core `0x234b0` contains two calls to `0x24d98`:
- first call at `0x23730`, output object `r4`;
- second call at `0x23ed8`, output object `r9`.

Both call sites pass the same resolved global address `0x55a42` as the generator's second argument. Both construct a pointer-backed tagged descriptor with tag `0x41` and length `0x30` (48), copying from the same local 48-byte source block in the visible path.

The global object is initialized through `std::__call_once` and populated from the `libwbtable` asset. The parser copies the full 0x55400-byte payload into its backing allocation.

## Important distinction: common table input is not proof of statelessness

The evidence establishes identical call-site arguments in the visible path, but it does not yet establish byte-identical generated outputs.

To prove equality, all of the following must be shown:
1. the 48-byte descriptor payload is identical at both calls on every active branch;
2. every mutable state read by `0x24d98` is identical at entry;
3. no state is changed by the first invocation that affects the second;
4. no external source (randomness, time, thread-local state, or another global) influences the result.

The current reports do not contain a complete read/write set for the flattened dispatcher. Therefore neither “the outputs must be equal” nor “the outputs differ because the generator is stateful” is currently justified.

## What is known about the table object

The one-time initialization path proves that sign2 ensures the asset-backed table object is initialized before the generator calls. The table bytes are read by the generator. The current evidence does not show writes to the table payload during either invocation; however, this is not a substitute for a complete alias-aware write audit of the global object.

## Separate invocation and address caution

The core also has a distinct call into `0x24d98` around `0x242ea` in the nested state-machine path. Do not conflate that call with the two top-level generator invocations at `0x23730` and `0x23ed8`. Their argument construction and downstream consumers differ.

Some earlier notes use `0x55a44` as though it were a separate global object. The verified top-level table-object base is `0x55a42`. Since `0x55a44` is numerically base+2, references using that address must be rechecked against the actual instruction's pointer arithmetic and object layout before treating it as a separate allocation or global. The address alone does not establish a second object.

## Downstream use remains asymmetric

- First generated object: decoded and passed as a variable-length span to provider adapter call `0x2390e`.
- Second generated object: decoded; when its payload length is at least 40 bytes, its first 32 bytes are passed to provider adapter call `0x2403e`.
- The second adapter call also performs a separate provider update with a caller-supplied pointer/length pair. That pair is not established as the remaining eight bytes of the 32-byte span.

## Next static proof target

Build an alias-aware read/write inventory for `0x24d98`:
- global object fields and backing payload;
- thread-local and process-global references;
- random/time/system-call references;
- all writes reachable before the two call sites;
- stack-local initialization and any intervening writes to the shared 48-byte source.

Only after that inventory can the two outputs be classified as equal, different, or conditionally equal. No runtime execution or known-vector validation was performed.
