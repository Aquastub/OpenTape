package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jz extends qw0 {
    public final f71 m;
    public final jd1 n;

    public jz(final String str, final int i) {
        super(str, null, i);
        this.m = f71.s;
        this.n = new jd1(new d80() { // from class: iz
            @Override // defpackage.d80
            public final Object invoke() {
                int i2 = i;
                a71[] a71VarArr = new a71[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    a71VarArr[i3] = ef0.N(str + '.' + this.e[i3], xb1.v, new a71[0]);
                }
                return a71VarArr;
            }
        });
    }

    @Override // defpackage.qw0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a71)) {
            return false;
        }
        a71 a71Var = (a71) obj;
        return a71Var.getKind() == f71.s && this.a.equals(a71Var.h()) && ef0.J(us1.j(this), us1.j(a71Var));
    }

    @Override // defpackage.qw0, defpackage.a71
    public final a71 g(int i) {
        return ((a71[]) this.n.getValue())[i];
    }

    @Override // defpackage.qw0, defpackage.a71
    public final zu0 getKind() {
        return this.m;
    }

    @Override // defpackage.qw0
    public final int hashCode() {
        int hashCode = this.a.hashCode();
        b0 b0Var = new b0(this);
        int i = 1;
        while (b0Var.hasNext()) {
            int i2 = i * 31;
            String str = (String) b0Var.next();
            i = i2 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i;
    }

    @Override // defpackage.qw0
    public final String toString() {
        return fj.M0(new oa(this, 3), ", ", this.a.concat("("), ")", null, 56);
    }
}
