package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fs implements bs {
    public static final String[] r = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS"};
    public static final fs s = new fs("Z", "+HH:MM:ss");
    public final String p;
    public final int q;

    static {
        new fs("0", "+HH:MM:ss");
    }

    public fs(String str, String str2) {
        this.p = str;
        for (int i = 0; i < 9; i++) {
            if (r[i].equals(str2)) {
                this.q = i;
                return;
            }
        }
        t0.k("Invalid zone offset pattern: ".concat(str2));
        throw null;
    }

    public final boolean a(int[] iArr, int i, CharSequence charSequence, boolean z) {
        int i2 = this.q;
        if ((i2 + 3) / 2 < i) {
            return false;
        }
        int i3 = iArr[0];
        if (i2 % 2 == 0 && i > 1) {
            int i4 = i3 + 1;
            if (i4 <= charSequence.length() && charSequence.charAt(i3) == ':') {
                i3 = i4;
            }
            return z;
        }
        int i5 = i3 + 2;
        if (i5 <= charSequence.length()) {
            int i6 = i3 + 1;
            char charAt = charSequence.charAt(i3);
            char charAt2 = charSequence.charAt(i6);
            if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
                int i7 = (charAt2 - '0') + ((charAt - '0') * 10);
                if (i7 >= 0 && i7 <= 59) {
                    iArr[i] = i7;
                    iArr[0] = i5;
                    return false;
                }
            }
        }
        return z;
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        int length = charSequence.length();
        int length2 = this.p.length();
        if (length2 == 0) {
            if (i == length) {
                return msVar.e(vh.OFFSET_SECONDS, 0L, i, i);
            }
        } else {
            if (i == length) {
                return ~i;
            }
            if (msVar.f(charSequence, i, this.p, 0, length2)) {
                return msVar.e(vh.OFFSET_SECONDS, 0L, i, i + length2);
            }
        }
        char charAt = charSequence.charAt(i);
        if (charAt == '+' || charAt == '-') {
            int i2 = charAt == '-' ? -1 : 1;
            int[] iArr = new int[4];
            iArr[0] = i + 1;
            if (!a(iArr, 1, charSequence, true)) {
                if (!a(iArr, 2, charSequence, this.q >= 3) && !a(iArr, 3, charSequence, false)) {
                    return msVar.e(vh.OFFSET_SECONDS, ((iArr[2] * 60) + (iArr[1] * 3600) + iArr[3]) * i2, i, iArr[0]);
                }
            }
        }
        return length2 == 0 ? msVar.e(vh.OFFSET_SECONDS, 0L, i, i + length2) : ~i;
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        Long d = j8Var.d(vh.OFFSET_SECONDS);
        if (d == null) {
            return false;
        }
        int Z = us1.Z(d.longValue());
        String str = this.p;
        if (Z == 0) {
            sb.append(str);
            return true;
        }
        int abs = Math.abs((Z / 3600) % 100);
        int abs2 = Math.abs((Z / 60) % 60);
        int abs3 = Math.abs(Z % 60);
        int length = sb.length();
        sb.append(Z < 0 ? "-" : "+");
        sb.append((char) ((abs / 10) + 48));
        sb.append((char) ((abs % 10) + 48));
        int i = this.q;
        if (i >= 3 || (i >= 1 && abs2 > 0)) {
            int i2 = i % 2;
            sb.append(i2 == 0 ? ":" : "");
            sb.append((char) ((abs2 / 10) + 48));
            sb.append((char) ((abs2 % 10) + 48));
            abs += abs2;
            if (i >= 7 || (i >= 5 && abs3 > 0)) {
                sb.append(i2 == 0 ? ":" : "");
                sb.append((char) ((abs3 / 10) + 48));
                sb.append((char) ((abs3 % 10) + 48));
                abs += abs3;
            }
        }
        if (abs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    public final String toString() {
        return ev.u(new StringBuilder("Offset("), r[this.q], ",'", this.p.replace("'", "''"), "')");
    }
}
