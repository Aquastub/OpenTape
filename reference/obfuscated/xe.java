package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xe extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ af a;

    public xe(af afVar) {
        this.a = afVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        if (this.a.v0) {
            return;
        }
        this.a.P();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Range Z;
        if (this.a.v0) {
            try {
                cameraCaptureSession.close();
                return;
            } catch (RuntimeException unused) {
                return;
            }
        }
        af afVar = this.a;
        afVar.r0 = cameraCaptureSession;
        try {
            afVar.W(afVar.o0);
            this.a.o0.set(CaptureRequest.CONTROL_AE_MODE, 1);
            af afVar2 = this.a;
            afVar2.G(afVar2.o0);
            af afVar3 = this.a;
            if (afVar3.K0) {
                afVar3.o0.set(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, 3);
            }
            this.a.o0.set(CaptureRequest.NOISE_REDUCTION_MODE, 1);
            this.a.o0.set(CaptureRequest.EDGE_MODE, 1);
            this.a.o0.set(CaptureRequest.COLOR_CORRECTION_ABERRATION_MODE, 1);
            this.a.o0.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
            this.a.o0.set(CaptureRequest.STATISTICS_HOT_PIXEL_MAP_MODE, Boolean.FALSE);
            this.a.o0.set(CaptureRequest.STATISTICS_LENS_SHADING_MAP_MODE, 0);
            this.a.o0.set(CaptureRequest.CONTROL_SCENE_MODE, 0);
            af afVar4 = this.a;
            Range range = afVar4.p0;
            if (range != null && (Z = afVar4.Z(range)) != null) {
                this.a.o0.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, Z);
            }
            af afVar5 = this.a;
            afVar5.o0.set(CaptureRequest.FLASH_MODE, Integer.valueOf(afVar5.q0 ? 2 : 0));
            float M = this.a.M();
            if (M > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.a.Y(M)) {
                this.a.T0 = M;
            }
            CaptureRequest build = this.a.o0.build();
            af afVar6 = this.a;
            cameraCaptureSession.setRepeatingRequest(build, afVar6.o1, afVar6.m0);
            if (this.a.c0()) {
                return;
            }
            this.a.O(0.5f, 0.5f);
        } catch (CameraAccessException | IllegalStateException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            af.C(this.a, cameraCaptureSession, e2.getMessage());
        } catch (RuntimeException e3) {
            e3.printStackTrace();
        }
    }
}
