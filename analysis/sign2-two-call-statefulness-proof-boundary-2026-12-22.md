# Superseded: sign2 two-call statefulness boundary — 2026-12-22

The previous version incorrectly stated that both top-level calls to `0x24d98` pass the same global second argument. Raw Thumb instruction/literal arithmetic shows they do not:

- first call at `0x23730`: `r1 = 0x54d51`;
- second call at `0x23ed8`: `r1 = 0x55a44`.

Both calls construct a pointer-backed tagged descriptor with tag `0x41` and length `0x30` (48), but the second argument is different. The first pointer resolves into the ELF `.relro_padding` NOBITS range; its object layout and initialization are unresolved. The second pointer is the asset-backed `libwbtable` global object.

Therefore, the earlier identical-input comparison is invalid. It remains unproven whether the generated outputs are equal or different. The exact instruction calculations and corrected provenance are documented in:

- [Top-level generator inputs correction](sign2-top-level-generator-inputs-correction-2026-12-22.md)
- [Global object address reconciliation](sign2-global-address-reconciliation-2026-12-22.md)

The next static target is the first-call object at `0x54d51`: identify its initializer/relocations and map the fields read by `0x24d98`. Do not normalize its odd address or assign it a semantic label without further evidence.

No runtime execution or signature-vector validation was performed.
