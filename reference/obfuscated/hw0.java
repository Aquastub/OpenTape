package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hw0 extends us1 implements Serializable {
    public static final hw0 F = new hw0(0, 0, 0);
    public static final Pattern G = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
    public final int C;
    public final int D;
    public final int E;

    public hw0(int i, int i2, int i3) {
        this.C = i;
        this.D = i2;
        this.E = i3;
    }

    public static hw0 j0(int i, int i2, int i3) {
        return ((i | i2) | i3) == 0 ? F : new hw0(i, i2, i3);
    }

    public static hw0 l0(String str) {
        us1.Q(str, "text");
        Matcher matcher = G.matcher(str);
        if (matcher.matches()) {
            int i = "-".equals(matcher.group(1)) ? -1 : 1;
            String group = matcher.group(2);
            String group2 = matcher.group(3);
            String group3 = matcher.group(4);
            String group4 = matcher.group(5);
            if (group != null || group2 != null || group3 != null || group4 != null) {
                try {
                    int m0 = m0(i, str, group);
                    int m02 = m0(i, str, group2);
                    int m03 = m0(i, str, group3);
                    int m04 = m0(i, str, group4);
                    int U = us1.U(m03, 7);
                    int i2 = m04 + U;
                    if ((m04 ^ i2) < 0 && (m04 ^ U) >= 0) {
                        throw new ArithmeticException("Addition overflows an int: " + m04 + " + " + U);
                    }
                    return j0(m0, m02, i2);
                } catch (NumberFormatException e) {
                    throw ((ns) new ns(str, "Text cannot be parsed to a Period").initCause(e));
                }
            }
        }
        throw new ns(str, "Text cannot be parsed to a Period");
    }

    public static int m0(int i, CharSequence charSequence, String str) {
        if (str == null) {
            return 0;
        }
        try {
            return us1.U(Integer.parseInt(str), i);
        } catch (ArithmeticException e) {
            throw ((ns) new ns(charSequence, "Text cannot be parsed to a Period").initCause(e));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hw0) {
            hw0 hw0Var = (hw0) obj;
            if (this.C == hw0Var.C && this.D == hw0Var.D && this.E == hw0Var.E) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.E, 16) + Integer.rotateLeft(this.D, 8) + this.C;
    }

    public final hw0 k0() {
        long n0 = n0();
        long j = n0 / 12;
        int i = (int) (n0 % 12);
        return (j == ((long) this.C) && i == this.D) ? this : j0(us1.Z(j), i, this.E);
    }

    public final long n0() {
        return (this.C * 12) + this.D;
    }

    public final String toString() {
        if (this == F) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i = this.C;
        if (i != 0) {
            sb.append(i);
            sb.append('Y');
        }
        int i2 = this.D;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        int i3 = this.E;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }
}
