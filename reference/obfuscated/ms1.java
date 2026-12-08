package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.DataInputStream;
import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ms1 implements Serializable {
    public final yq0 p;
    public final byte q;
    public final ss r;
    public final tl0 s;
    public final int t;
    public final int u;
    public final ks1 v;
    public final ks1 w;
    public final ks1 x;

    public ms1(yq0 yq0Var, int i, ss ssVar, tl0 tl0Var, int i2, int i3, ks1 ks1Var, ks1 ks1Var2, ks1 ks1Var3) {
        this.p = yq0Var;
        this.q = (byte) i;
        this.r = ssVar;
        this.s = tl0Var;
        this.t = i2;
        this.u = i3;
        this.v = ks1Var;
        this.w = ks1Var2;
        this.x = ks1Var3;
    }

    public static ms1 a(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        yq0 k = yq0.k(readInt >>> 28);
        int i = ((264241152 & readInt) >>> 22) - 32;
        int i2 = (3670016 & readInt) >>> 19;
        ss h = i2 == 0 ? null : ss.h(i2);
        int i3 = (507904 & readInt) >>> 14;
        int i4 = fo.B(3)[(readInt & 12288) >>> 12];
        int i5 = (readInt & 4080) >>> 4;
        int i6 = (readInt & 12) >>> 2;
        int i7 = readInt & 3;
        int readInt2 = i3 == 31 ? dataInputStream.readInt() : i3 * 3600;
        ks1 w = ks1.w(i5 == 255 ? dataInputStream.readInt() : (i5 - 128) * DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
        int i8 = w.q;
        ks1 w2 = ks1.w(i6 == 3 ? dataInputStream.readInt() : (i6 * 1800) + i8);
        ks1 w3 = i7 == 3 ? ks1.w(dataInputStream.readInt()) : ks1.w((i7 * 1800) + i8);
        if (i >= -28 && i <= 31 && i != 0) {
            return new ms1(k, i, h, tl0.A0(((readInt2 % 86400) + 86400) % 86400), readInt2 >= 0 ? readInt2 / 86400 : ((readInt2 + 1) / 86400) - 1, i4, w, w2, w3);
        }
        t0.k("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ms1)) {
            return false;
        }
        ms1 ms1Var = (ms1) obj;
        return this.p == ms1Var.p && this.q == ms1Var.q && this.r == ms1Var.r && this.u == ms1Var.u && this.t == ms1Var.t && this.s.equals(ms1Var.s) && this.v.equals(ms1Var.v) && this.w.equals(ms1Var.w) && this.x.equals(ms1Var.x);
    }

    public final int hashCode() {
        int H0 = ((this.s.H0() + this.t) << 15) + (this.p.ordinal() << 11) + ((this.q + 32) << 5);
        ss ssVar = this.r;
        return this.x.q ^ ((this.v.q ^ (fo.A(this.u) + (H0 + ((ssVar == null ? 7 : ssVar.ordinal()) << 2)))) ^ this.w.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        ks1 ks1Var = this.x;
        int i = ks1Var.q;
        ks1 ks1Var2 = this.w;
        sb.append(i - ks1Var2.q > 0 ? "Gap " : "Overlap ");
        sb.append(ks1Var2);
        sb.append(" to ");
        sb.append(ks1Var);
        sb.append(", ");
        yq0 yq0Var = this.p;
        byte b = this.q;
        ss ssVar = this.r;
        if (ssVar == null) {
            sb.append(yq0Var.name());
            sb.append(' ');
            sb.append((int) b);
        } else if (b == -1) {
            sb.append(ssVar.name());
            sb.append(" on or before last day of ");
            sb.append(yq0Var.name());
        } else if (b < 0) {
            sb.append(ssVar.name());
            sb.append(" on or before last day minus ");
            sb.append((-b) - 1);
            sb.append(" of ");
            sb.append(yq0Var.name());
        } else {
            sb.append(ssVar.name());
            sb.append(" on or after ");
            sb.append(yq0Var.name());
            sb.append(' ');
            sb.append((int) b);
        }
        sb.append(" at ");
        int i2 = this.t;
        tl0 tl0Var = this.s;
        if (i2 == 0) {
            sb.append(tl0Var);
        } else {
            long H0 = (i2 * 1440) + (tl0Var.H0() / 60);
            long w = us1.w(H0, 60L);
            if (w < 10) {
                sb.append(0);
            }
            sb.append(w);
            sb.append(':');
            long x = us1.x(60, H0);
            if (x < 10) {
                sb.append(0);
            }
            sb.append(x);
        }
        sb.append(" ");
        int i3 = this.u;
        sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? "null" : "STANDARD" : "WALL" : "UTC");
        sb.append(", standard offset ");
        sb.append(this.v);
        sb.append(']');
        return sb.toString();
    }
}
