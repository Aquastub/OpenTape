package defpackage;

import java.security.MessageDigest;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class i61 extends xd {
    public final transient byte[][] t;
    public final transient int[] u;

    public i61(byte[][] bArr, int[] iArr) {
        super(xd.s.p);
        this.t = bArr;
        this.u = iArr;
    }

    @Override // defpackage.xd
    public final xd d(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.t;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.u;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = messageDigest.digest();
        digest.getClass();
        return new xd(digest);
    }

    @Override // defpackage.xd
    public final int e() {
        return this.u[this.t.length - 1];
    }

    @Override // defpackage.xd
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xd)) {
            return false;
        }
        xd xdVar = (xd) obj;
        return xdVar.e() == e() && k(xdVar, e());
    }

    @Override // defpackage.xd
    public final String g() {
        return new xd(o()).g();
    }

    @Override // defpackage.xd
    public final byte[] h() {
        return o();
    }

    @Override // defpackage.xd
    public final int hashCode() {
        int i = this.q;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.t;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.u;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.q = i3;
        return i3;
    }

    @Override // defpackage.xd
    public final byte i(int i) {
        byte[][] bArr = this.t;
        int length = bArr.length - 1;
        int[] iArr = this.u;
        vs.C(iArr[length], i, 1L);
        int z = qd.z(this, i);
        return bArr[z][(i - (z == 0 ? 0 : iArr[z - 1])) + iArr[bArr.length + z]];
    }

    @Override // defpackage.xd
    public final boolean j(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i >= 0 && i <= e() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int z = qd.z(this, i);
            while (i < i4) {
                int[] iArr = this.u;
                int i5 = z == 0 ? 0 : iArr[z - 1];
                int i6 = iArr[z] - i5;
                byte[][] bArr2 = this.t;
                int i7 = iArr[bArr2.length + z];
                int min = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr3 = bArr2[z];
                bArr3.getClass();
                for (int i9 = 0; i9 < min; i9++) {
                    if (bArr3[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += min;
                i += min;
                z++;
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.xd
    public final boolean k(xd xdVar, int i) {
        xdVar.getClass();
        if (e() - i >= 0) {
            int z = qd.z(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.u;
                int i4 = z == 0 ? 0 : iArr[z - 1];
                int i5 = iArr[z] - i4;
                byte[][] bArr = this.t;
                int i6 = iArr[bArr.length + z];
                int min = Math.min(i, i5 + i4) - i2;
                if (xdVar.j(i3, bArr[z], (i2 - i4) + i6, min)) {
                    i3 += min;
                    i2 += min;
                    z++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.xd
    public final xd l() {
        return new xd(o()).l();
    }

    @Override // defpackage.xd
    public final void n(bd bdVar, int i) {
        int z = qd.z(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.u;
            int i3 = z == 0 ? 0 : iArr[z - 1];
            int i4 = iArr[z] - i3;
            byte[][] bArr = this.t;
            int i5 = iArr[bArr.length + z];
            int min = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            f61 f61Var = new f61(bArr[z], i6, i6 + min, true);
            f61 f61Var2 = bdVar.p;
            if (f61Var2 == null) {
                f61Var.g = f61Var;
                f61Var.f = f61Var;
                bdVar.p = f61Var;
            } else {
                f61 f61Var3 = f61Var2.g;
                f61Var3.getClass();
                f61Var3.b(f61Var);
            }
            i2 += min;
            z++;
        }
        bdVar.q += i;
    }

    public final byte[] o() {
        byte[] bArr = new byte[e()];
        byte[][] bArr2 = this.t;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.u;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            na.d0(bArr2[i], i3, bArr, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.xd
    public final String toString() {
        return new xd(o()).toString();
    }
}
