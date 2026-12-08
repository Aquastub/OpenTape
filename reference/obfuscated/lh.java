package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lh {
    public final /* synthetic */ int a;
    public long b;
    public Object c;

    public lh(nd ndVar) {
        this.a = 1;
        ndVar.getClass();
        this.c = ndVar;
        this.b = 262144L;
    }

    public void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        lh lhVar = (lh) this.c;
        if (lhVar != null) {
            lhVar.a(i - 64);
        }
    }

    public int b(int i) {
        lh lhVar = (lh) this.c;
        if (lhVar == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + lhVar.b(i - 64);
    }

    public void c() {
        if (((lh) this.c) == null) {
            this.c = new lh();
        }
    }

    public boolean d(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        c();
        return ((lh) this.c).d(i - 64);
    }

    public void e(int i, boolean z) {
        if (i >= 64) {
            c();
            ((lh) this.c).e(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            i(i);
        } else {
            a(i);
        }
        if (z2 || ((lh) this.c) != null) {
            c();
            ((lh) this.c).e(0, z2);
        }
    }

    public hb0 f() {
        u70 u70Var = new u70(1);
        while (true) {
            String C = ((nd) this.c).C(this.b);
            this.b -= C.length();
            if (C.length() == 0) {
                return u70Var.i();
            }
            int x0 = nb1.x0(C, ':', 1, 4);
            if (x0 != -1) {
                u70Var.h(C.substring(0, x0), C.substring(x0 + 1));
            } else if (C.charAt(0) == ':') {
                u70Var.h("", C.substring(1));
            } else {
                u70Var.h("", C);
            }
        }
    }

    public boolean g(int i) {
        if (i >= 64) {
            c();
            return ((lh) this.c).g(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        lh lhVar = (lh) this.c;
        if (lhVar != null) {
            if (lhVar.d(0)) {
                i(63);
            }
            ((lh) this.c).g(0);
        }
        return z;
    }

    public void h() {
        this.b = 0L;
        lh lhVar = (lh) this.c;
        if (lhVar != null) {
            lhVar.h();
        }
    }

    public void i(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            c();
            ((lh) this.c).i(i - 64);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((lh) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((lh) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public lh() {
        this.a = 0;
        this.b = 0L;
    }
}
