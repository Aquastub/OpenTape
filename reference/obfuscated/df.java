package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class df {
    public static final double s = (Math.log(3.700000047683716d) * 80.0d) / 135.0d;
    public final MainActivity a;
    public CameraManager b;
    public String c;
    public CameraDevice d;
    public CameraCharacteristics e;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public float i = 1.0f;
    public float j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public float k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public boolean l = false;
    public float m = 15.0f;
    public final Handler n = new Handler(Looper.getMainLooper());
    public boolean o = false;
    public boolean p = false;
    public final ab q = new ab(this, 1);
    public int r = 0;

    public df(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public final boolean a() {
        MainActivity mainActivity = this.a;
        if (!mainActivity.I0 && !this.l && !mainActivity.I()) {
            if (this.b == null) {
                this.b = (CameraManager) this.a.getSystemService("camera");
            }
            ff e = hf.e(this.a, this.f, j());
            if (e != null) {
                if (!e.a.equals(this.c)) {
                    this.a.W();
                    return true;
                }
                float f = e.b;
                boolean z = f != this.i;
                this.i = f;
                b();
                af O = this.a.O();
                if (O != null) {
                    if (z) {
                        O.U0 = new o4(this, 5);
                        return true;
                    }
                    O.U0 = null;
                    return false;
                }
            }
        }
        return false;
    }

    public final void b() {
        af O = this.a.O();
        if (O == null) {
            return;
        }
        c(O);
        float k = k(this.m);
        if (Float.isNaN(k) || k <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        O.k1 = null;
        O.S0 = k;
        O.a0(false);
    }

    public final void c(af afVar) {
        float f = this.i;
        float f2 = f * 1.0f;
        float f3 = f < 1.0f ? 0.99f : 2.0f;
        if (f2 == this.j && f3 == this.k) {
            return;
        }
        this.j = f2;
        this.k = f3;
        afVar.getClass();
        afVar.Q0 = f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f2 : 1.0f;
        if (f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f3 = Float.MAX_VALUE;
        }
        afVar.P0 = f3;
        afVar.a0(false);
    }

    public final void d() {
        try {
            CameraCharacteristics cameraCharacteristics = this.e;
            if (cameraCharacteristics != null) {
                Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                boolean z = bool != null && bool.booleanValue();
                this.h = z;
                if (!z) {
                    this.g = false;
                }
                MainActivity mainActivity = this.a;
                Objects.requireNonNull(mainActivity);
                mainActivity.runOnUiThread(new bf(mainActivity, 0));
            }
        } catch (Exception e) {
            oi1.L("CameraController", "Lettura di FLASH_INFO_AVAILABLE fallita", e);
            this.h = false;
        }
    }

    public final float e(float f) {
        float log = (float) (((Math.log(f / (this.i * 1.0f)) / Math.log(3.700000047683716d)) * 135.0d) + 15.0d);
        if (log > 149.99f) {
            return 150.0f;
        }
        if (log < 15.01f) {
            return 15.0f;
        }
        return log;
    }

    public final boolean f() {
        ff e;
        if (this.c == null || j() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || (e = hf.e(this.a, this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) == null || e.a.equals(this.c)) {
            return false;
        }
        p5.a("Lens " + this.c + " not openable, falling back to " + e.a);
        String str = this.c;
        synchronized (hf.class) {
            if (str != null) {
                if (hf.e.add(str)) {
                    Log.w("CamLens", "camera " + str + " non apribile: esclusa dalla scelta della lente");
                }
            }
        }
        this.a.W();
        return true;
    }

    public final void g(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        MainActivity mainActivity = this.a;
        mainActivity.L1 = z;
        mainActivity.j();
        if (z) {
            return;
        }
        mainActivity.p();
    }

    public final void h(boolean z) {
        af O = this.a.O();
        if (O == null) {
            return;
        }
        try {
            O.V(z);
            Bundle bundle = new Bundle();
            bundle.putString("flash_state", z ? "on" : "off");
            TapeeApp.u.b(bundle, "flash_toggled");
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error ");
            sb.append(z ? "starting" : "stopping");
            sb.append(" flash: ");
            sb.append(e.getMessage());
            Log.e("Flash", sb.toString());
        }
    }

    public final void i(int i) {
        vn1 vn1Var = this.a.N0;
        vn1Var.getClass();
        vn1Var.d = i > 0 ? 1 : i < 0 ? -1 : 0;
    }

    public final float j() {
        f20 c;
        MainActivity mainActivity = this.a;
        return (mainActivity.I0 || (c = j20.c(mainActivity.V0)) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : c.k;
    }

    public final float k(float f) {
        return (float) (Math.pow(3.700000047683716d, (f - 15.0f) / 135.0f) * this.i * 1.0f);
    }

    public final void l(boolean z) {
        this.n.removeCallbacks(this.q);
        float f = this.m;
        boolean z2 = !z ? f <= 15.0f : f >= 150.0f;
        af O = this.a.O();
        boolean z3 = z && z2 && O != null;
        this.o = z3;
        boolean z4 = (z || !z2 || O == null) ? false : true;
        this.p = z4;
        i(z3 ? 1 : z4 ? -1 : 0);
        if (this.o || this.p) {
            c(O);
            float k = k(this.m);
            double d = s;
            if (!z) {
                d = -d;
            }
            double d2 = d;
            float k2 = k(15.0f);
            float k3 = k(150.0f);
            O.getClass();
            if (!Float.isNaN(k) && k > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                O.k1 = new ze(System.nanoTime(), Long.MAX_VALUE, k, d2, k2, k3);
                O.S0 = k;
                O.a0(false);
            }
            this.n.post(this.q);
        }
    }

    public final void m() {
        boolean z = this.o || this.p;
        this.o = false;
        this.p = false;
        this.n.removeCallbacks(this.q);
        i(0);
        MainActivity mainActivity = this.a;
        af O = mainActivity.O();
        if (!z || O == null) {
            return;
        }
        float e = e(O.N());
        this.m = e;
        mainActivity.V((e - 15.0f) / 135.0f);
    }
}
