# libwbtable ownership: getSecPass path, not proven sign2 input — 2026-12-22

## Call-chain correction

The native asset loader is not directly called by the sign2 entry point.

Static call-site inventory:
- `Java_sg_bigo_sdk_exchangekey_SignUtil_getSecPass` begins at `0x12cd0`.
- It calls `0x24128` at `0x12cf2`.
- The `libwbtable` asset-loading block (`0x24640`), constructor (`0x246d4`), and parser (`0x24754`) are inside the large `0x24128` routine.
- The only direct call site to `0x24128` in the disassembly is the call from `getSecPass` at `0x12cf2`.
- The direct sign2 JNI entry is a separate wrapper at `0x12ab0`, which dispatches into core `0x234b0`; it does not call `0x24128` directly.

This is strong evidence that the asset loader is on the `getSecPass` path. It is not evidence that the asset contents feed the sign2 digest.

## Java-side semantic context

The decompiled Java class declares `SignUtil.getSecPass()` as a native `byte[]` method.

A decompiled implementation of the message-service password provider returns:

`new String(SignUtil.getSecPass())`

This is in the message-service implementation (`mu1.a()`), not in the PCS/BRPC request-signing call path.

Therefore, the safest interpretation is:
- `libwbtable` is loaded as part of the native `getSecPass` machinery;
- `getSecPass` supplies a password/string to the message-service layer;
- a direct dependency from `libwbtable` to the sign2 output has not been established.

## Impact on the investigation

The earlier working hypothesis that `libwbtable` is a sign2 key/table source is unproven and should not be used as a premise. The 0x5400-byte prefix parser analysis remains valid as a description of the asset loader, but its relevance to sign2 is now downgraded.

The next sign2 work should follow the actual core path:
1. JNI `sign2` at `0x12ab0`;
2. core `0x234b0`;
3. provider selection through descriptor index 4;
4. the compact-string/keyed-digest call path and the provider's finalization sequence.

The `getSecPass` / `libwbtable` branch should be analyzed separately only if its output is shown to be consumed by sign2.

## Evidence boundary

The conclusion uses direct disassembly call-site references and the decompiled Java use of `getSecPass`. It does not rule out indirect shared state or a dependency through data not yet traced. No runtime execution or signature-vector validation was performed.
