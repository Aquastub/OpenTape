package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t extends oi1 {
    @Override // defpackage.oi1
    public final void O(w wVar, w wVar2) {
        wVar.b = wVar2;
    }

    @Override // defpackage.oi1
    public final void P(w wVar, Thread thread) {
        wVar.a = thread;
    }

    @Override // defpackage.oi1
    public final boolean j(x xVar, q qVar, q qVar2) {
        synchronized (xVar) {
            try {
                if (xVar.q != qVar) {
                    return false;
                }
                xVar.q = qVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oi1
    public final boolean k(x xVar, Object obj, Object obj2) {
        synchronized (xVar) {
            try {
                if (xVar.p != obj) {
                    return false;
                }
                xVar.p = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oi1
    public final boolean l(x xVar, w wVar, w wVar2) {
        synchronized (xVar) {
            try {
                if (xVar.r != wVar) {
                    return false;
                }
                xVar.r = wVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
