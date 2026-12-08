package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class o0 extends sc {
    @Override // defpackage.sc
    public final void R(p0 p0Var, p0 p0Var2) {
        p0Var.b = p0Var2;
    }

    @Override // defpackage.sc
    public final void S(p0 p0Var, Thread thread) {
        p0Var.a = thread;
    }

    @Override // defpackage.sc
    public final boolean l(q0 q0Var, m0 m0Var, m0 m0Var2) {
        synchronized (q0Var) {
            try {
                if (q0Var.q != m0Var) {
                    return false;
                }
                q0Var.q = m0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sc
    public final boolean m(q0 q0Var, Object obj, Object obj2) {
        synchronized (q0Var) {
            try {
                if (q0Var.p != obj) {
                    return false;
                }
                q0Var.p = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sc
    public final boolean n(q0 q0Var, p0 p0Var, p0 p0Var2) {
        synchronized (q0Var) {
            try {
                if (q0Var.r != p0Var) {
                    return false;
                }
                q0Var.r = p0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
