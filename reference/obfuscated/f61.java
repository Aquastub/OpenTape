package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class f61 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public f61 f;
    public f61 g;

    public f61(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }

    public final f61 a() {
        f61 f61Var = this.f;
        if (f61Var == this) {
            f61Var = null;
        }
        f61 f61Var2 = this.g;
        f61Var2.getClass();
        f61Var2.f = this.f;
        f61 f61Var3 = this.f;
        f61Var3.getClass();
        f61Var3.g = this.g;
        this.f = null;
        this.g = null;
        return f61Var;
    }

    public final void b(f61 f61Var) {
        f61Var.getClass();
        f61Var.g = this;
        f61Var.f = this.f;
        f61 f61Var2 = this.f;
        f61Var2.getClass();
        f61Var2.g = f61Var;
        this.f = f61Var;
    }

    public final f61 c() {
        this.d = true;
        return new f61(this.a, this.b, this.c, true);
    }

    public final void d(f61 f61Var, int i) {
        f61Var.getClass();
        byte[] bArr = f61Var.a;
        if (!f61Var.e) {
            t0.o("only owner can write");
            return;
        }
        int i2 = f61Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (f61Var.d) {
                w31.o();
                return;
            }
            int i4 = f61Var.b;
            if (i3 - i4 > 8192) {
                w31.o();
                return;
            } else {
                na.d0(bArr, 0, bArr, i4, i2);
                f61Var.c -= f61Var.b;
                f61Var.b = 0;
            }
        }
        int i5 = f61Var.c;
        int i6 = this.b;
        na.d0(this.a, i5, bArr, i6, i6 + i);
        f61Var.c += i;
        this.b += i;
    }

    public f61() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
