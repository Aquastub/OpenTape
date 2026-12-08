package defpackage;

import android.content.Context;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class o01 extends t00 {
    public volatile gp0 W;
    public gp0 X;
    public volatile int Y;
    public so0 Z;
    public final boolean a0;
    public final boolean b0;
    public String c0;
    public kn0 d0;
    public vn1 e0;
    public Uri g0;
    public Context h0;
    public volatile cn0 j0;
    public volatile fp0 k0;
    public volatile cn0 l0;
    public volatile n4 m0;
    public volatile cn0 n0;
    public volatile ko0 q0;
    public int f0 = 30;
    public long i0 = 0;
    public long o0 = -1;
    public long p0 = -1;
    public final u70 r0 = new u70(this, 12);

    public o01(boolean z, boolean z2, String str) {
        this.c0 = str;
        this.a0 = z;
        this.b0 = z2;
        r(6);
    }

    public final void C() {
        e21 e21Var;
        gp0 gp0Var = this.W;
        if (gp0Var == null || (e21Var = gp0Var.E) == null) {
            return;
        }
        synchronized (e21Var.p) {
            int i = 0;
            while (true) {
                n8[] n8VarArr = e21Var.A;
                if (i < n8VarArr.length) {
                    n8 n8Var = n8VarArr[i];
                    if (n8Var != null) {
                        n8Var.R();
                        e21Var.A[i] = null;
                    }
                    i++;
                } else {
                    e21Var.B = 0;
                    e21Var.C = 0;
                }
            }
        }
    }

    public final boolean D() {
        so0 so0Var = this.Z;
        return so0Var != null && so0Var.c();
    }

    public final void E() {
        long j;
        so0 so0Var = this.Z;
        if (so0Var != null) {
            if (so0Var.c()) {
                Log.d("RecordableRender", "stopRecording: frames dropped for back-pressure: " + this.Y);
            }
            so0 so0Var2 = this.Z;
            synchronized (so0Var2) {
                try {
                    if (!so0Var2.f) {
                        so0Var2.f = true;
                        gp0 gp0Var = so0Var2.g;
                        if (gp0Var != null) {
                            gp0Var.i();
                        }
                        so0Var2.g = null;
                        lo0 lo0Var = so0Var2.h;
                        if (lo0Var != null) {
                            lo0Var.i();
                        }
                        so0Var2.h = null;
                        kn0 kn0Var = so0Var2.j;
                        if (kn0Var != null) {
                            Log.i("Recording", "Stopped recording");
                            if (p5.a > 0) {
                                j = (SystemClock.elapsedRealtime() - p5.a) / 1000;
                                p5.a = 0L;
                            } else {
                                j = 0;
                            }
                            String str = j < 5 ? "0_5s" : j < 15 ? "5_15s" : j < 30 ? "15_30s" : j < 60 ? "30_60s" : "60s_plus";
                            Bundle bundle = new Bundle();
                            bundle.putLong("duration_seconds", j);
                            bundle.putString("duration_bucket", str);
                            TapeeApp.u.b(bundle, "recording_stop");
                            kn0Var.a.runOnUiThread(new mn0(kn0Var, 0));
                        }
                    }
                } finally {
                }
            }
        }
        this.k0 = null;
        this.q0 = null;
        this.g0 = null;
        this.i0 = 0L;
        this.j0 = null;
        this.l0 = null;
        this.m0 = null;
        this.n0 = null;
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        C();
        this.X = null;
        super.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    @Override // defpackage.t00, defpackage.g90
    public final void e() {
        long j;
        ?? r16;
        int i;
        long j2;
        long nanoTime;
        long j3;
        long j4;
        gp0 gp0Var = this.W;
        fp0 fp0Var = this.k0;
        cn0 cn0Var = this.j0;
        cn0 cn0Var2 = this.l0;
        n4 n4Var = this.m0;
        ko0 ko0Var = this.q0;
        cn0 cn0Var3 = this.n0;
        if (cn0Var3 != null) {
            try {
                j = cn0Var3.b.r0;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        } else {
            j = -1;
        }
        if (j <= 0 || j != this.o0) {
            if (gp0Var != null && this.A != 0) {
                e21 e21Var = gp0Var.E;
                if (e21Var != null) {
                    r16 = 0;
                    synchronized (e21Var.p) {
                        i = e21Var.C + (e21Var.D ? 1 : 0);
                    }
                } else {
                    r16 = 0;
                    i = 0;
                }
                if (i >= 5) {
                    this.Y++;
                } else {
                    boolean z = cn0Var != null ? true : r16;
                    if (z) {
                        j2 = cn0Var2 != null ? cn0Var2.a() : cn0Var.a();
                    } else {
                        j2 = 0;
                    }
                    if (z) {
                        nanoTime = j2 * 1000;
                        j3 = 0;
                    } else {
                        nanoTime = System.nanoTime();
                        if (n4Var != null) {
                            j3 = 0;
                            j4 = af.T(((af) n4Var.q).g1);
                        } else {
                            j3 = 0;
                            j4 = -1;
                        }
                        if (j4 >= j3) {
                            this.p0 = nanoTime - j4;
                            nanoTime = j4;
                        } else {
                            long j5 = this.p0;
                            if (j5 >= j3) {
                                nanoTime -= j5;
                            }
                        }
                    }
                    long j6 = nanoTime;
                    super.e();
                    int[] iArr = this.M;
                    if (iArr != null) {
                        int i2 = iArr[r16];
                        if (gp0Var != this.X) {
                            gp0Var.k(i2);
                            this.X = gp0Var;
                        }
                        n8 l = n8.l();
                        if (l == null) {
                            GLES20.glFinish();
                        }
                        if (gp0Var.j(i2, j6, z, l)) {
                            if (j > 0) {
                                this.o0 = j;
                            }
                            if (!z || fp0Var == null) {
                                if (!z && ko0Var != null) {
                                    long j7 = j6 / 1000;
                                    if (ko0Var.H < j3 && j7 >= j3) {
                                        ko0Var.H = j7;
                                    }
                                }
                            } else if (fp0Var.M < j3 && j2 >= j3) {
                                fp0Var.M = j2;
                            }
                        }
                    }
                }
            }
            if (fp0Var != null) {
                synchronized (fp0Var.L) {
                    fp0Var.L.notifyAll();
                }
            }
        }
    }

    @Override // defpackage.t00, defpackage.g90
    public final void j() {
        C();
        u();
    }

    @Override // defpackage.g90
    public final void n(int i) {
    }
}
