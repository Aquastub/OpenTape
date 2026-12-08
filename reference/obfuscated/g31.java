package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class g31 implements Closeable {
    public final long A;
    public final wz B;
    public final q21 p;
    public final cz0 q;
    public final String r;
    public final int s;
    public final cb0 t;
    public final hb0 u;
    public final i31 v;
    public final g31 w;
    public final g31 x;
    public final g31 y;
    public final long z;

    public g31(q21 q21Var, cz0 cz0Var, String str, int i, cb0 cb0Var, hb0 hb0Var, i31 i31Var, g31 g31Var, g31 g31Var2, g31 g31Var3, long j, long j2, wz wzVar) {
        q21Var.getClass();
        cz0Var.getClass();
        str.getClass();
        this.p = q21Var;
        this.q = cz0Var;
        this.r = str;
        this.s = i;
        this.t = cb0Var;
        this.u = hb0Var;
        this.v = i31Var;
        this.w = g31Var;
        this.x = g31Var2;
        this.y = g31Var3;
        this.z = j;
        this.A = j2;
        this.B = wzVar;
    }

    public static String g(g31 g31Var, String str) {
        g31Var.getClass();
        String b = g31Var.u.b(str);
        if (b == null) {
            return null;
        }
        return b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        i31 i31Var = this.v;
        if (i31Var != null) {
            i31Var.close();
        } else {
            t0.o("response is not eligible for a body and must not be closed");
        }
    }

    public final f31 i() {
        f31 f31Var = new f31();
        f31Var.a = this.p;
        f31Var.b = this.q;
        f31Var.c = this.s;
        f31Var.d = this.r;
        f31Var.e = this.t;
        f31Var.f = this.u.e();
        f31Var.g = this.v;
        f31Var.h = this.w;
        f31Var.i = this.x;
        f31Var.j = this.y;
        f31Var.k = this.z;
        f31Var.l = this.A;
        f31Var.m = this.B;
        return f31Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.q + ", code=" + this.s + ", message=" + this.r + ", url=" + this.p.a + '}';
    }
}
