# Camera and recording (first pass, from log tags and imports)

| Class | Log tag / suggested name | Role |
|---|---|---|
| af | Camera2Input | camera session feeding a SurfaceTexture |
| df | CamLens | lens selection |
| hf | CameraUtils | characteristics and stream sizes |
| n8 | (GpuFence tag) | large EGL and SurfaceTexture class, likely the GL render side |
| gp0 | MediaVideoEncoder | MediaCodec video, shares an EGL context |
| ko0 | MediaAudioEncoder | AudioRecord to MediaCodec |
| lo0 | MediaEncoder | encoder base logic |
| fp0 | MediaVideoAudioEncoder | MediaCodec, combined naming |
| so0 | (Render tag) | uses MediaMuxer |
| am1 | VideoImport | imported video through a SurfaceTexture |

Likely flow: Camera2 -> SurfaceTexture -> GL passes -> preview and encoder surface -> muxer.
The flow is inferred, not traced call by call.

GL class tree: t00 -> b30 -> fl1, ze1, aa0, oc, cr0 -> c30.
