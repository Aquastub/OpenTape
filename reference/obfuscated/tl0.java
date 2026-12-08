package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tl0 extends vs implements se1, ue1, Comparable, Serializable {
    public static final tl0 A;
    public static final tl0 B;
    public static final tl0 C;
    public static final tl0[] D = new tl0[24];
    public final byte w;
    public final byte x;
    public final byte y;
    public final int z;

    static {
        int i = 0;
        while (true) {
            tl0[] tl0VarArr = D;
            if (i >= tl0VarArr.length) {
                tl0 tl0Var = tl0VarArr[0];
                C = tl0Var;
                tl0 tl0Var2 = tl0VarArr[12];
                A = tl0Var;
                B = new tl0(23, 59, 59, 999999999);
                return;
            }
            tl0VarArr[i] = new tl0(i, 0, 0, 0);
            i++;
        }
    }

    public tl0(int i, int i2, int i3, int i4) {
        this.w = (byte) i;
        this.x = (byte) i2;
        this.y = (byte) i3;
        this.z = i4;
    }

    public static tl0 A0(long j) {
        vh.SECOND_OF_DAY.j(j);
        int i = (int) (j / 3600);
        long j2 = j - (i * 3600);
        return v0(i, (int) (j2 / 60), (int) (j2 - (r1 * 60)), 0);
    }

    public static tl0 v0(int i, int i2, int i3, int i4) {
        return ((i2 | i3) | i4) == 0 ? D[i] : new tl0(i, i2, i3, i4);
    }

    public static tl0 w0(te1 te1Var) {
        tl0 tl0Var = (tl0) te1Var.u(fu1.j);
        if (tl0Var != null) {
            return tl0Var;
        }
        StringBuilder sb = new StringBuilder("Unable to obtain LocalTime from TemporalAccessor: ");
        sb.append(te1Var);
        al1.h(sb, te1Var.getClass().getName());
        return null;
    }

    public static tl0 y0(int i, int i2) {
        vh.HOUR_OF_DAY.j(i);
        if (i2 == 0) {
            return D[i];
        }
        vh.MINUTE_OF_HOUR.j(i2);
        return new tl0(i, i2, 0, 0);
    }

    public static tl0 z0(long j) {
        vh.NANO_OF_DAY.j(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (i * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (i2 * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return v0(i, i2, i3, (int) (j3 - (i3 * 1000000000)));
    }

    @Override // defpackage.se1
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public final tl0 s(long j, xe1 xe1Var) {
        if (!(xe1Var instanceof yh)) {
            return (tl0) xe1Var.d(this, j);
        }
        switch ((yh) xe1Var) {
            case NANOS:
                return E0(j);
            case MICROS:
                return E0((j % 86400000000L) * 1000);
            case MINUTES:
                return E0((j % 86400000) * 1000000);
            case SECONDS:
                return F0(j);
            case MINUTES:
                return D0(j);
            case HOURS:
                return C0(j);
            case HALF_DAYS:
                return C0((j % 2) * 12);
            default:
                b20.d(xe1Var);
                return null;
        }
    }

    public final tl0 C0(long j) {
        if (j == 0) {
            return this;
        }
        return v0(((((int) (j % 24)) + this.w) + 24) % 24, this.x, this.y, this.z);
    }

    public final tl0 D0(long j) {
        if (j != 0) {
            int i = (this.w * 60) + this.x;
            int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
            if (i != i2) {
                return v0(i2 / 60, i2 % 60, this.y, this.z);
            }
        }
        return this;
    }

    public final tl0 E0(long j) {
        if (j != 0) {
            long G0 = G0();
            long j2 = (((j % 86400000000000L) + G0) + 86400000000000L) % 86400000000000L;
            if (G0 != j2) {
                return v0((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
            }
        }
        return this;
    }

    public final tl0 F0(long j) {
        if (j != 0) {
            int i = (this.x * 60) + (this.w * 3600) + this.y;
            int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
            if (i != i2) {
                return v0(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.z);
            }
        }
        return this;
    }

    public final long G0() {
        return (this.y * 1000000000) + (this.x * 60000000000L) + (this.w * 3600000000000L) + this.z;
    }

    public final int H0() {
        return (this.x * 60) + (this.w * 3600) + this.y;
    }

    @Override // defpackage.se1
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final tl0 n(long j, ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return (tl0) ve1Var.g(this, j);
        }
        vh vhVar = (vh) ve1Var;
        vhVar.j(j);
        int ordinal = vhVar.ordinal();
        int i = this.z;
        byte b = this.y;
        byte b2 = this.x;
        byte b3 = this.w;
        switch (ordinal) {
            case 0:
                return J0((int) j);
            case 1:
                return z0(j);
            case 2:
                return J0(((int) j) * 1000);
            case 3:
                return z0(j * 1000);
            case 4:
                return J0(((int) j) * 1000000);
            case 5:
                return z0(j * 1000000);
            case 6:
                int i2 = (int) j;
                if (b != i2) {
                    vh.SECOND_OF_MINUTE.j(i2);
                    return v0(b3, b2, i2, i);
                }
                return this;
            case 7:
                return F0(j - H0());
            case 8:
                int i3 = (int) j;
                if (b2 != i3) {
                    vh.MINUTE_OF_HOUR.j(i3);
                    return v0(b3, i3, b, i);
                }
                return this;
            case 9:
                return D0(j - ((b3 * 60) + b2));
            case 10:
                return C0(j - (b3 % 12));
            case 11:
                if (j == 12) {
                    j = 0;
                }
                return C0(j - (b3 % 12));
            case 12:
                int i4 = (int) j;
                if (b3 != i4) {
                    vh.HOUR_OF_DAY.j(i4);
                    return v0(i4, b2, b, i);
                }
                return this;
            case 13:
                if (j == 24) {
                    j = 0;
                }
                int i5 = (int) j;
                if (b3 != i5) {
                    vh.HOUR_OF_DAY.j(i5);
                    return v0(i5, b2, b, i);
                }
                return this;
            case 14:
                return C0((j - (b3 / 12)) * 12);
            default:
                throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
    }

    public final tl0 J0(int i) {
        if (this.z == i) {
            return this;
        }
        vh.NANO_OF_SECOND.j(i);
        return v0(this.w, this.x, this.y, i);
    }

    @Override // defpackage.se1
    public final se1 d(long j, xe1 xe1Var) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = s(Long.MAX_VALUE, xe1Var);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.s(j2, xe1Var);
    }

    @Override // defpackage.ue1
    public final se1 e(se1 se1Var) {
        return se1Var.n(G0(), vh.NANO_OF_DAY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tl0) {
            tl0 tl0Var = (tl0) obj;
            if (this.w == tl0Var.w && this.x == tl0Var.x && this.y == tl0Var.y && this.z == tl0Var.z) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long G0 = G0();
        return (int) (G0 ^ (G0 >>> 32));
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        return ve1Var instanceof vh ? ve1Var == vh.NANO_OF_DAY ? G0() : ve1Var == vh.MICRO_OF_DAY ? G0() / 1000 : x0(ve1Var) : ve1Var.h(this);
    }

    @Override // defpackage.se1
    public final long j(se1 se1Var, xe1 xe1Var) {
        tl0 w0 = w0(se1Var);
        if (!(xe1Var instanceof yh)) {
            return xe1Var.e(this, w0);
        }
        long G0 = w0.G0() - G0();
        switch ((yh) xe1Var) {
            case NANOS:
                return G0;
            case MICROS:
                return G0 / 1000;
            case MINUTES:
                return G0 / 1000000;
            case SECONDS:
                return G0 / 1000000000;
            case MINUTES:
                return G0 / 60000000000L;
            case HOURS:
                return G0 / 3600000000000L;
            case HALF_DAYS:
                return G0 / 43200000000000L;
            default:
                b20.d(xe1Var);
                return 0L;
        }
    }

    @Override // defpackage.vs, defpackage.te1
    public final int l(ve1 ve1Var) {
        return ve1Var instanceof vh ? x0(ve1Var) : super.l(ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return ve1Var instanceof vh ? ((vh) ve1Var).k() : ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.se1
    public final se1 t(rl0 rl0Var) {
        return (tl0) rl0Var.e(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.w;
        sb.append(b < 10 ? "0" : "");
        sb.append((int) b);
        byte b2 = this.x;
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        byte b3 = this.y;
        int i = this.z;
        if (b3 > 0 || i > 0) {
            sb.append(b3 < 10 ? ":0" : ":");
            sb.append((int) b3);
            if (i > 0) {
                sb.append('.');
                if (i % 1000000 == 0) {
                    sb.append(Integer.toString((i / 1000000) + 1000).substring(1));
                } else if (i % 1000 == 0) {
                    sb.append(Integer.toString((i / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    @Override // defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.f) {
            return yh.NANOS;
        }
        if (we1Var == fu1.j) {
            return this;
        }
        if (we1Var == fu1.e || we1Var == fu1.d || we1Var == fu1.g || we1Var == fu1.h || we1Var == fu1.i) {
            return null;
        }
        return we1Var.e(this);
    }

    @Override // java.lang.Comparable
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(tl0 tl0Var) {
        byte b = tl0Var.w;
        byte b2 = this.w;
        int i = b2 < b ? -1 : b2 > b ? 1 : 0;
        if (i == 0) {
            byte b3 = tl0Var.x;
            byte b4 = this.x;
            i = b4 < b3 ? -1 : b4 > b3 ? 1 : 0;
            if (i == 0) {
                byte b5 = tl0Var.y;
                byte b6 = this.y;
                i = b6 < b5 ? -1 : b6 > b5 ? 1 : 0;
                if (i == 0) {
                    int i2 = tl0Var.z;
                    int i3 = this.z;
                    if (i3 < i2) {
                        return -1;
                    }
                    return i3 > i2 ? 1 : 0;
                }
            }
        }
        return i;
    }

    public final int x0(ve1 ve1Var) {
        int ordinal = ((vh) ve1Var).ordinal();
        byte b = this.x;
        int i = this.z;
        byte b2 = this.w;
        switch (ordinal) {
            case 0:
                return i;
            case 1:
                throw new wr(fo.k("Field too large for an int: ", ve1Var));
            case 2:
                return i / 1000;
            case 3:
                throw new wr(fo.k("Field too large for an int: ", ve1Var));
            case 4:
                return i / 1000000;
            case 5:
                return (int) (G0() / 1000000);
            case 6:
                return this.y;
            case 7:
                return H0();
            case 8:
                return b;
            case 9:
                return (b2 * 60) + b;
            case 10:
                return b2 % 12;
            case 11:
                int i2 = b2 % 12;
                if (i2 % 12 == 0) {
                    return 12;
                }
                return i2;
            case 13:
                if (b2 == 0) {
                    return 24;
                }
            case 12:
                return b2;
            case 14:
                return b2 / 12;
            default:
                throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
    }
}
