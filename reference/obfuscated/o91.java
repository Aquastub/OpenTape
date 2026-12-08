package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class o91 implements af0 {
    public final xr0 a = new xr0();
    public final io1 b = new io1(11);
    public final er c = new er(new n91(2, null), 2);

    public o91(String str) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r8 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [o91] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [xr0] */
    @Override // defpackage.af0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.o80 r7, defpackage.sn r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.l91
            if (r0 == 0) goto L13
            r0 = r8
            l91 r0 = (defpackage.l91) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            l91 r0 = new l91
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.r
            int r1 = r0.t
            r2 = 2
            r3 = 1
            r4 = 0
            vo r5 = defpackage.vo.p
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.p
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            defpackage.kr1.K(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L66
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r6)
            return r4
        L37:
            xr0 r6 = r0.q
            java.lang.Object r7 = r0.p
            o80 r7 = (defpackage.o80) r7
            defpackage.kr1.K(r8)
            goto L53
        L41:
            defpackage.kr1.K(r8)
            r0.p = r7
            xr0 r6 = r6.a
            r0.q = r6
            r0.t = r3
            java.lang.Object r8 = r6.d(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.p = r6     // Catch: java.lang.Throwable -> L2f
            r0.q = r4     // Catch: java.lang.Throwable -> L2f
            r0.t = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            xr0 r6 = (defpackage.xr0) r6
            r6.f(r4)
            return r8
        L66:
            xr0 r6 = (defpackage.xr0) r6
            r6.f(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o91.a(o80, sn):java.lang.Object");
    }

    @Override // defpackage.af0
    public final Object b(qr qrVar) {
        return new Integer(((AtomicInteger) this.b.q).incrementAndGet());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // defpackage.af0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.s80 r6, defpackage.sn r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.m91
            if (r0 == 0) goto L13
            r0 = r7
            m91 r0 = (defpackage.m91) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            m91 r0 = new m91
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            boolean r5 = r0.q
            xr0 r6 = r0.p
            defpackage.kr1.K(r7)     // Catch: java.lang.Throwable -> L2a
            goto L52
        L2a:
            r7 = move-exception
            goto L5d
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r5)
            return r3
        L32:
            defpackage.kr1.K(r7)
            xr0 r5 = r5.a
            boolean r7 = r5.e()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Throwable -> L58
            r0.p = r5     // Catch: java.lang.Throwable -> L58
            r0.q = r7     // Catch: java.lang.Throwable -> L58
            r0.t = r2     // Catch: java.lang.Throwable -> L58
            java.lang.Object r6 = r6.invoke(r1, r0)     // Catch: java.lang.Throwable -> L58
            vo r0 = defpackage.vo.p
            if (r6 != r0) goto L4e
            return r0
        L4e:
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L52:
            if (r5 == 0) goto L57
            r6.f(r3)
        L57:
            return r7
        L58:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L5d:
            if (r5 == 0) goto L62
            r6.f(r3)
        L62:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o91.c(s80, sn):java.lang.Object");
    }

    @Override // defpackage.af0
    public final t30 d() {
        return this.c;
    }

    @Override // defpackage.af0
    public final Object e(sn snVar) {
        return new Integer(((AtomicInteger) this.b.q).get());
    }
}
