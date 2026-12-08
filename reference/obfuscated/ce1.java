package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ce1 implements Comparable {
    public final int p;
    public final int q;
    public final String r;
    public final String s;

    public ce1(String str, int i, int i2, String str2) {
        this.p = i;
        this.q = i2;
        this.r = str;
        this.s = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ce1 ce1Var = (ce1) obj;
        ce1Var.getClass();
        int i = this.p - ce1Var.p;
        return i == 0 ? this.q - ce1Var.q : i;
    }
}
