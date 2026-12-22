# sign2 two-call input-equivalence and statefulness boundary — 2026-12-22

## Corrected premise

The previous withdrawal of the same-global-input premise was based on a byte-order error. The raw literal at `0x23830) is `16 23 03 00` = little-endian `0x00032316`, not `0x00031623`. Thus the first call at `0x23730) computes:

```
0x2372e + 0x32316 = 0x55a44
```

The second call at `0x23ed8) independently computes `0x55a44`, and the branch call at `0x242ea` also computes `0x55a44`.

The two principal calls also construct their pointer-backed 48-byte descriptors from the same visible local source block on the documented path.

## What is established

- Both principal calls pass the same second-argument object pointer, `0x55a44`.
- Both use the same visible 48-byte descriptor source and matching descriptor layout.
- `0x55a44` is the global object initialized by constructor `0x24704` and populated from `assets/libwbtable` through parser `0x24754).

## What is not established

- That the flattened state machine traverses identical internal branches for both invocations.
- That no call-specific counter, output pointer, local state, or mode flag changes the generated result.
- That the generated tagged objects or provider spans are byte-for-byte equal.
- That the final `sign2` output is identical across repeated calls.

Therefore, the static evidence supports a same-global-input comparison, but not a proof of output equality or statelessness. No runtime execution or signature-vector validation was performed.

Full instruction/literal arithmetic: [sign2 generator global-address endianness correction](sign2-generator-global-address-endianness-correction-2026-12-22.md).