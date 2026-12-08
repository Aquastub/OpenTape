package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class be1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public be1(String str, String str2, String str3, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be1)) {
            return false;
        }
        be1 be1Var = (be1) obj;
        if (this.a.equals(be1Var.a) && this.b.equals(be1Var.b) && this.c.equals(be1Var.c) && ef0.J(this.d, be1Var.d)) {
            return ef0.J(this.e, be1Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ev.k(this.d, ev.j(this.c, ev.j(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
    }
}
