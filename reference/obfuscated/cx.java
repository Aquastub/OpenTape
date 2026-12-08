package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cx implements Comparable {
    public static final long q;
    public static final long r;
    public static final /* synthetic */ int s = 0;
    public final long p;

    static {
        int i = dx.a;
        q = us1.s(4611686018427387903L);
        r = us1.s(-4611686018427387903L);
    }

    public static final long d(long j, long j2) {
        long j3 = j2 / 1000000;
        long j4 = j + j3;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return us1.s(ef0.V(j4));
        }
        return us1.u((j4 * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void e(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        CharSequence charSequence;
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String valueOf = String.valueOf(i2);
            valueOf.getClass();
            if (i3 < 0) {
                t0.k(fo.i(i3, "Desired length ", " is less than zero."));
                return;
            }
            if (i3 <= valueOf.length()) {
                charSequence = valueOf.subSequence(0, valueOf.length());
            } else {
                StringBuilder sb2 = new StringBuilder(i3);
                int length = i3 - valueOf.length();
                int i4 = 1;
                if (1 <= length) {
                    while (true) {
                        sb2.append('0');
                        if (i4 == length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                sb2.append((CharSequence) valueOf);
                charSequence = sb2;
            }
            String obj = charSequence.toString();
            int i5 = -1;
            int length2 = obj.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i6 = length2 - 1;
                    if (obj.charAt(length2) != '0') {
                        i5 = length2;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length2 = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (z || i7 >= 3) {
                sb.append((CharSequence) obj, 0, ((i5 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) obj, 0, i7);
            }
        }
        sb.append(str);
    }

    public static int g(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i = (((int) j) & 1) - (((int) j2) & 1);
            return j < 0 ? -i : i;
        }
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static final long h(long j) {
        return ((((int) j) & 1) != 1 || j(j)) ? m(j, fx.MILLISECONDS) : j >> 1;
    }

    public static final int i(long j) {
        if (j(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final boolean j(long j) {
        return j == q || j == r;
    }

    public static final long k(long j, long j2) {
        if (j(j)) {
            if (!j(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            t0.k("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (j(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? d(j >> 1, j2 >> 1) : d(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        return i == 0 ? (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? us1.s(j3 / 1000000) : us1.u(j3) : us1.t(j3);
    }

    public static final double l(long j, fx fxVar) {
        if (j == q) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == r) {
            return Double.NEGATIVE_INFINITY;
        }
        return fu1.h(j >> 1, (((int) j) & 1) == 0 ? fx.NANOSECONDS : fx.MILLISECONDS, fxVar);
    }

    public static final long m(long j, fx fxVar) {
        if (j == q) {
            return Long.MAX_VALUE;
        }
        if (j == r) {
            return Long.MIN_VALUE;
        }
        return fxVar.p.convert(j >> 1, ((((int) j) & 1) == 0 ? fx.NANOSECONDS : fx.MILLISECONDS).p);
    }

    public static String n(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == q) {
            return "Infinity";
        }
        if (j == r) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = o(j);
        }
        long m = m(j, fx.DAYS);
        int m2 = j(j) ? 0 : (int) (m(j, fx.HOURS) % 24);
        int m3 = j(j) ? 0 : (int) (m(j, fx.MINUTES) % 60);
        int m4 = j(j) ? 0 : (int) (m(j, fx.SECONDS) % 60);
        int i2 = i(j);
        boolean z2 = m != 0;
        boolean z3 = m2 != 0;
        boolean z4 = m3 != 0;
        boolean z5 = (m4 == 0 && i2 == 0) ? false : true;
        if (z2) {
            sb.append(m);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m2);
            sb.append('h');
            i = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(m3);
            sb.append('m');
            i = i4;
        }
        if (z5) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (m4 != 0 || z2 || z3 || z4) {
                e(sb, m4, i2, 9, "s", false);
            } else if (i2 >= 1000000) {
                e(sb, i2 / 1000000, i2 % 1000000, 6, "ms", false);
            } else if (i2 >= 1000) {
                e(sb, i2 / 1000, i2 % 1000, 3, "us", false);
            } else {
                sb.append(i2);
                sb.append("ns");
            }
            i = i5;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long o(long j) {
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        int i = dx.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return g(this.p, ((cx) obj).p);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cx) {
            return this.p == ((cx) obj).p;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.p);
    }

    public final String toString() {
        return n(this.p);
    }
}
