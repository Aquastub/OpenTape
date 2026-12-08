# Class map (first pass, based on strings and signatures)

| Obfuscated | Suggested name | Evidence | Confidence |
|---|---|---|---|
| j20 | EffectCatalog | effect ids and names (B-Tape, Chewed, Composite, Bad Cable) | high |
| f20 | EffectDef | built as (id, display name) inside j20 | high |
| z4 | AdsManager | its own log tag is AdsManager | high |
| fz | ProAccess | pro_access_active, owned_products | medium |
| bf | MainActivityRunnables | synthetic Runnable merged by R8; not one real class | high |

z, i, r0, f, a, b and similar look like Kotlin or AndroidX internals: leave them. Their usage counts may be inflated by local names.
Names are not applied to the code yet.
