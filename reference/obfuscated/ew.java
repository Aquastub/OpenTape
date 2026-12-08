package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ew {
    public final dw a;

    static {
        new ew("", 0, 0);
    }

    public ew(String str, int i, int i2) {
        this.a = new dw(str, i, i2);
    }

    public static ew a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        String sb;
        if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            StringBuilder v = ev.v("M0,", i8, " A", i7, ",");
            v.append(i8);
            v.append(" 0 1,1 ");
            v.append(i);
            v.append(",");
            v.append(i8);
            v.append(" A");
            v.append(i7);
            v.append(",");
            v.append(i8);
            v.append(" 0 1,1 0,");
            v.append(i8);
            v.append(" Z");
            sb = v.toString();
        } else {
            StringBuilder sb2 = new StringBuilder("M ");
            int min = Math.min(i / 2, i2 / 2);
            int min2 = Math.min(min, i3);
            int min3 = Math.min(min, i4);
            int min4 = Math.min(min, i5);
            int min5 = Math.min(min, i6);
            sb2.append(min2);
            sb2.append(",0 L ");
            sb2.append(i - min3);
            sb2.append(",0");
            if (min3 > 0) {
                ev.A(sb2, " A ", min3, ",", min3);
                ev.A(sb2, " 0 0,1 ", i, ",", min3);
            }
            sb2.append(" L ");
            sb2.append(i);
            sb2.append(",");
            sb2.append(i2 - min4);
            if (min4 > 0) {
                ev.A(sb2, " A ", min4, ",", min4);
                sb2.append(" 0 0,1 ");
                sb2.append(i - min4);
                sb2.append(",");
                sb2.append(i2);
            }
            ev.A(sb2, " L ", min5, ",", i2);
            if (min5 > 0) {
                ev.A(sb2, " A ", min5, ",", min5);
                sb2.append(" 0 0,1 0,");
                sb2.append(i2 - min5);
            }
            if (min2 > 0) {
                ev.A(sb2, " L 0,", min2, " A ", min2);
                ev.A(sb2, ",", min2, " 0 0,1 ", min2);
                sb2.append(",0");
            }
            sb2.append(" Z");
            sb = sb2.toString();
        }
        return new ew(sb, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ew) {
            return this.a.equals(((ew) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
