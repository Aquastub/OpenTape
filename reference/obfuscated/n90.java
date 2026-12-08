package defpackage;

import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n90 {
    public boolean a;
    public int b;
    public boolean c;
    public boolean d;
    public m90 e;

    public final synchronized void a(GL10 gl10) {
        try {
            if (!this.c) {
                b();
                String glGetString = gl10.glGetString(7937);
                if (this.b < 131072) {
                    this.d = !glGetString.startsWith("Q3Dimension MSM7500 ");
                    notifyAll();
                }
                this.c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        int i;
        if (this.a) {
            return;
        }
        try {
            i = Integer.parseInt(yd1.a());
        } catch (Exception unused) {
            i = 0;
        }
        this.b = i;
        if (i >= 131072) {
            this.d = true;
        }
        this.a = true;
    }

    public final synchronized void c(m90 m90Var) {
        try {
            m90Var.q = true;
            if (this.e == m90Var) {
                this.e = null;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
