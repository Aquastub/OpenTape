package defpackage;

import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jb1 extends zu0 implements jh0 {
    public String A;
    public final uk s;
    public final rg0 t;
    public final gs1 u;
    public final jh0[] v;
    public final p21 w;
    public final xg0 x;
    public boolean y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb1(uk ukVar, rg0 rg0Var, gs1 gs1Var, jh0[] jh0VarArr) {
        super(5);
        ukVar.getClass();
        this.s = ukVar;
        this.t = rg0Var;
        this.u = gs1Var;
        this.v = jh0VarArr;
        this.w = rg0Var.b;
        this.x = rg0Var.a;
        int ordinal = gs1Var.ordinal();
        if (jh0VarArr != null) {
            jh0 jh0Var = jh0VarArr[ordinal];
            if (jh0Var == null && jh0Var == this) {
                return;
            }
            jh0VarArr[ordinal] = this;
        }
    }

    @Override // defpackage.jh0
    public final void A(JsonElement jsonElement) {
        if (this.z == null || (jsonElement instanceof JsonObject)) {
            u(hh0.a, jsonElement);
        } else {
            vs.l0(this.A, jsonElement);
            throw null;
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void C(int i) {
        if (this.y) {
            D(String.valueOf(i));
        } else {
            this.s.g(i);
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void D(String str) {
        str.getClass();
        this.s.j(str);
    }

    @Override // defpackage.zu0
    public final void M(a71 a71Var, int i) {
        a71Var.getClass();
        int ordinal = this.u.ordinal();
        uk ukVar = this.s;
        boolean z = true;
        if (ordinal == 1) {
            if (!ukVar.p) {
                ukVar.f(',');
            }
            ukVar.d();
            return;
        }
        if (ordinal == 2) {
            if (ukVar.p) {
                this.y = true;
                ukVar.d();
                return;
            }
            if (i % 2 == 0) {
                ukVar.f(',');
                ukVar.d();
            } else {
                ukVar.f(':');
                ukVar.l();
                z = false;
            }
            this.y = z;
            return;
        }
        if (ordinal != 3) {
            if (!ukVar.p) {
                ukVar.f(',');
            }
            ukVar.d();
            D(xc.x(a71Var, this.t, i));
            ukVar.f(':');
            ukVar.l();
            return;
        }
        if (i == 0) {
            this.y = true;
        }
        if (i == 1) {
            ukVar.f(',');
            ukVar.l();
            this.y = false;
        }
    }

    @Override // defpackage.zu0, defpackage.yk
    public final void a(a71 a71Var) {
        a71Var.getClass();
        uk ukVar = this.s;
        ukVar.getClass();
        ukVar.p = false;
        ukVar.f(this.u.q);
    }

    @Override // defpackage.zu0, defpackage.bz
    public final yk b(a71 a71Var) {
        jh0 jh0Var;
        a71Var.getClass();
        rg0 rg0Var = this.t;
        gs1 F0 = ef0.F0(rg0Var, a71Var);
        char c = F0.p;
        uk ukVar = this.s;
        ukVar.f(c);
        ukVar.p = true;
        String str = this.z;
        if (str != null) {
            String str2 = this.A;
            if (str2 == null) {
                str2 = a71Var.h();
            }
            ukVar.d();
            ukVar.j(str);
            ukVar.f(':');
            D(str2);
            this.z = null;
            this.A = null;
        }
        if (this.u == F0) {
            return this;
        }
        jh0[] jh0VarArr = this.v;
        return (jh0VarArr == null || (jh0Var = jh0VarArr[F0.ordinal()]) == null) ? new jb1(ukVar, rg0Var, F0, jh0VarArr) : jh0Var;
    }

    @Override // defpackage.bz
    public final p21 c() {
        return this.w;
    }

    @Override // defpackage.jh0
    public final rg0 d() {
        return this.t;
    }

    @Override // defpackage.yk
    public final boolean e(a71 a71Var) {
        a71Var.getClass();
        return this.x.a;
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void f(double d) {
        boolean z = this.y;
        uk ukVar = this.s;
        if (z) {
            D(String.valueOf(d));
        } else {
            ((lw0) ukVar.q).k(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw xc.a(Double.valueOf(d), ((lw0) ukVar.q).toString());
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void h(byte b) {
        if (this.y) {
            D(String.valueOf((int) b));
        } else {
            this.s.e(b);
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final bz i(a71 a71Var) {
        a71Var.getClass();
        boolean a = kb1.a(a71Var);
        gs1 gs1Var = this.u;
        rg0 rg0Var = this.t;
        uk ukVar = this.s;
        if (a) {
            if (!(ukVar instanceof wk)) {
                ukVar = new wk((lw0) ukVar.q, this.y);
            }
            return new jb1(ukVar, rg0Var, gs1Var, null);
        }
        if (a71Var.isInline() && a71Var.equals(eh0.a)) {
            if (!(ukVar instanceof vk)) {
                ukVar = new vk((lw0) ukVar.q, this.y);
            }
            return new jb1(ukVar, rg0Var, gs1Var, null);
        }
        if (this.z != null) {
            this.A = a71Var.h();
        }
        return this;
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void n(a71 a71Var, int i) {
        a71Var.getClass();
        D(a71Var.e(i));
    }

    @Override // defpackage.zu0, defpackage.yk
    public final void q(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        if (obj != null || this.x.d) {
            super.q(a71Var, i, vi0Var, obj);
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void r(long j) {
        if (this.y) {
            D(String.valueOf(j));
        } else {
            this.s.h(j);
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void t() {
        uk ukVar = this.s;
        ukVar.getClass();
        ((lw0) ukVar.q).k("null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0039, code lost:
    
        if (defpackage.ef0.J(r1, defpackage.xb1.v) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r1 != defpackage.ei.p) goto L20;
     */
    @Override // defpackage.bz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(defpackage.vi0 r5, java.lang.Object r6) {
        /*
            r4 = this;
            r5.getClass()
            rg0 r0 = r4.t
            xg0 r1 = r0.a
            boolean r2 = r5 instanceof defpackage.j0
            ei r1 = r1.j
            if (r2 == 0) goto L12
            ei r3 = defpackage.ei.p
            if (r1 == r3) goto L44
            goto L3b
        L12:
            int r1 = r1.ordinal()
            if (r1 == 0) goto L44
            r3 = 1
            if (r1 == r3) goto L23
            r0 = 2
            if (r1 != r0) goto L1f
            goto L44
        L1f:
            defpackage.te0.b()
            return
        L23:
            a71 r1 = r5.getDescriptor()
            zu0 r1 = r1.getKind()
            xb1 r3 = defpackage.xb1.s
            boolean r3 = defpackage.ef0.J(r1, r3)
            if (r3 != 0) goto L3b
            xb1 r3 = defpackage.xb1.v
            boolean r1 = defpackage.ef0.J(r1, r3)
            if (r1 == 0) goto L44
        L3b:
            a71 r1 = r5.getDescriptor()
            java.lang.String r0 = defpackage.vs.D(r0, r1)
            goto L45
        L44:
            r0 = 0
        L45:
            if (r2 == 0) goto L6e
            r1 = r5
            j0 r1 = (defpackage.j0) r1
            if (r6 == 0) goto L62
            vi0 r1 = defpackage.ef0.i0(r1, r4, r6)
            if (r0 == 0) goto L60
            defpackage.vs.x(r5, r1, r0)
            a71 r5 = r1.getDescriptor()
            zu0 r5 = r5.getKind()
            defpackage.vs.B(r5)
        L60:
            r5 = r1
            goto L6e
        L62:
            a71 r4 = r1.getDescriptor()
            java.lang.String r5 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            java.lang.String r6 = "Value for serializer "
            defpackage.te0.B(r4, r5, r6)
            return
        L6e:
            if (r0 == 0) goto L7c
            a71 r1 = r5.getDescriptor()
            java.lang.String r1 = r1.h()
            r4.z = r0
            r4.A = r1
        L7c:
            r5.serialize(r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb1.u(vi0, java.lang.Object):void");
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void v(short s) {
        if (this.y) {
            D(String.valueOf((int) s));
        } else {
            this.s.i(s);
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void w(boolean z) {
        if (this.y) {
            D(String.valueOf(z));
        } else {
            ((lw0) this.s.q).k(String.valueOf(z));
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void x(float f) {
        boolean z = this.y;
        uk ukVar = this.s;
        if (z) {
            D(String.valueOf(f));
        } else {
            ((lw0) ukVar.q).k(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw xc.a(Float.valueOf(f), ((lw0) ukVar.q).toString());
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public final void y(char c) {
        D(String.valueOf(c));
    }
}
