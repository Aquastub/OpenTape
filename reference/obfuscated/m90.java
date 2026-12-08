package defpackage;

import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class m90 extends Thread {
    public boolean C;
    public d8 F;
    public final WeakReference G;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final ArrayList D = new ArrayList();
    public boolean E = true;
    public int y = 0;
    public int z = 0;
    public boolean B = true;
    public int A = 1;

    public m90(WeakReference weakReference) {
        this.G = weakReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x023e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [int] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m90.a():void");
    }

    public final boolean b() {
        if (!this.r || this.s || this.y <= 0 || this.z <= 0) {
            return false;
        }
        return this.B || this.A == 1;
    }

    public final void c() {
        n90 n90Var = r90.A;
        synchronized (n90Var) {
            this.p = true;
            n90Var.notifyAll();
            while (!this.q) {
                try {
                    r90.A.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public final void d(int i) {
        if (i < 0 || i > 1) {
            t0.k("renderMode");
            return;
        }
        n90 n90Var = r90.A;
        synchronized (n90Var) {
            this.A = i;
            n90Var.notifyAll();
        }
    }

    public final void e() {
        if (this.u) {
            d8 d8Var = this.F;
            if (((EGLContext) d8Var.f) != null) {
                r90 r90Var = (r90) ((WeakReference) d8Var.a).get();
                if (r90Var != null) {
                    k90 k90Var = r90Var.v;
                    EGL10 egl10 = (EGL10) d8Var.b;
                    EGLDisplay eGLDisplay = (EGLDisplay) d8Var.c;
                    EGLContext eGLContext = (EGLContext) d8Var.f;
                    ((i90) k90Var).getClass();
                    if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                        Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
                        t0.r(d8.e(egl10.eglGetError(), "eglDestroyContex"));
                        return;
                    }
                }
                d8Var.f = null;
            }
            EGLDisplay eGLDisplay2 = (EGLDisplay) d8Var.c;
            if (eGLDisplay2 != null) {
                ((EGL10) d8Var.b).eglTerminate(eGLDisplay2);
                d8Var.c = null;
            }
            this.u = false;
            n90 n90Var = r90.A;
            if (n90Var.e == this) {
                n90Var.e = null;
            }
            n90Var.notifyAll();
        }
    }

    public final void f() {
        if (this.v) {
            this.v = false;
            this.F.d();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        setName("GLThread " + getId());
        try {
            a();
        } catch (InterruptedException unused) {
            n90 n90Var = r90.A;
        } catch (Throwable th) {
            n90 n90Var2 = r90.A;
            r90.A.c(this);
            throw th;
        }
        r90.A.c(this);
    }
}
