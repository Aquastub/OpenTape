package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ks1 extends js1 implements te1, ue1, Comparable {
    public static final ConcurrentHashMap s = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ConcurrentHashMap t = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ks1 u = w(0);
    public static final ks1 v = w(-64800);
    public static final ks1 w = w(64800);
    public final int q;
    public final transient String r;

    public ks1(int i) {
        String sb;
        this.q = i;
        if (i == 0) {
            sb = "Z";
        } else {
            int abs = Math.abs(i);
            StringBuilder sb2 = new StringBuilder();
            int i2 = abs / 3600;
            int i3 = (abs / 60) % 60;
            sb2.append(i < 0 ? "-" : "+");
            sb2.append(i2 < 10 ? "0" : "");
            sb2.append(i2);
            sb2.append(i3 < 10 ? ":0" : ":");
            sb2.append(i3);
            int i4 = abs % 60;
            if (i4 != 0) {
                sb2.append(i4 < 10 ? ":0" : ":");
                sb2.append(i4);
            }
            sb = sb2.toString();
        }
        this.r = sb;
    }

    public static ks1 q(te1 te1Var) {
        ks1 ks1Var = (ks1) te1Var.u(fu1.h);
        if (ks1Var != null) {
            return ks1Var;
        }
        StringBuilder sb = new StringBuilder("Unable to obtain ZoneOffset from TemporalAccessor: ");
        sb.append(te1Var);
        al1.h(sb, te1Var.getClass().getName());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ks1 r(java.lang.String r7) {
        /*
            java.lang.String r0 = "offsetId"
            defpackage.us1.Q(r7, r0)
            java.util.concurrent.ConcurrentHashMap r0 = defpackage.ks1.t
            java.lang.Object r0 = r0.get(r7)
            ks1 r0 = (defpackage.ks1) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            int r0 = r7.length()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L63
            r1 = 3
            if (r0 == r1) goto L7f
            r4 = 5
            if (r0 == r4) goto L5a
            r5 = 6
            r6 = 4
            if (r0 == r5) goto L50
            r5 = 7
            if (r0 == r5) goto L43
            r1 = 9
            if (r0 != r1) goto L37
            int r0 = x(r7, r3, r2)
            int r1 = x(r7, r2, r6)
            int r2 = x(r7, r2, r5)
            goto L85
        L37:
            wr r0 = new wr
            java.lang.String r1 = "Invalid ID for ZoneOffset, invalid format: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        L43:
            int r0 = x(r7, r3, r2)
            int r1 = x(r7, r3, r1)
            int r2 = x(r7, r3, r4)
            goto L85
        L50:
            int r0 = x(r7, r3, r2)
            int r1 = x(r7, r2, r6)
        L58:
            r2 = r3
            goto L85
        L5a:
            int r0 = x(r7, r3, r2)
            int r1 = x(r7, r3, r1)
            goto L58
        L63:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            char r1 = r7.charAt(r3)
            r0.append(r1)
            java.lang.String r1 = "0"
            r0.append(r1)
            char r7 = r7.charAt(r2)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
        L7f:
            int r0 = x(r7, r3, r2)
            r1 = r3
            r2 = r1
        L85:
            char r3 = r7.charAt(r3)
            r4 = 43
            r5 = 45
            if (r3 == r4) goto L9e
            if (r3 != r5) goto L92
            goto L9e
        L92:
            wr r0 = new wr
            java.lang.String r1 = "Invalid ID for ZoneOffset, plus/minus not found when expected: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        L9e:
            if (r3 != r5) goto La8
            int r7 = -r0
            int r0 = -r1
            int r1 = -r2
            ks1 r7 = v(r7, r0, r1)
            return r7
        La8:
            ks1 r7 = v(r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks1.r(java.lang.String):ks1");
    }

    public static ks1 v(int i, int i2, int i3) {
        if (i < -18 || i > 18) {
            throw new wr(fo.i(i, "Zone offset hours not in valid range: value ", " is not in the range -18 to 18"));
        }
        if (i > 0) {
            if (i2 < 0 || i3 < 0) {
                throw new wr("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i < 0) {
            if (i2 > 0 || i3 > 0) {
                throw new wr("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i2 > 0 && i3 < 0) || (i2 < 0 && i3 > 0)) {
            throw new wr("Zone offset minutes and seconds must have the same sign");
        }
        if (Math.abs(i2) > 59) {
            throw new wr("Zone offset minutes not in valid range: abs(value) " + Math.abs(i2) + " is not in the range 0 to 59");
        }
        if (Math.abs(i3) > 59) {
            throw new wr("Zone offset seconds not in valid range: abs(value) " + Math.abs(i3) + " is not in the range 0 to 59");
        }
        if (Math.abs(i) == 18 && (Math.abs(i2) > 0 || Math.abs(i3) > 0)) {
            throw new wr("Zone offset not in valid range: -18:00 to +18:00");
        }
        return w((i2 * 60) + (i * 3600) + i3);
    }

    public static ks1 w(int i) {
        if (Math.abs(i) > 64800) {
            throw new wr("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i % DescriptorProtos.Edition.EDITION_LEGACY_VALUE != 0) {
            return new ks1(i);
        }
        Integer valueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = s;
        ks1 ks1Var = (ks1) concurrentHashMap.get(valueOf);
        if (ks1Var != null) {
            return ks1Var;
        }
        concurrentHashMap.putIfAbsent(valueOf, new ks1(i));
        ks1 ks1Var2 = (ks1) concurrentHashMap.get(valueOf);
        t.putIfAbsent(ks1Var2.r, ks1Var2);
        return ks1Var2;
    }

    public static int x(String str, boolean z, int i) {
        if (z && str.charAt(i - 1) != ':') {
            throw new wr("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
        }
        char charAt = str.charAt(i);
        char charAt2 = str.charAt(i + 1);
        if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
            return (charAt2 - '0') + ((charAt - '0') * 10);
        }
        throw new wr("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((ks1) obj).q - this.q;
    }

    @Override // defpackage.ue1
    public final se1 e(se1 se1Var) {
        return se1Var.n(this.q, vh.OFFSET_SECONDS);
    }

    @Override // defpackage.js1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ks1) {
            if (this.q == ((ks1) obj).q) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.js1
    public final String getId() {
        return this.r;
    }

    @Override // defpackage.js1
    public final ps1 h() {
        return new os1(this);
    }

    @Override // defpackage.js1
    public final int hashCode() {
        return this.q;
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        if (ve1Var == vh.OFFSET_SECONDS) {
            return this.q;
        }
        if (ve1Var instanceof vh) {
            throw new wr(fo.k("Unsupported field: ", ve1Var));
        }
        return ve1Var.h(this);
    }

    @Override // defpackage.te1
    public final int l(ve1 ve1Var) {
        if (ve1Var == vh.OFFSET_SECONDS) {
            return this.q;
        }
        if (ve1Var instanceof vh) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return o(ve1Var).a(i(ve1Var), ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return ve1Var instanceof vh ? ve1Var == vh.OFFSET_SECONDS : ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        if (ve1Var == vh.OFFSET_SECONDS) {
            return ve1Var.range();
        }
        if (ve1Var instanceof vh) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return ve1Var.e(this);
    }

    @Override // defpackage.js1
    public final String toString() {
        return this.r;
    }

    @Override // defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.h || we1Var == fu1.g) {
            return this;
        }
        if (we1Var == fu1.i || we1Var == fu1.j || we1Var == fu1.f || we1Var == fu1.e || we1Var == fu1.d) {
            return null;
        }
        return we1Var.e(this);
    }
}
