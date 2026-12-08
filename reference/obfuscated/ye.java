package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ye extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ af a;

    public ye(af afVar) {
        this.a = afVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        Rect rect;
        CaptureResult.Key key;
        af afVar = this.a;
        afVar.w0 = 0;
        if (afVar.Q()) {
            Float f = null;
            if (!afVar.R0 || Build.VERSION.SDK_INT < 30) {
                rect = (Rect) totalCaptureResult.get(CaptureResult.SCALER_CROP_REGION);
            } else {
                key = CaptureResult.CONTROL_ZOOM_RATIO;
                f = (Float) totalCaptureResult.get(key);
                rect = null;
            }
            float E = af.E(afVar, f, rect);
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (E <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || l == null) {
                return;
            }
            af.D(afVar, l.longValue(), E);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        if (this.a.v0 || captureFailure == null || captureFailure.getReason() == 1) {
            return;
        }
        af afVar = this.a;
        afVar.w0++;
        if (!afVar.x0) {
            af afVar2 = this.a;
            if (afVar2.w0 >= 5) {
                afVar2.w0 = 0;
                af.C(afVar2, cameraCaptureSession, "capture rifiutate dall'HAL");
                return;
            }
        }
        if (this.a.x0) {
            af afVar3 = this.a;
            if (afVar3.w0 >= 60) {
                afVar3.w0 = 0;
                fn0 fn0Var = afVar3.j1;
                if (fn0Var != null) {
                    fn0Var.run();
                }
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        Rect rect;
        CaptureRequest.Key key;
        af afVar = this.a;
        if (afVar.Q()) {
            Float f = null;
            if (!afVar.R0 || Build.VERSION.SDK_INT < 30) {
                rect = (Rect) captureRequest.get(CaptureRequest.SCALER_CROP_REGION);
            } else {
                key = CaptureRequest.CONTROL_ZOOM_RATIO;
                f = (Float) captureRequest.get(key);
                rect = null;
            }
            float E = af.E(afVar, f, rect);
            if (E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                af.D(afVar, j, E);
            }
        }
    }
}
