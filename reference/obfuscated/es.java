package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.math.BigInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class es implements bs {
    public static final int[] u = {0, 10, 100, 1000, UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS, 100000, 1000000, 10000000, 100000000, 1000000000};
    public final ve1 p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;

    public es(ve1 ve1Var, int i, int i2, int i3) {
        this.p = ve1Var;
        this.q = i;
        this.r = i2;
        this.s = i3;
        this.t = 0;
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        long j;
        BigInteger bigInteger;
        int i4;
        ys ysVar;
        boolean z5;
        int length = charSequence.length();
        if (i == length) {
            return ~i;
        }
        char charAt = charSequence.charAt(i);
        ys ysVar2 = (ys) msVar.d;
        ysVar2.getClass();
        int i5 = this.r;
        int i6 = this.s;
        int i7 = this.q;
        if (charAt == '+') {
            boolean z6 = msVar.c;
            boolean z7 = i7 == i5;
            int A = fo.A(i6);
            if (A == 0 ? z6 : !(A == 1 || A == 4 || (!z6 && !z7))) {
                return ~i;
            }
            i2 = i + 1;
            z2 = true;
            z = false;
        } else {
            ysVar2.getClass();
            if (charAt == '-') {
                boolean z8 = msVar.c;
                boolean z9 = i7 == i5;
                int A2 = fo.A(i6);
                if (A2 != 0 && A2 != 1 && A2 != 4 && (z8 || z9)) {
                    return ~i;
                }
                i2 = i + 1;
                z = true;
            } else {
                if (i6 == 2 && msVar.c) {
                    return ~i;
                }
                i2 = i;
                z = false;
            }
            z2 = false;
        }
        boolean z10 = msVar.c;
        int i8 = this.t;
        int i9 = (z10 || i8 == -1 || (i8 > 0 && i7 == i5 && i6 == 4)) ? i7 : 1;
        int i10 = i2 + i9;
        if (i10 > length) {
            return ~i2;
        }
        if (!z10 && i8 != -1 && (i8 <= 0 || i7 != i5 || i6 != 4)) {
            i5 = 9;
        }
        int i11 = 0;
        int max = Math.max(i8, 0) + i5;
        while (i11 < 2) {
            int min = Math.min(i2 + max, length);
            int i12 = i2;
            long j2 = 0;
            BigInteger bigInteger2 = null;
            while (true) {
                if (i12 >= min) {
                    z3 = z;
                    i4 = length;
                    break;
                }
                int i13 = i12 + 1;
                char charAt2 = charSequence.charAt(i12);
                ysVar2.getClass();
                z3 = z;
                int i14 = charAt2 - '0';
                i4 = length;
                if (i14 < 0 || i14 > 9) {
                    i14 = -1;
                }
                if (i14 >= 0) {
                    if (i13 - i2 > 18) {
                        if (bigInteger2 == null) {
                            bigInteger2 = BigInteger.valueOf(j2);
                        }
                        ysVar = ysVar2;
                        z5 = z2;
                        bigInteger2 = bigInteger2.multiply(BigInteger.TEN).add(BigInteger.valueOf(i14));
                    } else {
                        ysVar = ysVar2;
                        z5 = z2;
                        j2 = (j2 * 10) + i14;
                    }
                    i12 = i13;
                    length = i4;
                    z = z3;
                    ysVar2 = ysVar;
                    z2 = z5;
                } else if (i12 < i10) {
                    return ~i2;
                }
            }
            ys ysVar3 = ysVar2;
            z4 = z2;
            if (i8 <= 0 || i11 != 0) {
                i3 = i12;
                bigInteger = bigInteger2;
                j = j2;
                break;
            }
            max = Math.max(i9, (i12 - i2) - i8);
            i11++;
            length = i4;
            z = z3;
            ysVar2 = ysVar3;
            z2 = z4;
        }
        z3 = z;
        z4 = z2;
        i3 = i2;
        j = 0;
        bigInteger = null;
        if (z3) {
            if (bigInteger != null) {
                if (bigInteger.equals(BigInteger.ZERO) && msVar.c) {
                    return ~(i2 - 1);
                }
                bigInteger = bigInteger.negate();
            } else {
                if (j == 0 && msVar.c) {
                    return ~(i2 - 1);
                }
                j = -j;
            }
        } else if (i6 == 5 && msVar.c) {
            int i15 = i3 - i2;
            if (z4) {
                if (i15 <= i7) {
                    return ~(i2 - 1);
                }
            } else if (i15 > i7) {
                return ~i2;
            }
        }
        if (bigInteger == null) {
            return msVar.e(this.p, j, i2, i3);
        }
        if (bigInteger.bitLength() > 63) {
            bigInteger = bigInteger.divide(BigInteger.TEN);
            i3--;
        }
        return msVar.e(this.p, bigInteger.longValue(), i2, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0069, code lost:
    
        if (r10 != 4) goto L41;
     */
    @Override // defpackage.bs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(defpackage.j8 r11, java.lang.StringBuilder r12) {
        /*
            r10 = this;
            ve1 r0 = r10.p
            java.lang.Long r1 = r11.d(r0)
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r1.longValue()
            java.lang.Object r11 = r11.d
            ys r11 = (defpackage.ys) r11
            r5 = -9223372036854775808
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L1b
            java.lang.String r1 = "9223372036854775808"
            goto L23
        L1b:
            long r5 = java.lang.Math.abs(r3)
            java.lang.String r1 = java.lang.Long.toString(r5)
        L23:
            int r5 = r1.length()
            java.lang.String r6 = " cannot be printed as the value "
            java.lang.String r7 = "Field "
            int r8 = r10.r
            if (r5 > r8) goto La2
            r11.getClass()
            r8 = 0
            int r11 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r5 = r10.q
            r8 = 4
            r9 = 1
            int r10 = r10.s
            if (r11 < 0) goto L5e
            int r10 = defpackage.fo.A(r10)
            r11 = 43
            if (r10 == r9) goto L5a
            if (r10 == r8) goto L49
            goto L8e
        L49:
            r10 = 19
            if (r5 >= r10) goto L8e
            int[] r10 = defpackage.es.u
            r10 = r10[r5]
            long r6 = (long) r10
            int r10 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r10 < 0) goto L8e
            r12.append(r11)
            goto L8e
        L5a:
            r12.append(r11)
            goto L8e
        L5e:
            int r10 = defpackage.fo.A(r10)
            if (r10 == 0) goto L89
            if (r10 == r9) goto L89
            r11 = 3
            if (r10 == r11) goto L6c
            if (r10 == r8) goto L89
            goto L8e
        L6c:
            wr r10 = new wr
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r7)
            r11.append(r0)
            r11.append(r6)
            r11.append(r3)
            java.lang.String r12 = " cannot be negative according to the SignStyle"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L89:
            r10 = 45
            r12.append(r10)
        L8e:
            int r10 = r1.length()
            int r10 = r5 - r10
            if (r2 >= r10) goto L9e
            r10 = 48
            r12.append(r10)
            int r2 = r2 + 1
            goto L8e
        L9e:
            r12.append(r1)
            return r9
        La2:
            wr r10 = new wr
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r7)
            r11.append(r0)
            r11.append(r6)
            r11.append(r3)
            java.lang.String r12 = " exceeds the maximum print width of "
            java.lang.String r11 = defpackage.fo.r(r11, r12, r8)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es.e(j8, java.lang.StringBuilder):boolean");
    }

    public final String toString() {
        ve1 ve1Var = this.p;
        int i = this.s;
        int i2 = this.r;
        int i3 = this.q;
        if (i3 == 1 && i2 == 19 && i == 1) {
            return "Value(" + ve1Var + ")";
        }
        if (i3 == i2 && i == 4) {
            return "Value(" + ve1Var + "," + i3 + ")";
        }
        StringBuilder sb = new StringBuilder("Value(");
        sb.append(ve1Var);
        sb.append(",");
        sb.append(i3);
        sb.append(",");
        sb.append(i2);
        sb.append(",");
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "EXCEEDS_PAD" : "NOT_NEGATIVE" : "NEVER" : "ALWAYS" : "NORMAL");
        sb.append(")");
        return sb.toString();
    }

    public es(ve1 ve1Var, int i, int i2, int i3, int i4) {
        this.p = ve1Var;
        this.q = i;
        this.r = i2;
        this.s = i3;
        this.t = i4;
    }
}
