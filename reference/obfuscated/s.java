package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class s implements Runnable {
    public final f81 p;
    public final ListenableFuture q;

    public s(f81 f81Var, ListenableFuture listenableFuture) {
        this.p = f81Var;
        this.q = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.p.p != this) {
            return;
        }
        if (x.u.k(this.p, this, x.e(this.q))) {
            x.b(this.p);
        }
    }
}
