package defpackage;

import java.util.HashSet;
import java.util.UUID;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class er1 {
    public final UUID a;
    public final int b;
    public final HashSet c;
    public final oq d;
    public final oq e;
    public final int f;
    public final int g;
    public final ym h;
    public final long i;
    public final dr1 j;
    public final long k;
    public final int l;

    public er1(UUID uuid, int i, HashSet hashSet, oq oqVar, oq oqVar2, int i2, int i3, ym ymVar, long j, dr1 dr1Var, long j2, int i4) {
        if (i == 0) {
            throw null;
        }
        this.a = uuid;
        this.b = i;
        this.c = hashSet;
        this.d = oqVar;
        this.e = oqVar2;
        this.f = i2;
        this.g = i3;
        this.h = ymVar;
        this.i = j;
        this.j = dr1Var;
        this.k = j2;
        this.l = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !er1.class.equals(obj.getClass())) {
            return false;
        }
        er1 er1Var = (er1) obj;
        if (this.f == er1Var.f && this.g == er1Var.g && this.a.equals(er1Var.a) && this.b == er1Var.b && this.d.equals(er1Var.d) && this.h.equals(er1Var.h) && this.i == er1Var.i && ef0.J(this.j, er1Var.j) && this.k == er1Var.k && this.l == er1Var.l && this.c.equals(er1Var.c)) {
            return this.e.equals(er1Var.e);
        }
        return false;
    }

    public final int hashCode() {
        int f = tg1.f((this.h.hashCode() + ((((((this.e.hashCode() + ((this.c.hashCode() + ((this.d.hashCode() + ((fo.A(this.b) + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f) * 31) + this.g) * 31)) * 31, this.i, 31);
        dr1 dr1Var = this.j;
        return Integer.hashCode(this.l) + tg1.f((f + (dr1Var != null ? dr1Var.hashCode() : 0)) * 31, this.k, 31);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.a + "', state=" + tg1.C(this.b) + ", outputData=" + this.d + ", tags=" + this.c + ", progress=" + this.e + ", runAttemptCount=" + this.f + ", generation=" + this.g + ", constraints=" + this.h + ", initialDelayMillis=" + this.i + ", periodicityInfo=" + this.j + ", nextScheduleTimeMillis=" + this.k + "}, stopReason=" + this.l;
    }
}
