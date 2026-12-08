# Render pipeline (first pass, from strings, imports and signatures)

| Class | Suggested name | Role (inferred) |
|---|---|---|
| c30 (extends cr0) | FilterPass | GLES20 pass with LUT loading, grain, glow, fisheye, dot crawl (log tag Filter_Pass) |
| fl1 (extends b30) | VhsPass | chroma bleed/delay, head switching, luma and chroma noise (log tag VHS_Pass) |
| ze1 (extends b30) | TemporalPass | previous frame/field, datamosh and DV block uniforms |

Parameters travel by name: f20 -> c20 -> j20.l / j20.m / ze1.S -> shader values.
Not traced yet: pass order, base classes b30 and cr0, and how shader sources are loaded.
