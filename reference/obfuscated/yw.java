package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yw implements u61, zw {
    public final /* synthetic */ int a;
    public final u61 b;
    public final int c;

    public yw(u61 u61Var, int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = u61Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                t0.m("count must be non-negative, but was ", i, 46);
                throw null;
            default:
                u61Var.getClass();
                this.b = u61Var;
                this.c = i;
                if (i >= 0) {
                    return;
                }
                t0.m("count must be non-negative, but was ", i, 46);
                throw null;
        }
    }

    @Override // defpackage.zw
    public final u61 a(int i) {
        int i2 = this.a;
        u61 u61Var = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new yw(this, i, 0) : new yw(u61Var, i4, 0);
            default:
                return i >= i3 ? zy.a : new zb1(u61Var, i, i3);
        }
    }

    @Override // defpackage.zw
    public final u61 b(int i) {
        int i2 = this.a;
        u61 u61Var = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new yw(this, i, 1) : new zb1(u61Var, i3, i4);
            default:
                return i >= i3 ? this : new yw(u61Var, i, 1);
        }
    }

    @Override // defpackage.u61
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new xw(this);
            default:
                return new xw(this, (byte) 0);
        }
    }
}
