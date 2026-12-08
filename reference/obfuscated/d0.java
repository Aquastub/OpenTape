package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class d0 extends e0 implements RandomAccess {
    public final e0 p;
    public final int q;
    public final int r;

    public d0(e0 e0Var, int i, int i2) {
        this.p = e0Var;
        this.q = i;
        us1.l(i, i2, e0Var.b());
        this.r = i2 - i;
    }

    @Override // defpackage.i
    public final int b() {
        return this.r;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.r;
        if (i < 0 || i >= i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return null;
        }
        return this.p.get(this.q + i);
    }

    @Override // defpackage.e0, java.util.List
    public final List subList(int i, int i2) {
        us1.l(i, i2, this.r);
        int i3 = this.q;
        return new d0(this.p, i + i3, i3 + i2);
    }
}
