package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gl1 implements Serializable {
    public final long p;
    public final long q;
    public final long r;
    public final long s;

    public gl1(long j, long j2, long j3, long j4) {
        this.p = j;
        this.q = j2;
        this.r = j3;
        this.s = j4;
    }

    public static gl1 c(long j, long j2) {
        if (j <= j2) {
            return new gl1(j, j, j2, j2);
        }
        t0.k("Minimum value must be less than maximum value");
        return null;
    }

    public static gl1 d(long j, long j2) {
        if (j > j2) {
            t0.k("Smallest maximum value must be less than largest maximum value");
            return null;
        }
        if (1 <= j2) {
            return new gl1(1L, 1L, j, j2);
        }
        t0.k("Minimum value must be less than maximum value");
        return null;
    }

    public final int a(long j, ve1 ve1Var) {
        long j2 = this.p;
        if (j2 >= -2147483648L) {
            long j3 = this.s;
            if (j3 <= 2147483647L && j >= j2 && j <= j3) {
                return (int) j;
            }
        }
        throw new wr("Invalid int value for " + ve1Var + ": " + j);
    }

    public final void b(long j, ve1 ve1Var) {
        if (j < this.p || j > this.s) {
            if (ve1Var == null) {
                throw new wr("Invalid value (valid values " + this + "): " + j);
            }
            throw new wr("Invalid value for " + ve1Var + " (valid values " + this + "): " + j);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gl1) {
            gl1 gl1Var = (gl1) obj;
            if (this.p == gl1Var.p && this.q == gl1Var.q && this.r == gl1Var.r && this.s == gl1Var.s) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.p;
        long j2 = this.q;
        long j3 = (j + j2) << ((int) (j2 + 16));
        long j4 = this.r;
        long j5 = (j3 >> ((int) (j4 + 48))) << ((int) (j4 + 32));
        long j6 = this.s;
        long j7 = ((j5 >> ((int) (32 + j6))) << ((int) (j6 + 48))) >> 16;
        return (int) (j7 ^ (j7 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        long j = this.p;
        sb.append(j);
        long j2 = this.q;
        if (j != j2) {
            sb.append('/');
            sb.append(j2);
        }
        sb.append(" - ");
        long j3 = this.r;
        sb.append(j3);
        long j4 = this.s;
        if (j3 != j4) {
            sb.append('/');
            sb.append(j4);
        }
        return sb.toString();
    }
}
