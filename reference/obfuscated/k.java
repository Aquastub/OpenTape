package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class k extends pg0 implements rn, uo {
    public final jo r;

    public k(jo joVar, boolean z) {
        super(z);
        K((dg0) joVar.get(wa.v));
        this.r = joVar.plus(this);
    }

    @Override // defpackage.pg0
    public final void J(ck ckVar) {
        vs.P(this.r, ckVar);
    }

    @Override // defpackage.pg0
    public final void T(Object obj) {
        if (!(obj instanceof bk)) {
            c0(obj);
        } else {
            bk bkVar = (bk) obj;
            b0(bkVar.a, bk.b.get(bkVar) == 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(xo xoVar, k kVar, s80 s80Var) {
        int ordinal = xoVar.ordinal();
        ak1 ak1Var = ak1.a;
        if (ordinal == 0) {
            try {
                ef0.x0(oi1.D(((nb) s80Var).create(kVar, this)), ak1Var);
                return;
            } finally {
                th = th;
                if (th instanceof vv) {
                    th = ((vv) th).p;
                }
                resumeWith(kr1.n(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                oi1.D(((nb) s80Var).create(kVar, this)).resumeWith(ak1Var);
                return;
            }
            if (ordinal != 3) {
                te0.b();
                return;
            }
            try {
                jo joVar = this.r;
                Object a0 = sc.a0(joVar, null);
                try {
                    oi1.f(2, s80Var);
                    Object invoke = s80Var.invoke(kVar, this);
                    if (invoke != vo.p) {
                        resumeWith(invoke);
                    }
                } finally {
                    sc.V(joVar, a0);
                }
            } catch (Throwable th) {
                th = th;
            }
        }
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return this.r;
    }

    @Override // defpackage.uo
    public final jo getCoroutineContext() {
        return this.r;
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        Throwable b = m31.b(obj);
        if (b != null) {
            obj = new bk(b, false);
        }
        Object P = P(obj);
        if (P == sc.d) {
            return;
        }
        o(P);
    }

    @Override // defpackage.pg0
    public final String v() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void c0(Object obj) {
    }

    public void b0(Throwable th, boolean z) {
    }
}
