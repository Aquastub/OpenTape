package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ab0 extends lo implements nu {
    public final Handler q;
    public final boolean r;
    public final ab0 s;

    public ab0(Handler handler, boolean z) {
        this.q = handler;
        this.r = z;
        this.s = z ? this : new ab0(handler, true);
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        if (this.q.post(runnable)) {
            return;
        }
        Y(joVar, runnable);
    }

    @Override // defpackage.lo
    public final boolean O(jo joVar) {
        return (this.r && ef0.J(Looper.myLooper(), this.q.getLooper())) ? false : true;
    }

    public final void Y(jo joVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        dg0 dg0Var = (dg0) joVar.get(wa.v);
        if (dg0Var != null) {
            dg0Var.g(cancellationException);
        }
        au auVar = aw.a;
        lt.q.G(joVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ab0)) {
            return false;
        }
        ab0 ab0Var = (ab0) obj;
        return ab0Var.q == this.q && ab0Var.r == this.r;
    }

    public final int hashCode() {
        return (this.r ? 1231 : 1237) ^ System.identityHashCode(this.q);
    }

    @Override // defpackage.nu
    public final void m(long j, tf tfVar) {
        p4 p4Var = new p4(11, tfVar, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.q.postDelayed(p4Var, j)) {
            tfVar.t(new j6(4, this, p4Var));
        } else {
            Y(tfVar.t, p4Var);
        }
    }

    @Override // defpackage.lo
    public final String toString() {
        ab0 ab0Var;
        String str;
        au auVar = aw.a;
        ab0 ab0Var2 = nn0.a;
        if (this == ab0Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                ab0Var = ab0Var2.s;
            } catch (UnsupportedOperationException unused) {
                ab0Var = null;
            }
            str = this == ab0Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.q.toString();
        return this.r ? ev.o(handler, ".immediate") : handler;
    }

    @Override // defpackage.nu
    public final gw w(long j, Runnable runnable, jo joVar) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.q.postDelayed(runnable, j)) {
            return new za0(0, this, runnable);
        }
        Y(joVar, runnable);
        return ws0.p;
    }
}
