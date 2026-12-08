package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cs implements bs {
    public final ve1 p;
    public final int q;
    public final boolean r;

    public cs(ve1 ve1Var) {
        us1.Q(ve1Var, "field");
        gl1 range = ve1Var.range();
        if (range.p != range.q || range.r != range.s) {
            t0.k(fo.k("Field must have a fixed set of values: ", ve1Var));
            throw null;
        }
        this.p = ve1Var;
        this.q = 9;
        this.r = true;
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        boolean z = msVar.c;
        ys ysVar = (ys) msVar.d;
        int i2 = z ? this.q : 9;
        int length = charSequence.length();
        if (i != length) {
            if (this.r) {
                char charAt = charSequence.charAt(i);
                ysVar.getClass();
                if (charAt == '.') {
                    i++;
                }
            }
            int i3 = i;
            if (i3 > length) {
                return ~i3;
            }
            int min = Math.min(i2 + i3, length);
            int i4 = 0;
            int i5 = i3;
            while (true) {
                if (i5 >= min) {
                    break;
                }
                int i6 = i5 + 1;
                char charAt2 = charSequence.charAt(i5);
                ysVar.getClass();
                int i7 = charAt2 - '0';
                if (i7 < 0 || i7 > 9) {
                    i7 = -1;
                }
                if (i7 >= 0) {
                    i4 = (i4 * 10) + i7;
                    i5 = i6;
                } else if (i6 < i3) {
                    return ~i3;
                }
            }
            BigDecimal movePointLeft = new BigDecimal(i4).movePointLeft(i5 - i3);
            gl1 range = this.p.range();
            BigDecimal valueOf = BigDecimal.valueOf(range.p);
            return msVar.e(this.p, movePointLeft.multiply(BigDecimal.valueOf(range.s).subtract(valueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(valueOf).longValueExact(), i3, i5);
        }
        return i;
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        ve1 ve1Var = this.p;
        Long d = j8Var.d(ve1Var);
        if (d == null) {
            return false;
        }
        ys ysVar = (ys) j8Var.d;
        long longValue = d.longValue();
        gl1 range = ve1Var.range();
        range.b(longValue, ve1Var);
        BigDecimal valueOf = BigDecimal.valueOf(range.p);
        BigDecimal add = BigDecimal.valueOf(range.s).subtract(valueOf).add(BigDecimal.ONE);
        BigDecimal subtract = BigDecimal.valueOf(longValue).subtract(valueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal divide = subtract.divide(add, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (divide.compareTo(bigDecimal) != 0) {
            bigDecimal = divide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : divide.stripTrailingZeros();
        }
        if (bigDecimal.scale() == 0) {
            return true;
        }
        String substring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), 0), this.q), roundingMode).toPlainString().substring(2);
        ysVar.getClass();
        if (this.r) {
            sb.append('.');
        }
        sb.append(substring);
        return true;
    }

    public final String toString() {
        return "Fraction(" + this.p + ",0," + this.q + (this.r ? ",DecimalPoint" : "") + ")";
    }
}
