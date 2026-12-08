package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qf1 {
    public final Boolean a;
    public final long b;

    public qf1(Boolean bool, long j) {
        this.a = bool;
        this.b = j;
    }

    public final long a() {
        return this.b;
    }

    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf1)) {
            return false;
        }
        qf1 qf1Var = (qf1) obj;
        if (!this.a.equals(qf1Var.a)) {
            return false;
        }
        long j = qf1Var.b;
        int i = cx.s;
        return this.b == j;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        int i = cx.s;
        return Long.hashCode(this.b) + hashCode;
    }

    public final String toString() {
        return "TimedValue(value=" + this.a + ", duration=" + ((Object) cx.n(this.b)) + ')';
    }
}
