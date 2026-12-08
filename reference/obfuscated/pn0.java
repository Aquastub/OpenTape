package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pn0 extends rn0 implements Iterator, mi0 {
    public final /* synthetic */ int t;

    public pn0(sn0 sn0Var, int i) {
        this.t = i;
        sn0Var.getClass();
        this.s = sn0Var;
        this.q = -1;
        this.r = sn0Var.w;
        e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.t) {
            case 0:
                b();
                int i = this.p;
                sn0 sn0Var = (sn0) this.s;
                if (i >= sn0Var.u) {
                    te0.p();
                    break;
                } else {
                    this.p = i + 1;
                    this.q = i;
                    qn0 qn0Var = new qn0(sn0Var, i);
                    e();
                    break;
                }
            case 1:
                b();
                int i2 = this.p;
                sn0 sn0Var2 = (sn0) this.s;
                if (i2 >= sn0Var2.u) {
                    te0.p();
                    break;
                } else {
                    this.p = i2 + 1;
                    this.q = i2;
                    Object obj = sn0Var2.p[i2];
                    e();
                    break;
                }
            default:
                b();
                int i3 = this.p;
                sn0 sn0Var3 = (sn0) this.s;
                if (i3 >= sn0Var3.u) {
                    te0.p();
                    break;
                } else {
                    this.p = i3 + 1;
                    this.q = i3;
                    Object[] objArr = sn0Var3.q;
                    objArr.getClass();
                    Object obj2 = objArr[this.q];
                    e();
                    break;
                }
        }
        return null;
    }
}
