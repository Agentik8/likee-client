# sign2 first-stage dispatcher input provenance — 2026-12-22

## Caller contract at 0x242e2–0x242ea

The call into the flattened dispatcher `0x24d98` is not passed a pointer to a static string literal.

At `0x242e2`, the caller performs a PC-relative literal load. The 32-bit literal at `0x24634` is `0x0003175c` (the disassembler renders those literal bytes as an instruction because they are embedded in the code region). The following `add r1, pc` uses the Thumb PC value `0x242e8`, yielding:

`0x242e8 + 0x3175c = 0x55a44`.

ELF section metadata places `0x55a44` inside `.bss` (`.bss` begins at `0x55908`). Thus the dispatcher receives the address of a mutable global storage object at `0x55a44`, not a `.rodata` C string.

The call arguments are:
- `r0 = sp + 0x18`: destination compact-string/result object;
- `r1 = 0x55a44`: address of the mutable global object in `.bss`;
- `r2 = sp + 0x0c`: local descriptor prepared by the caller.

The local descriptor setup on the active path writes `0x31` at `sp+0x0c` and `0x20` at `sp+0x10`. On the alternate allocation path, the caller allocates 0x30 bytes and copies two 16-byte constant blocks before the call. The semantic meaning of those fields/blocks is not yet resolved.

## Dispatcher observations

At entry, `0x24d98` saves the destination, descriptor pointer, and global-object address in its large stack frame. Its flattened state machine contains branches that dereference the object at the saved global address; for example, one state reads the byte at object offset `+0` and a word at `+4`, then stores derived data into its local working structure.

This confirms the first-stage input is an object/state descriptor whose contents are populated elsewhere at runtime. It is not possible to reconstruct its actual bytes from the static literal pool alone. The `.bss` address is a location, not the contents of the object.

## Consequence for recovery

The remaining first-stage problem is now more specific: identify the initializer/writer for the global object at `0x55a44`, then map the selected state-machine transitions in `0x24d98` to the resulting compact-string bytes. Searching for the address and its aliases, plus the object initialization path, is more productive than searching for a presumed hardcoded input string.

No claim is made that the global object is itself a key or secret. No runtime execution or dynamic memory inspection was performed.
