package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class j21 extends hd1 implements s80 {
    public Mutex p;
    public Object q;
    public int r;
    public final /* synthetic */ xr0 s;
    public final /* synthetic */ s80 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j21(xr0 xr0Var, s80 s80Var, rn rnVar) {
        super(2, rnVar);
        this.s = xr0Var;
        this.t = s80Var;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        return new j21(this.s, this.t, rnVar);
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((j21) create((uo) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0037, code lost:
    
        if (r7.d(r6) == r4) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.r
            r1 = 2
            r2 = 1
            r3 = 0
            vo r4 = defpackage.vo.p
            if (r0 == 0) goto L26
            if (r0 == r2) goto L1b
            if (r0 != r1) goto L15
            kotlinx.coroutines.sync.Mutex r6 = r6.p
            defpackage.kr1.K(r7)     // Catch: java.lang.Throwable -> L13
            goto L4d
        L13:
            r7 = move-exception
            goto L59
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r3
        L1b:
            java.lang.Object r0 = r6.q
            s80 r0 = (defpackage.s80) r0
            kotlinx.coroutines.sync.Mutex r2 = r6.p
            defpackage.kr1.K(r7)
            r7 = r2
            goto L3a
        L26:
            defpackage.kr1.K(r7)
            xr0 r7 = r6.s
            r6.p = r7
            s80 r0 = r6.t
            r6.q = r0
            r6.r = r2
            java.lang.Object r2 = r7.d(r6)
            if (r2 != r4) goto L3a
            goto L4b
        L3a:
            cx0 r2 = new cx0     // Catch: java.lang.Throwable -> L55
            r2.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L55
            r6.p = r7     // Catch: java.lang.Throwable -> L55
            r6.q = r3     // Catch: java.lang.Throwable -> L55
            r6.r = r1     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = defpackage.ef0.Z(r2, r6)     // Catch: java.lang.Throwable -> L55
            if (r6 != r4) goto L4c
        L4b:
            return r4
        L4c:
            r6 = r7
        L4d:
            xr0 r6 = (defpackage.xr0) r6
            r6.f(r3)
            ak1 r6 = defpackage.ak1.a
            return r6
        L55:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L59:
            xr0 r6 = (defpackage.xr0) r6
            r6.f(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j21.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
