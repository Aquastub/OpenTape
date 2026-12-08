package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mq0 implements r51 {
    public final f0 a;
    public final hk1 b;
    public final r00 c;

    public mq0(hk1 hk1Var, r00 r00Var, f0 f0Var) {
        this.b = hk1Var;
        r00Var.getClass();
        this.c = r00Var;
        this.a = f0Var;
    }

    @Override // defpackage.r51
    public final void a(Object obj, Object obj2) {
        s51.k(this.b, obj, obj2);
    }

    @Override // defpackage.r51
    public final void b(Object obj) {
        this.b.getClass();
        gk1 gk1Var = ((y90) obj).unknownFields;
        if (gk1Var.e) {
            gk1Var.e = false;
        }
        this.c.getClass();
        ev.y(obj);
        throw null;
    }

    @Override // defpackage.r51
    public final boolean c(Object obj) {
        this.c.getClass();
        ev.y(obj);
        throw null;
    }

    @Override // defpackage.r51
    public final y90 d() {
        f0 f0Var = this.a;
        return f0Var instanceof y90 ? ((y90) f0Var).i() : ((w90) ((y90) f0Var).c(5)).b();
    }

    @Override // defpackage.r51
    public final void e(Object obj, io1 io1Var) {
        this.c.getClass();
        ev.y(obj);
        throw null;
    }

    @Override // defpackage.r51
    public final boolean f(y90 y90Var, y90 y90Var2) {
        this.b.getClass();
        return y90Var.unknownFields.equals(y90Var2.unknownFields);
    }

    @Override // defpackage.r51
    public final void g(Object obj, yi yiVar, q00 q00Var) {
        this.b.getClass();
        hk1.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.r51
    public final int h(y90 y90Var) {
        this.b.getClass();
        return y90Var.unknownFields.hashCode();
    }

    @Override // defpackage.r51
    public final int i(y90 y90Var) {
        this.b.getClass();
        gk1 gk1Var = y90Var.unknownFields;
        int i = gk1Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < gk1Var.a; i3++) {
            int i4 = gk1Var.b[i3] >>> 3;
            i2 += aj.f(3, (wd) gk1Var.c[i3]) + aj.i(i4) + aj.h(2) + (aj.h(1) * 2);
        }
        gk1Var.d = i2;
        return i2;
    }
}
