package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class f31 {
    public q21 a;
    public cz0 b;
    public String d;
    public cb0 e;
    public i31 g;
    public g31 h;
    public g31 i;
    public g31 j;
    public long k;
    public long l;
    public wz m;
    public int c = -1;
    public u70 f = new u70(1);

    public static void b(g31 g31Var, String str) {
        if (g31Var != null) {
            if (g31Var.v != null) {
                t0.h(str.concat(".body != null"));
                return;
            }
            if (g31Var.w != null) {
                t0.h(str.concat(".networkResponse != null"));
            } else if (g31Var.x != null) {
                t0.h(str.concat(".cacheResponse != null"));
            } else {
                if (g31Var.y == null) {
                    return;
                }
                t0.h(str.concat(".priorResponse != null"));
            }
        }
    }

    public final g31 a() {
        int i = this.c;
        if (i < 0) {
            te0.q(this.c, "code < 0: ");
            return null;
        }
        q21 q21Var = this.a;
        if (q21Var == null) {
            t0.o("request == null");
            return null;
        }
        cz0 cz0Var = this.b;
        if (cz0Var == null) {
            t0.o("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new g31(q21Var, cz0Var, str, i, this.e, this.f.i(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        t0.o("message == null");
        return null;
    }
}
