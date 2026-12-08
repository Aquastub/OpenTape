package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zb1 implements u61, zw {
    public final u61 a;
    public final int b;
    public final int c;

    public zb1(u61 u61Var, int i, int i2) {
        u61Var.getClass();
        this.a = u61Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            t0.h(ev.m(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            t0.h(ev.m(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        t0.h(fo.j("endIndex should be not less than startIndex, but was ", i2, i, " < "));
        throw null;
    }

    @Override // defpackage.zw
    public final u61 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? zy.a : new zb1(this.a, i3 + i, i2);
    }

    @Override // defpackage.zw
    public final u61 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new zb1(this.a, i3, i + i3);
    }

    @Override // defpackage.u61
    public final Iterator iterator() {
        return new ba0(this);
    }
}
