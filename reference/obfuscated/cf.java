package defpackage;

import android.hardware.camera2.CameraDevice;
import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cf extends CameraDevice.StateCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ df b;

    public cf(df dfVar, int i) {
        this.b = dfVar;
        this.a = i;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        try {
            cameraDevice.close();
        } catch (Exception e) {
            oi1.L("CameraController", "close() dopo onDisconnected fallita", e);
        }
        df dfVar = this.b;
        if (dfVar.d == cameraDevice) {
            dfVar.d = null;
        }
        if (this.a != dfVar.r) {
            return;
        }
        dfVar.g(false);
        p5.a("Camera disconnected");
        dfVar.a.n0(false);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        try {
            cameraDevice.close();
        } catch (Exception e) {
            oi1.L("CameraController", "close() dopo onError fallita", e);
            p5.a("Camera close exception: " + e.getMessage());
        }
        df dfVar = this.b;
        if (dfVar.d == cameraDevice) {
            dfVar.d = null;
        }
        if (this.a == dfVar.r && !dfVar.f()) {
            dfVar.g(false);
            p5.a("Camera error " + i);
            dfVar.a.n0(false);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        int i = this.a;
        df dfVar = this.b;
        if (i == dfVar.r) {
            boolean z = dfVar.l;
            MainActivity mainActivity = dfVar.a;
            if (z && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                if (mainActivity.B1 == null) {
                    cameraDevice.close();
                    dfVar.g(false);
                    p5.a("No preview size on open");
                    mainActivity.n0(false);
                    return;
                }
                dfVar.d = cameraDevice;
                mainActivity.D();
                try {
                    mainActivity.S(cameraDevice);
                    dfVar.g(false);
                    dfVar.a();
                    return;
                } catch (RuntimeException e) {
                    oi1.L("CameraController", "onCameraOpened fallita", e);
                    try {
                        cameraDevice.close();
                    } catch (Exception unused) {
                    }
                    if (dfVar.d == cameraDevice) {
                        dfVar.d = null;
                    }
                    dfVar.g(false);
                    mainActivity.n0(false);
                    return;
                }
            }
        }
        cameraDevice.close();
    }
}
