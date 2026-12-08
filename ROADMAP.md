# Roadmap
- [x] Project layout, class map, effect catalog, pipeline, camera and screen notes
- [ ] Confirm inferred names by reading call sites
- [ ] Trace GL pass order
- [ ] Find splash-to-camera and settings navigation
- [ ] Separate library resources from app resources
- [x] Recover app-facing branches from missing mixed SDK callback helpers (pass 8)
- [x] Remove direct Java references to the five requested SDKs
- [ ] Run a full Gradle Android build with Android SDK and required remaining dependencies
- [ ] Resolve any remaining type/API/resource/packaging errors from the first real build

## Build repair — Pass 9
The first external Android build exposed missing runtime dependencies, R8-renamed RecyclerView internals, and decompiler-generated duplicate bridge methods. Pass 9 adds the missing public dependencies and fixes the direct JNA/bridge issues. The remaining RecyclerView alias and Billing visibility errors are documented in `docs/repair-pass-9.md`; a successful build has not yet been demonstrated.
