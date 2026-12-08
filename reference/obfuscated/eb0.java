package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class eb0 {
    public static final xd d;
    public static final xd e;
    public static final xd f;
    public static final xd g;
    public static final xd h;
    public static final xd i;
    public final xd a;
    public final xd b;
    public final int c;

    static {
        xd xdVar = xd.s;
        d = wa.m(":");
        e = wa.m(":status");
        f = wa.m(":method");
        g = wa.m(":path");
        h = wa.m(":scheme");
        i = wa.m(":authority");
    }

    public eb0(xd xdVar, xd xdVar2) {
        xdVar.getClass();
        xdVar2.getClass();
        this.a = xdVar;
        this.b = xdVar2;
        this.c = xdVar2.e() + xdVar.e() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb0)) {
            return false;
        }
        eb0 eb0Var = (eb0) obj;
        return ef0.J(this.a, eb0Var.a) && ef0.J(this.b, eb0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.m() + ": " + this.b.m();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public eb0(String str, String str2) {
        this(wa.m(str), wa.m(str2));
        str.getClass();
        str2.getClass();
        xd xdVar = xd.s;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public eb0(xd xdVar, String str) {
        this(xdVar, wa.m(str));
        xdVar.getClass();
        str.getClass();
        xd xdVar2 = xd.s;
    }
}
