# Trace Titan ProtoX provider selection

This file triggers a focused static Smali export for the Titan `qtd` factory, its `w.c(std)` implementation, and the concrete ProtoX Linkd/LBS provider construction paths.

Second pass: export `ttd`, `q5e`, `mh1`, `lh1`, `e2l` and all construction references to the ProtoX Linkd wrapper to resolve the actual `qtd.o()` implementation and the `isEnableProtoX` branch.

Third pass: export `cas`, `tip`, `e2l`, `ProtoXImpl`, `ProtoXIpcUiImpl`, `g2l`, and `el0` to trace the ProtoX enablement flag, process-type source, and concrete `qtd.o()` provider construction.


Additional trace requested: resolve `use_protox_config` lookup source and the `tip.r()` process-type construction path.


Fourth pass: commit both generated reports atomically; inspect exact config lookup, process type construction, and actual transport injection.
