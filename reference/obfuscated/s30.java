package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class s30 {
    public int a;
    public wl d;
    public wl e;
    public wl f;
    public wl g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ u30 r;
    public vm b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public s30(u30 u30Var, int i, wl wlVar, wl wlVar2, wl wlVar3, wl wlVar4, int i2) {
        this.r = u30Var;
        this.a = i;
        this.d = wlVar;
        this.e = wlVar2;
        this.f = wlVar3;
        this.g = wlVar4;
        this.h = u30Var.w0;
        this.i = u30Var.s0;
        this.j = u30Var.x0;
        this.k = u30Var.t0;
        this.q = i2;
    }

    public final void a(vm vmVar) {
        int i = this.a;
        int i2 = this.q;
        u30 u30Var = this.r;
        if (i == 0) {
            int U = u30Var.U(vmVar, i2);
            if (vmVar.p0[0] == 3) {
                this.p++;
                U = 0;
            }
            this.l = U + (vmVar.g0 != 8 ? u30Var.P0 : 0) + this.l;
            int T = u30Var.T(vmVar, this.q);
            if (this.b == null || this.c < T) {
                this.b = vmVar;
                this.c = T;
                this.m = T;
            }
        } else {
            int U2 = u30Var.U(vmVar, i2);
            int T2 = u30Var.T(vmVar, this.q);
            if (vmVar.p0[1] == 3) {
                this.p++;
                T2 = 0;
            }
            this.m = T2 + (vmVar.g0 != 8 ? u30Var.Q0 : 0) + this.m;
            if (this.b == null || this.c < U2) {
                this.b = vmVar;
                this.c = U2;
                this.l = U2;
            }
        }
        this.o++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0103, code lost:
    
        if (r24 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0105, code lost:
    
        r9 = 1.0f - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0115, code lost:
    
        if (r24 != false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s30.b(int, boolean, boolean):void");
    }

    public final int c() {
        int i = this.a;
        int i2 = this.m;
        return i == 1 ? i2 - this.r.Q0 : i2;
    }

    public final int d() {
        int i = this.a;
        int i2 = this.l;
        return i == 0 ? i2 - this.r.P0 : i2;
    }

    public final void e(int i) {
        u30 u30Var;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            u30Var = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= u30Var.b1) {
                break;
            }
            vm vmVar = u30Var.a1[i2];
            if (this.a == 0) {
                if (vmVar != null) {
                    int[] iArr = vmVar.p0;
                    if (iArr[0] == 3 && vmVar.r == 0) {
                        u30Var.V(1, i5, iArr[1], vmVar.k(), vmVar);
                    }
                }
            } else if (vmVar != null) {
                int[] iArr2 = vmVar.p0;
                if (iArr2[1] == 3 && vmVar.s == 0) {
                    int i7 = i5;
                    u30Var.V(iArr2[0], vmVar.q(), 1, i7, vmVar);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i8 = this.o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.n + i9;
            if (i10 >= u30Var.b1) {
                return;
            }
            vm vmVar2 = u30Var.a1[i10];
            if (this.a == 0) {
                int q = vmVar2.q();
                int i11 = u30Var.P0;
                if (vmVar2.g0 == 8) {
                    i11 = 0;
                }
                this.l = q + i11 + this.l;
                int T = u30Var.T(vmVar2, this.q);
                if (this.b == null || this.c < T) {
                    this.b = vmVar2;
                    this.c = T;
                    this.m = T;
                }
            } else {
                int U = u30Var.U(vmVar2, this.q);
                int T2 = u30Var.T(vmVar2, this.q);
                int i12 = u30Var.Q0;
                if (vmVar2.g0 == 8) {
                    i12 = 0;
                }
                this.m = T2 + i12 + this.m;
                if (this.b == null || this.c < U) {
                    this.b = vmVar2;
                    this.c = U;
                    this.l = U;
                }
            }
        }
    }

    public final void f(int i, wl wlVar, wl wlVar2, wl wlVar3, wl wlVar4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = wlVar;
        this.e = wlVar2;
        this.f = wlVar3;
        this.g = wlVar4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
