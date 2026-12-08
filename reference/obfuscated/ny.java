package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ny {
    public int a = 1;
    public final pq0 b;
    public pq0 c;
    public pq0 d;
    public int e;
    public int f;

    public ny(pq0 pq0Var) {
        this.b = pq0Var;
        this.c = pq0Var;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        nq0 b = this.c.b.b();
        int a = b.a(6);
        return !(a == 0 || ((ByteBuffer) b.s).get(a + b.p) == 0) || this.e == 65039;
    }
}
