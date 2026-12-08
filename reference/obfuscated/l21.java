package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class l21 extends hd1 implements s80 {
    public w11 p;
    public w11 q;
    public uo r;
    public Object s;
    public int t;
    public final /* synthetic */ nj0 u;
    public final /* synthetic */ uo v;
    public final /* synthetic */ s80 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l21(nj0 nj0Var, uo uoVar, s80 s80Var, rn rnVar) {
        super(2, rnVar);
        this.u = nj0Var;
        this.v = uoVar;
        this.w = s80Var;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        return new l21(this.u, this.v, this.w, rnVar);
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((l21) create((uo) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[SYNTHETIC] */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            int r0 = r13.t
            r1 = 0
            ak1 r2 = defpackage.ak1.a
            nj0 r3 = r13.u
            r4 = 1
            if (r0 == 0) goto L1e
            if (r0 != r4) goto L18
            w11 r4 = r13.q
            w11 r13 = r13.p
            defpackage.kr1.K(r14)     // Catch: java.lang.Throwable -> L14
            goto L76
        L14:
            r0 = move-exception
            r14 = r0
            goto L8e
        L18:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r13)
            return r1
        L1e:
            defpackage.kr1.K(r14)
            r14 = r3
            xj0 r14 = (defpackage.xj0) r14
            mj0 r14 = r14.i
            mj0 r0 = defpackage.mj0.p
            if (r14 != r0) goto L2b
            goto L88
        L2b:
            w11 r7 = new w11
            r7.<init>()
            w11 r14 = new w11
            r14.<init>()
            mj0 r0 = defpackage.mj0.s     // Catch: java.lang.Throwable -> L89
            uo r8 = r13.v     // Catch: java.lang.Throwable -> L89
            s80 r12 = r13.w     // Catch: java.lang.Throwable -> L89
            r13.p = r7     // Catch: java.lang.Throwable -> L89
            r13.q = r14     // Catch: java.lang.Throwable -> L89
            r13.r = r8     // Catch: java.lang.Throwable -> L89
            r13.s = r12     // Catch: java.lang.Throwable -> L89
            r13.t = r4     // Catch: java.lang.Throwable -> L89
            tf r10 = new tf     // Catch: java.lang.Throwable -> L89
            rn r13 = defpackage.oi1.D(r13)     // Catch: java.lang.Throwable -> L89
            r10.<init>(r4, r13)     // Catch: java.lang.Throwable -> L89
            r10.r()     // Catch: java.lang.Throwable -> L89
            jj0 r13 = defpackage.lj0.Companion     // Catch: java.lang.Throwable -> L89
            r13.getClass()     // Catch: java.lang.Throwable -> L89
            lj0 r6 = defpackage.lj0.ON_START     // Catch: java.lang.Throwable -> L89
            lj0 r9 = defpackage.jj0.a(r0)     // Catch: java.lang.Throwable -> L89
            xr0 r11 = new xr0     // Catch: java.lang.Throwable -> L89
            r11.<init>()     // Catch: java.lang.Throwable -> L89
            k21 r5 = new k21     // Catch: java.lang.Throwable -> L89
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L89
            r14.p = r5     // Catch: java.lang.Throwable -> L89
            r3.a(r5)     // Catch: java.lang.Throwable -> L89
            java.lang.Object r13 = r10.q()     // Catch: java.lang.Throwable -> L89
            vo r0 = defpackage.vo.p
            if (r13 != r0) goto L74
            return r0
        L74:
            r4 = r14
            r13 = r7
        L76:
            java.lang.Object r13 = r13.p
            dg0 r13 = (defpackage.dg0) r13
            if (r13 == 0) goto L7f
            r13.g(r1)
        L7f:
            java.lang.Object r13 = r4.p
            rj0 r13 = (defpackage.rj0) r13
            if (r13 == 0) goto L88
            r3.b(r13)
        L88:
            return r2
        L89:
            r0 = move-exception
            r13 = r0
            r4 = r14
            r14 = r13
            r13 = r7
        L8e:
            java.lang.Object r13 = r13.p
            dg0 r13 = (defpackage.dg0) r13
            if (r13 == 0) goto L97
            r13.g(r1)
        L97:
            java.lang.Object r13 = r4.p
            rj0 r13 = (defpackage.rj0) r13
            if (r13 == 0) goto La0
            r3.b(r13)
        La0:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l21.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
