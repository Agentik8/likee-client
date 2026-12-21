# sign2 provider-table cross-reference — 2026-12-22

## Confirmed selection in the sign2 core

The call at `0x238cc` in the core rooted at `0x234b0` invokes `0x2be9c(4)`.

`0x2be9c` is a six-entry pointer-table accessor:
- it rejects indices greater than 5;
- loads the table base using a PC-relative literal;
- returns the pointer at `table[index]`.

Resolving the Thumb PC-relative arithmetic gives table base `0x54234`. Entry 4 is `0x5430c`.

The object at `0x5430c` contains:
- metadata words `7`, `0x6623`, `0x30`, `0x80`;
- method pointers at offsets `+0x10` through `+0x2c`.

In particular, its method pointer at offset `+0x20` is `0x2cc3f` (Thumb entry `0x2cc3e`).

## Adapter call path

Immediately after `0x2be9c(4)`, the sign2 core passes the returned descriptor to `0x2c0f4`.

`0x2c0f4`:
1. loads the method pointer from descriptor offset `+0x20`;
2. calls it indirectly to create/obtain a context;
3. later loads a method pointer from another interface object at offset `+0x14`;
4. invokes that method indirectly with the context, input buffer and length.

The descriptor method at `0x2cc3f` enters `0x2cc3e`, which allocates a `0xd8`-byte context and initializes it through `0x30b70`.

Other adjacent descriptor entries resolve to short trampolines:
- `0x2cc31` → `0x31638` (digest update routine);
- `0x2cc35` → `0x316d6` (digest finalization routine);
- `0x2cc39` → `0x31948` with selector 1;
- `0x2cc2b` and `0x2cc71` → `0x30b98` with different mode arguments;
- `0x2cc6d` → `0x30b86`.

Taken together, the selected descriptor is a SHA-384-family digest provider interface used by the sign2 core. The exact semantic names of every descriptor slot are not established solely by this table.

## Important separation from the 0x2bd3c callback

The `0x2bd3c` function pointer is installed through a different path:
- a GOT load at `0x20920–0x20928`;
- passed to `0x2b7bc`;
- stored by `0x2b694` at object offset `+312`;
- later invoked indirectly by `0x2b714`.

The sign2 provider table entry 4 does **not** contain `0x2bd3c`; its descriptor methods point into the `0x2cc..` trampoline group and the SHA-384 implementation routines.

Therefore, the newly mapped sign2 provider selection does not yet connect the separate `0x2bd3c` accumulator callback to the sign2 output. The callback may be used elsewhere in the native library; a further caller/data-flow edge is required before attributing it to the final sign2 result.

## Evidence and limits

- `0x238cc`: sign2 core requests provider index 4.
- `0x2be9c`: pointer-table accessor.
- `0x54234 + 4*4 = 0x54244`: entry 4 points to `0x5430c`.
- `0x5430c`: descriptor and method-pointer table.
- `0x2390e`: adapter call from the sign2 core to `0x2c0f4`.
- `0x2c0f4`: invokes descriptor method at `+0x20` and a supplied interface method at `+0x14`.
- `0x2cc3e`: allocates a `0xd8)-byte context.
- `0x2cc30` / `0x2cc34`: trampolines to digest update/finalization routines.

Static ELF/Thumb disassembly only. No runtime execution or dynamic validation was performed.
