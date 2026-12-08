package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class qa0 implements o51, lu0, zz {
    public static final String D = cm0.i("GreedyScheduler");
    public final dp1 A;
    public final he1 B;
    public final y4 C;
    public final Context p;
    public final qu r;
    public boolean s;
    public final my0 v;
    public final fr1 w;
    public final jl x;
    public Boolean z;
    public final HashMap q = new HashMap();
    public final Object t = new Object();
    public final n8 u = new n8(26);
    public final HashMap y = new HashMap();

    public qa0(Context context, jl jlVar, eh1 eh1Var, my0 my0Var, fr1 fr1Var, he1 he1Var) {
        this.p = context;
        io1 io1Var = jlVar.f;
        this.r = new qu(this, io1Var, jlVar.c);
        io1Var.getClass();
        y4 y4Var = new y4();
        y4Var.p = io1Var;
        y4Var.q = fr1Var;
        y4Var.r = new Object();
        y4Var.s = new LinkedHashMap();
        this.C = y4Var;
        this.B = he1Var;
        this.A = new dp1(eh1Var);
        this.x = jlVar;
        this.v = my0Var;
        this.w = fr1Var;
    }

    @Override // defpackage.zz
    public final void a(cr1 cr1Var, boolean z) {
        dg0 dg0Var;
        xa1 S = this.u.S(cr1Var);
        if (S != null) {
            this.C.f(S);
        }
        synchronized (this.t) {
            dg0Var = (dg0) this.q.remove(cr1Var);
        }
        if (dg0Var != null) {
            cm0.e().a(D, "Stopping tracking for " + cr1Var);
            dg0Var.g(null);
        }
        if (z) {
            return;
        }
        synchronized (this.t) {
            this.y.remove(cr1Var);
        }
    }

    @Override // defpackage.o51
    public final void b(String str) {
        Runnable runnable;
        if (this.z == null) {
            this.z = Boolean.valueOf(ky0.a(this.p, this.x));
        }
        boolean booleanValue = this.z.booleanValue();
        String str2 = D;
        if (!booleanValue) {
            cm0.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.s) {
            this.v.a(this);
            this.s = true;
        }
        cm0.e().a(str2, "Cancelling work ID " + str);
        qu quVar = this.r;
        if (quVar != null && (runnable = (Runnable) quVar.d.remove(str)) != null) {
            ((Handler) quVar.b.q).removeCallbacks(runnable);
        }
        for (xa1 xa1Var : this.u.T(str)) {
            this.C.f(xa1Var);
            fr1 fr1Var = this.w;
            fr1Var.getClass();
            fr1Var.c(xa1Var, -512);
        }
    }

    @Override // defpackage.o51
    public final void c(ur1... ur1VarArr) {
        long max;
        if (this.z == null) {
            this.z = Boolean.valueOf(ky0.a(this.p, this.x));
        }
        if (!this.z.booleanValue()) {
            cm0.e().f(D, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.s) {
            this.v.a(this);
            this.s = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (ur1 ur1Var : ur1VarArr) {
            if (!this.u.k(qd.n(ur1Var))) {
                synchronized (this.t) {
                    try {
                        cr1 n = qd.n(ur1Var);
                        pa0 pa0Var = (pa0) this.y.get(n);
                        if (pa0Var == null) {
                            int i = ur1Var.k;
                            this.x.c.getClass();
                            pa0Var = new pa0(i, System.currentTimeMillis());
                            this.y.put(n, pa0Var);
                        }
                        max = (Math.max((ur1Var.k - pa0Var.a) - 5, 0) * 30000) + pa0Var.b;
                    } finally {
                    }
                }
                long max2 = Math.max(ur1Var.a(), max);
                this.x.c.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (ur1Var.b == 1) {
                    if (currentTimeMillis < max2) {
                        qu quVar = this.r;
                        if (quVar != null) {
                            io1 io1Var = quVar.b;
                            HashMap hashMap = quVar.d;
                            Runnable runnable = (Runnable) hashMap.remove(ur1Var.a);
                            if (runnable != null) {
                                ((Handler) io1Var.q).removeCallbacks(runnable);
                            }
                            k2 k2Var = new k2(7, quVar, ur1Var);
                            hashMap.put(ur1Var.a, k2Var);
                            ((hz0) quVar.c).getClass();
                            ((Handler) io1Var.q).postDelayed(k2Var, max2 - System.currentTimeMillis());
                        }
                    } else if (ur1Var.b()) {
                        ym ymVar = ur1Var.j;
                        if (ymVar.c) {
                            cm0.e().a(D, "Ignoring " + ur1Var + ". Requires device idle.");
                        } else if (ymVar.h.isEmpty()) {
                            hashSet.add(ur1Var);
                            hashSet2.add(ur1Var.a);
                        } else {
                            cm0.e().a(D, "Ignoring " + ur1Var + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.u.k(qd.n(ur1Var))) {
                        cm0.e().a(D, "Starting work for " + ur1Var.a);
                        n8 n8Var = this.u;
                        n8Var.getClass();
                        xa1 Z = n8Var.Z(qd.n(ur1Var));
                        this.C.C(Z);
                        fr1 fr1Var = this.w;
                        fr1Var.getClass();
                        fr1Var.b(Z, null);
                    }
                }
            }
        }
        synchronized (this.t) {
            try {
                if (!hashSet.isEmpty()) {
                    cm0.e().a(D, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ur1 ur1Var2 = (ur1) it.next();
                        cr1 n2 = qd.n(ur1Var2);
                        if (!this.q.containsKey(n2)) {
                            this.q.put(n2, uq1.a(this.A, ur1Var2, ((lr1) this.B).b, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.lu0
    public final void d(ur1 ur1Var, dn dnVar) {
        cr1 n = qd.n(ur1Var);
        boolean z = dnVar instanceof bn;
        fr1 fr1Var = this.w;
        y4 y4Var = this.C;
        String str = D;
        n8 n8Var = this.u;
        if (z) {
            if (n8Var.k(n)) {
                return;
            }
            cm0.e().a(str, "Constraints met: Scheduling work ID " + n);
            xa1 Z = n8Var.Z(n);
            y4Var.C(Z);
            fr1Var.getClass();
            fr1Var.b(Z, null);
            return;
        }
        cm0.e().a(str, "Constraints not met: Cancelling work ID " + n);
        xa1 S = n8Var.S(n);
        if (S != null) {
            y4Var.f(S);
            int i = ((cn) dnVar).a;
            fr1Var.getClass();
            fr1Var.c(S, i);
        }
    }

    @Override // defpackage.o51
    public final boolean e() {
        return false;
    }
}
