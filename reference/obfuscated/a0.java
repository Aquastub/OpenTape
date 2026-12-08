package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class a0 extends zu0 {
    public final /* synthetic */ int s = 1;
    public final /* synthetic */ zh0 t;
    public final /* synthetic */ String u;
    public final Object v;

    public a0(zh0 zh0Var, String str) {
        super(5);
        this.t = zh0Var;
        this.u = str;
        this.v = zh0Var.b.b;
    }

    @Override // defpackage.zu0, defpackage.bz
    public void C(int i) {
        switch (this.s) {
            case 1:
                n0(Long.toString(i & 4294967295L, 10));
                break;
            default:
                super.C(i);
                break;
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public void D(String str) {
        switch (this.s) {
            case 0:
                str.getClass();
                this.t.M(this.u, new oh0(str, false, (a71) this.v));
                break;
            default:
                super.D(str);
                break;
        }
    }

    @Override // defpackage.bz
    public final p21 c() {
        switch (this.s) {
            case 0:
                return this.t.b.b;
            default:
                return (p21) this.v;
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public void h(byte b) {
        switch (this.s) {
            case 1:
                n0(String.valueOf(b & 255));
                break;
            default:
                super.h(b);
                break;
        }
    }

    public void n0(String str) {
        str.getClass();
        this.t.M(this.u, new oh0(str, false, null));
    }

    @Override // defpackage.zu0, defpackage.bz
    public void r(long j) {
        String str;
        switch (this.s) {
            case 1:
                if (j == 0) {
                    str = "0";
                } else if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    int i = 63;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i--;
                        cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i, 64 - i);
                }
                n0(str);
                break;
            default:
                super.r(j);
                break;
        }
    }

    @Override // defpackage.zu0, defpackage.bz
    public void v(short s) {
        switch (this.s) {
            case 1:
                n0(String.valueOf(s & 65535));
                break;
            default:
                super.v(s);
                break;
        }
    }

    public a0(zh0 zh0Var, String str, a71 a71Var) {
        super(5);
        this.t = zh0Var;
        this.u = str;
        this.v = a71Var;
    }
}
