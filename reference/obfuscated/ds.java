package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ds implements bs {
    public static volatile AbstractMap.SimpleImmutableEntry q;
    public final /* synthetic */ int p;

    public /* synthetic */ ds(int i) {
        this.p = i;
    }

    public static js1 a(Set set, String str, boolean z) {
        if (str == null) {
            return null;
        }
        if (z) {
            if (set.contains(str)) {
                return js1.k(str);
            }
            return null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.equalsIgnoreCase(str)) {
                return js1.k(str2);
            }
        }
        return null;
    }

    public static int b(ms msVar, CharSequence charSequence, int i, int i2) {
        String upperCase = charSequence.subSequence(i, i2).toString().toUpperCase();
        ms msVar2 = new ms(msVar);
        if (i2 < charSequence.length() && msVar.a(charSequence.charAt(i2), 'Z')) {
            msVar.d(js1.p(upperCase, ks1.u));
            return i2;
        }
        int d = fs.s.d(msVar2, charSequence, i2);
        if (d < 0) {
            msVar.d(js1.p(upperCase, ks1.u));
            return i2;
        }
        msVar.d(js1.p(upperCase, ks1.w((int) msVar2.c(vh.OFFSET_SECONDS).longValue())));
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    @Override // defpackage.bs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(defpackage.ms r20, java.lang.CharSequence r21, int r22) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ds.d(ms, java.lang.CharSequence, int):int");
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        switch (this.p) {
            case 0:
                Long d = j8Var.d(vh.INSTANT_SECONDS);
                vs vsVar = (vs) j8Var.c;
                vh vhVar = vh.NANO_OF_SECOND;
                Long valueOf = vsVar.m(vhVar) ? Long.valueOf(vsVar.i(vhVar)) : 0L;
                if (d == null) {
                    return false;
                }
                long longValue = d.longValue();
                int a = vhVar.q.a(valueOf.longValue(), vhVar);
                if (longValue >= -62167219200L) {
                    long j = longValue - 253402300800L;
                    long w = us1.w(j, 315569520000L) + 1;
                    sl0 A0 = sl0.A0((((j % 315569520000L) + 315569520000L) % 315569520000L) - 62167219200L, 0, ks1.u);
                    if (w > 0) {
                        sb.append('+');
                        sb.append(w);
                    }
                    sb.append(A0);
                    if (A0.x.y == 0) {
                        sb.append(":00");
                    }
                } else {
                    long j2 = longValue + 62167219200L;
                    long j3 = j2 / 315569520000L;
                    long j4 = j2 % 315569520000L;
                    sl0 A02 = sl0.A0(j4 - 62167219200L, 0, ks1.u);
                    int length = sb.length();
                    sb.append(A02);
                    if (A02.x.y == 0) {
                        sb.append(":00");
                    }
                    if (j3 < 0) {
                        if (A02.w.w == -10000) {
                            sb.replace(length, length + 2, Long.toString(j3 - 1));
                        } else if (j4 == 0) {
                            sb.insert(length, j3);
                        } else {
                            sb.insert(length + 1, Math.abs(j3));
                        }
                    }
                }
                if (a != 0) {
                    sb.append('.');
                    if (a % 1000000 == 0) {
                        sb.append(Integer.toString((a / 1000000) + 1000).substring(1));
                    } else if (a % 1000 == 0) {
                        sb.append(Integer.toString((a / 1000) + 1000000).substring(1));
                    } else {
                        sb.append(Integer.toString(a + 1000000000).substring(1));
                    }
                }
                sb.append('Z');
                return true;
            default:
                po poVar = ks.f;
                vs vsVar2 = (vs) j8Var.c;
                Object u = vsVar2.u(poVar);
                if (u == null && j8Var.b == 0) {
                    throw new wr("Unable to extract value: " + vsVar2.getClass());
                }
                js1 js1Var = (js1) u;
                if (js1Var == null) {
                    return false;
                }
                sb.append(js1Var.getId());
                return true;
        }
    }

    public final String toString() {
        switch (this.p) {
            case 0:
                return "Instant()";
            default:
                return "ZoneRegionId()";
        }
    }
}
