# sign2 byte-complement simplification and 4x4 byte permutation stage — 2026-12-22

## 1. The apparent arithmetic byte transform is exactly bitwise NOT

The state path at `0x2557a–0x2558e` was previously recorded as:
```
t = 0x63 & ~x
u = x & 0x9c
y = (u + t) ^ 0x9c
```

The masks are complements: `0x63 ^ 0x9c = 0xff`, and the selected bit sets are disjoint. Consequently:
`(x & 0x9c) + (0x63 & ~x) = x ^ 0x63`
and:
`y = (x ^ 0x63) ^ 0x9c = x ^ 0xff = ~x`.

Exhaustive evaluation over all 256 byte values confirms `y == (x ^ 0xff)` for every input, and the mapping is a bijection.

So this stage is not a complicated nonlinear arithmetic transform: it is bytewise complement. The source byte is read from `[r6+0xc0]`; the complemented byte is staged at `[r7-0xff]`, then transferred to `r6+0x2c` at `0x26b40–0x26b44`, and later to `[r7-0x29]` at `0x253bc` before scratch-buffer writes.

## 2. A separate 16-byte substitution-and-transpose stage

At `0x2600e–0x26048`, a loop processes a 16-byte source buffer:
- source byte: `*(uint8_t*)(r10+0x0c + i)`, with `i = [r6+0x24]`;
- byte substitution: `S[x] = payload[0x25200 + x]`, using the table pointer at `r10+0x50`;
- destination position: `p(i) = ((i & 3) << 2) | (i >> 2)`;
- destination byte: `work_base[p(i)] = S[x]`;
- loop index increments and is compared with 16.

The destination permutation is the transpose of a 4×4 byte matrix under row-major indexing. For indices 0..15 it maps:
`0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15`
to:
`0,4,8,12,1,5,9,13,2,6,10,14,3,7,11,15`.

At the end of the loop, `[r6+0x14]` is set to 1. This is a distinct 16-byte pass from the later 16-lane three-table cascade; the two should not be conflated.

The 256-byte substitution table is located at payload offset `0x25200`, immediately before the three 64-KiB Latin-square tables beginning at `0x25400`. This report does not assign a standard cipher name to it.

## 3. Scratch-buffer write index is state-derived

The first scratch indexed-write setup at `0x2523e–0x2524c` loads the current state value `[r6+0x10]` and stores it as `[r7-0x34]`; it separately clears `[r6+0x28]`.

The later write path uses `[r7-0x30]` as the scratch index. At `0x25afc`, that index is loaded from `[r6+0x28]`. Another state at `0x26ad0` copies `r10+0x84` into `[r6+0x28]`. The value `r10+0x84` is incremented from the previous scratch index at `0x25d40–0x25d46`.

This confirms the index is carried through the flattened state machine. It is not safe to assume a simple sequential 0..7 fill without reconstructing the state predicates and loop exits.

## 4. Outer record index arithmetic

At `0x26ae6–0x26b2c`, a transformed value derived from `[r6+0x14]` is reduced using reciprocal multiplication by `0x38e38e39), followed by quotient-times-nine subtraction. This implements a remainder by 9 for the transformed operand, not necessarily for the original counter. The exact preceding transform is a sequence of bitwise operations with constant `0x5d8e97c2` and must be retained when modeling the record index.

## 5. Confirmed vs unresolved

Confirmed:
- the earlier arithmetic byte expression simplifies exactly to bitwise NOT;
- the 16-byte substitution pass uses a 256-byte table at payload+0x25200;
- that pass transposes a 4×4 byte layout;
- it is distinct from the later 3-table, 16-lane pass;
- scratch writes use a state-carried index.

Unresolved:
- the semantic meaning and producer of the 16-byte source buffer at `r10+0x0c`;
- full control-flow predicates governing scratch indices and all eight bytes;
- the complete relationship between the 16-byte passes, generated work records, and provider inputs;
- final signature reproduction and known-vector validation.

No runtime execution was performed.
