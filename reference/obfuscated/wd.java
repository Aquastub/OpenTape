package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class wd implements Iterable, Serializable {
    public static final wd r = new wd(df0.b);
    public static final wa s;
    public int p = 0;
    public final byte[] q;

    static {
        s = t5.a() ? new wa(25) : new wa(23);
    }

    public wd(byte[] bArr) {
        bArr.getClass();
        this.q = bArr;
    }

    public static int d(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            t0.s(fo.i(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            t0.s(fo.j("Beginning index larger than ending index: ", i, i2, ", "));
            return 0;
        }
        t0.s(fo.j("End index: ", i2, i3, " >= "));
        return 0;
    }

    public static wd e(byte[] bArr, int i, int i2) {
        byte[] copyOfRange;
        d(i, i + i2, bArr.length);
        switch (s.p) {
            case 23:
                copyOfRange = Arrays.copyOfRange(bArr, i, i2 + i);
                break;
            default:
                copyOfRange = new byte[i2];
                System.arraycopy(bArr, i, copyOfRange, 0, i2);
                break;
        }
        return new wd(copyOfRange);
    }

    public byte b(int i) {
        return this.q[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wd) && size() == ((wd) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof wd)) {
                return obj.equals(this);
            }
            wd wdVar = (wd) obj;
            int i = this.p;
            int i2 = wdVar.p;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > wdVar.size()) {
                    al1.b(size, size());
                    return false;
                }
                if (size > wdVar.size()) {
                    StringBuilder t = fo.t(size, "Ran off end of other: 0, ", ", ");
                    t.append(wdVar.size());
                    throw new IllegalArgumentException(t.toString());
                }
                byte[] bArr = wdVar.q;
                int g = g() + size;
                int g2 = g();
                int g3 = wdVar.g();
                while (g2 < g) {
                    if (this.q[g2] == bArr[g3]) {
                        g2++;
                        g3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void f(int i, byte[] bArr) {
        System.arraycopy(this.q, 0, bArr, 0, i);
    }

    public int g() {
        return 0;
    }

    public byte h(int i) {
        return this.q[i];
    }

    public final int hashCode() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int size = size();
        int g = g();
        int i2 = size;
        for (int i3 = g; i3 < g + size; i3++) {
            i2 = (i2 * 31) + this.q[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.p = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ud(this);
    }

    public int size() {
        return this.q.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = sc.w(this);
        } else {
            int d = d(0, 47, size());
            concat = sc.w(d == 0 ? r : new vd(this.q, g(), d)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return fo.s(sb, concat, "\">");
    }
}
