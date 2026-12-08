package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class r90 extends SurfaceView implements SurfaceHolder.Callback {
    public static final n90 A = new n90();
    public boolean p;
    public final WeakReference q;
    public m90 r;
    public i21 s;
    public boolean t;
    public j90 u;
    public k90 v;
    public l90 w;
    public int x;
    public int y;
    public boolean z;

    public r90(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = true;
        this.q = new WeakReference(this);
        getHolder().addCallback(this);
    }

    public final void a() {
        if (this.r == null) {
            return;
        }
        t0.o("setRenderer has already been called for this instance.");
    }

    public final void b(Runnable runnable) {
        m90 m90Var = this.r;
        m90Var.getClass();
        n90 n90Var = A;
        synchronized (n90Var) {
            m90Var.D.add(runnable);
            n90Var.notifyAll();
        }
    }

    public final void c() {
        m90 m90Var = this.r;
        m90Var.getClass();
        n90 n90Var = A;
        synchronized (n90Var) {
            m90Var.B = true;
            n90Var.notifyAll();
        }
    }

    public final void finalize() {
        try {
            m90 m90Var = this.r;
            if (m90Var != null) {
                m90Var.c();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.x;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.z;
    }

    public int getRenderMode() {
        int i;
        m90 m90Var = this.r;
        m90Var.getClass();
        synchronized (A) {
            i = m90Var.A;
        }
        return i;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (this.t && this.s != null) {
            m90 m90Var = this.r;
            if (m90Var != null) {
                synchronized (A) {
                    i = m90Var.A;
                }
            } else {
                i = 1;
            }
            m90 m90Var2 = new m90(this.q);
            this.r = m90Var2;
            if (i != 1) {
                m90Var2.d(i);
            }
            this.r.start();
        }
        this.t = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        if (this.p) {
            m90 m90Var = this.r;
            if (m90Var != null) {
                m90Var.c();
            }
            this.t = true;
        }
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i) {
        this.x = i;
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new q90(this, z));
    }

    public void setEGLContextClientVersion(int i) {
        a();
        this.y = i;
    }

    public void setEGLContextFactory(k90 k90Var) {
        a();
        this.v = k90Var;
    }

    public void setEGLWindowSurfaceFactory(l90 l90Var) {
        a();
        this.w = l90Var;
    }

    public void setExitGLThreadOnDetached(boolean z) {
        this.p = z;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.z = z;
    }

    public void setRenderMode(int i) {
        this.r.d(i);
    }

    public void setRenderer(i21 i21Var) {
        a();
        if (this.u == null) {
            this.u = new i90(this);
        }
        if (this.v == null) {
            this.v = new i90(this);
        }
        if (this.w == null) {
            this.w = new po(14);
        }
        this.s = i21Var;
        m90 m90Var = new m90(this.q);
        this.r = m90Var;
        m90Var.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        m90 m90Var = this.r;
        m90Var.getClass();
        n90 n90Var = A;
        synchronized (n90Var) {
            m90Var.y = i2;
            m90Var.z = i3;
            m90Var.E = true;
            m90Var.B = true;
            m90Var.C = false;
            n90Var.notifyAll();
            while (!m90Var.q && !m90Var.C && m90Var.u && m90Var.v && m90Var.b()) {
                try {
                    A.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        m90 m90Var = this.r;
        m90Var.getClass();
        n90 n90Var = A;
        synchronized (n90Var) {
            m90Var.r = true;
            m90Var.w = false;
            n90Var.notifyAll();
            while (m90Var.t && !m90Var.w && !m90Var.q) {
                try {
                    A.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        m90 m90Var = this.r;
        m90Var.getClass();
        n90 n90Var = A;
        synchronized (n90Var) {
            m90Var.r = false;
            n90Var.notifyAll();
            while (!m90Var.t && !m90Var.q) {
                try {
                    A.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void setEGLConfigChooser(j90 j90Var) {
        a();
        this.u = j90Var;
    }

    public void setGLWrapper(o90 o90Var) {
    }
}
