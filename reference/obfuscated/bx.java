package defpackage;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bx implements Comparable, Serializable {
    public static final bx r = new bx(0, 0);
    public static final BigInteger s = BigInteger.valueOf(1000000000);
    public final long p;
    public final int q;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)D)?(T(?:([-+]?[0-9]+)H)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)(?:[.,]([0-9]{0,9}))?S)?)?", 2);
    }

    public bx(int i, long j) {
        this.p = j;
        this.q = i;
    }

    public static bx d(qe0 qe0Var, qe0 qe0Var2) {
        yh yhVar = yh.SECONDS;
        long j = qe0Var.j(qe0Var2, yhVar);
        vh vhVar = vh.NANO_OF_SECOND;
        long j2 = 0;
        if (qe0Var.m(vhVar) && qe0Var2.m(vhVar)) {
            try {
                long i = qe0Var.i(vhVar);
                long i2 = qe0Var2.i(vhVar) - i;
                if (j > 0 && i2 < 0) {
                    i2 += 1000000000;
                } else if (j < 0 && i2 > 0) {
                    i2 -= 1000000000;
                } else if (j == 0 && i2 != 0) {
                    try {
                        j = qe0Var.j(qe0Var2.n(i, vhVar), yhVar);
                    } catch (ArithmeticException | wr unused) {
                    }
                }
                j2 = i2;
            } catch (ArithmeticException | wr unused2) {
            }
        }
        return j(j, j2);
    }

    public static bx e(int i, long j) {
        return (((long) i) | j) == 0 ? r : new bx(i, j);
    }

    public static bx g(BigDecimal bigDecimal) {
        BigInteger bigIntegerExact = bigDecimal.movePointRight(9).toBigIntegerExact();
        BigInteger[] divideAndRemainder = bigIntegerExact.divideAndRemainder(s);
        if (divideAndRemainder[0].bitLength() <= 63) {
            return j(divideAndRemainder[0].longValue(), divideAndRemainder[1].intValue());
        }
        throw new ArithmeticException("Exceeds capacity of Duration: " + bigIntegerExact);
    }

    public static bx i(long j) {
        long j2 = j / 1000000000;
        int i = (int) (j % 1000000000);
        if (i < 0) {
            i += 1000000000;
            j2--;
        }
        return e(i, j2);
    }

    public static bx j(long j, long j2) {
        return e(us1.x(1000000000, j2), us1.T(j, us1.w(j2, 1000000000L)));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        bx bxVar = (bx) obj;
        int n = us1.n(this.p, bxVar.p);
        return n != 0 ? n : this.q - bxVar.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bx) {
            bx bxVar = (bx) obj;
            if (this.p == bxVar.p && this.q == bxVar.q) {
                return true;
            }
        }
        return false;
    }

    public final bx h(long j) {
        return j == 0 ? r : j == 1 ? this : g(BigDecimal.valueOf(this.p).add(BigDecimal.valueOf(this.q, 9)).multiply(BigDecimal.valueOf(j)));
    }

    public final int hashCode() {
        long j = this.p;
        return (this.q * 51) + ((int) (j ^ (j >>> 32)));
    }

    public final bx k(bx bxVar) {
        long j = bxVar.p;
        long j2 = bxVar.q;
        if ((j | j2) == 0) {
            return this;
        }
        return j(us1.T(us1.T(this.p, j), j2 / 1000000000), this.q + (j2 % 1000000000));
    }

    public final se1 l(se1 se1Var) {
        long j = this.p;
        if (j != 0) {
            se1Var = ((qe0) se1Var).d(j, yh.SECONDS);
        }
        int i = this.q;
        if (i == 0) {
            return se1Var;
        }
        return ((qe0) se1Var).d(i, yh.NANOS);
    }

    public final String toString() {
        if (this == r) {
            return "PT0S";
        }
        long j = this.p;
        long j2 = j / 3600;
        int i = (int) ((j % 3600) / 60);
        int i2 = (int) (j % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j2 != 0) {
            sb.append(j2);
            sb.append('H');
        }
        if (i != 0) {
            sb.append(i);
            sb.append('M');
        }
        int i3 = this.q;
        if (i2 == 0 && i3 == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (i2 >= 0 || i3 <= 0) {
            sb.append(i2);
        } else if (i2 == -1) {
            sb.append("-0");
        } else {
            sb.append(i2 + 1);
        }
        if (i3 > 0) {
            int length = sb.length();
            if (i2 < 0) {
                sb.append(2000000000 - i3);
            } else {
                sb.append(i3 + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }
}
