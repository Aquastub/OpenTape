package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class f81 extends x {
    public final boolean h(Object obj) {
        if (obj == null) {
            obj = x.v;
        }
        if (!x.u.k(this, null, obj)) {
            return false;
        }
        x.b(this);
        return true;
    }

    public final boolean i(Throwable th) {
        if (!x.u.k(this, null, new p(th))) {
            return false;
        }
        x.b(this);
        return true;
    }

    public final boolean j(ListenableFuture listenableFuture) {
        p pVar;
        listenableFuture.getClass();
        Object obj = this.p;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (x.u.k(this, null, x.e(listenableFuture))) {
                    x.b(this);
                    return true;
                }
                return false;
            }
            s sVar = new s(this, listenableFuture);
            if (x.u.k(this, null, sVar)) {
                try {
                    listenableFuture.c0(sVar, sv.p);
                    return true;
                } catch (Throwable th) {
                    try {
                        pVar = new p(th);
                    } catch (Throwable unused) {
                        pVar = p.b;
                    }
                    x.u.k(this, sVar, pVar);
                    return true;
                }
            }
            obj = this.p;
        }
        if (obj instanceof n) {
            listenableFuture.cancel(((n) obj).a);
        }
        return false;
    }
}
