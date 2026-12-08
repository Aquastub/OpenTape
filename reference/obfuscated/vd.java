package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vd extends wd {
    public final int t;
    public final int u;

    public vd(byte[] bArr, int i, int i2) {
        super(bArr);
        wd.d(i, i + i2, bArr.length);
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.wd
    public final byte b(int i) {
        int i2 = this.u;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.q[this.t + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ev.m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(fo.j("Index > length: ", i, i2, ", "));
    }

    @Override // defpackage.wd
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.q, this.t, bArr, 0, i);
    }

    @Override // defpackage.wd
    public final int g() {
        return this.t;
    }

    @Override // defpackage.wd
    public final byte h(int i) {
        return this.q[this.t + i];
    }

    @Override // defpackage.wd
    public final int size() {
        return this.u;
    }
}
