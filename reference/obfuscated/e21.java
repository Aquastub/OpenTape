package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Log;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class e21 implements Runnable {
    public int B;
    public int C;
    public boolean D;
    public y4 G;
    public volatile o4 H;
    public n8 I;
    public d21 J;
    public EGLContext q;
    public Object r;
    public boolean t;
    public EGLContext u;
    public Object v;
    public boolean w;
    public final Object p = new Object();
    public int s = -1;
    public int[] x = new int[8];
    public long[] y = new long[8];
    public boolean[] z = new boolean[8];
    public n8[] A = new n8[8];
    public long E = -1;
    public long F = -1;

    public final void a(EGLContext eGLContext, Object obj) {
        b();
        y4 y4Var = new y4();
        y4Var.q = EGL14.EGL_NO_CONTEXT;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        y4Var.r = eGLDisplay;
        y4Var.s = EGL14.EGL_NO_CONTEXT;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            t0.r("EGL already set up");
            return;
        }
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        y4Var.r = eglGetDisplay;
        if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            t0.r("eglGetDisplay failed");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            y4Var.r = null;
            t0.r("eglInitialize failed");
            return;
        }
        if (eGLContext == null) {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        if (((EGLContext) y4Var.q) == EGL14.EGL_NO_CONTEXT) {
            EGLConfig s = y4Var.s(true);
            y4Var.p = s;
            if (s == null) {
                y4Var.p = y4Var.s(false);
            }
            EGLConfig eGLConfig = (EGLConfig) y4Var.p;
            if (eGLConfig == null) {
                t0.r("chooseConfig failed");
                return;
            }
            EGLContext eglCreateContext = EGL14.eglCreateContext((EGLDisplay) y4Var.r, eGLConfig, eGLContext, new int[]{12440, 2, 12344}, 0);
            int eglGetError = EGL14.eglGetError();
            if (eglGetError != 12288) {
                te0.C(Integer.toHexString(eglGetError), "eglCreateContext: EGL error: 0x");
                return;
            }
            y4Var.q = eglCreateContext;
        }
        EGL14.eglQueryContext((EGLDisplay) y4Var.r, (EGLContext) y4Var.q, 12440, new int[1], 0);
        y4Var.y();
        this.G = y4Var;
        n8 n8Var = new n8(y4Var, obj);
        n8Var.K();
        this.I = n8Var;
        n8Var.K();
        this.J = new d21();
    }

    public final void b() {
        n8 n8Var = this.I;
        if (n8Var != null) {
            y4 y4Var = (y4) n8Var.q;
            y4Var.y();
            EGLSurface eGLSurface = (EGLSurface) n8Var.r;
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            if (eGLSurface != eGLSurface2) {
                EGL14.eglMakeCurrent((EGLDisplay) y4Var.r, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                EGL14.eglDestroySurface((EGLDisplay) y4Var.r, eGLSurface);
            }
            n8Var.r = EGL14.EGL_NO_SURFACE;
            this.I = null;
        }
        d21 d21Var = this.J;
        if (d21Var != null) {
            d21Var.d();
            this.J = null;
        }
        y4 y4Var2 = this.G;
        if (y4Var2 != null) {
            EGLDisplay eGLDisplay = (EGLDisplay) y4Var2.r;
            if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                if (!EGL14.eglDestroyContext(eGLDisplay, (EGLContext) y4Var2.q)) {
                    Log.e("destroyContext", "display:" + ((EGLDisplay) y4Var2.r) + " context: " + ((EGLContext) y4Var2.q));
                    StringBuilder sb = new StringBuilder("eglDestroyContex:");
                    sb.append(EGL14.eglGetError());
                    Log.e("EGLEnvironment", sb.toString());
                }
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                y4Var2.q = eGLContext;
                EGLContext eGLContext2 = (EGLContext) y4Var2.s;
                if (eGLContext2 != eGLContext) {
                    if (!EGL14.eglDestroyContext((EGLDisplay) y4Var2.r, eGLContext2)) {
                        Log.e("destroyContext", "display:" + ((EGLDisplay) y4Var2.r) + " context: " + ((EGLContext) y4Var2.s));
                        StringBuilder sb2 = new StringBuilder("eglDestroyContex:");
                        sb2.append(EGL14.eglGetError());
                        Log.e("EGLEnvironment", sb2.toString());
                    }
                    y4Var2.s = EGL14.EGL_NO_CONTEXT;
                }
                EGL14.eglTerminate((EGLDisplay) y4Var2.r);
                EGL14.eglReleaseThread();
            }
            y4Var2.r = EGL14.EGL_NO_DISPLAY;
            y4Var2.q = EGL14.EGL_NO_CONTEXT;
            this.G = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0022, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e21.run():void");
    }
}
