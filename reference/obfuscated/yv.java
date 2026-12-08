package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class yv extends ge1 {
    public int r;

    public yv(int i) {
        super(0L, false);
        this.r = i;
    }

    public abstract rn e();

    public Throwable g(Object obj) {
        bk bkVar = obj instanceof bk ? (bk) obj : null;
        if (bkVar != null) {
            return bkVar.a;
        }
        return null;
    }

    public final void i(Throwable th) {
        vs.P(e().getContext(), new zo("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        r4 = (defpackage.dg0) r5.get(defpackage.wa.v);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            rn r0 = r11.e()     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            r0.getClass()     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            wv r0 = (defpackage.wv) r0     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            sn r1 = r0.t     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            java.lang.Object r0 = r0.v     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            jo r2 = r1.getContext()     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            java.lang.Object r0 = defpackage.sc.a0(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            my r3 = defpackage.sc.k     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            r4 = 0
            if (r0 == r3) goto L25
            xj1 r3 = defpackage.xc.k0(r1, r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            goto L26
        L1f:
            r0 = move-exception
            goto L8c
        L22:
            r0 = move-exception
            goto L90
        L25:
            r3 = r4
        L26:
            jo r5 = r1.getContext()     // Catch: java.lang.Throwable -> L49
            java.lang.Object r6 = r11.j()     // Catch: java.lang.Throwable -> L49
            java.lang.Throwable r7 = r11.g(r6)     // Catch: java.lang.Throwable -> L49
            if (r7 != 0) goto L4b
            int r8 = r11.r     // Catch: java.lang.Throwable -> L49
            r9 = 1
            if (r8 == r9) goto L3e
            r10 = 2
            if (r8 != r10) goto L3d
            goto L3e
        L3d:
            r9 = 0
        L3e:
            if (r9 == 0) goto L4b
            wa r4 = defpackage.wa.v     // Catch: java.lang.Throwable -> L49
            ho r4 = r5.get(r4)     // Catch: java.lang.Throwable -> L49
            dg0 r4 = (defpackage.dg0) r4     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            r1 = move-exception
            goto L80
        L4b:
            if (r4 == 0) goto L62
            boolean r5 = r4.isActive()     // Catch: java.lang.Throwable -> L49
            if (r5 != 0) goto L62
            java.util.concurrent.CancellationException r4 = r4.k()     // Catch: java.lang.Throwable -> L49
            r11.d(r4)     // Catch: java.lang.Throwable -> L49
            l31 r4 = defpackage.kr1.n(r4)     // Catch: java.lang.Throwable -> L49
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L49
            goto L74
        L62:
            if (r7 == 0) goto L6d
            l31 r4 = new l31     // Catch: java.lang.Throwable -> L49
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L49
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L49
            goto L74
        L6d:
            java.lang.Object r4 = r11.h(r6)     // Catch: java.lang.Throwable -> L49
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L49
        L74:
            if (r3 == 0) goto L7c
            boolean r1 = r3.f0()     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            if (r1 == 0) goto L9d
        L7c:
            defpackage.sc.V(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            return
        L80:
            if (r3 == 0) goto L88
            boolean r3 = r3.f0()     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
            if (r3 == 0) goto L8b
        L88:
            defpackage.sc.V(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
        L8b:
            throw r1     // Catch: java.lang.Throwable -> L1f defpackage.vv -> L22
        L8c:
            r11.i(r0)
            goto L9d
        L90:
            rn r11 = r11.e()
            jo r11 = r11.getContext()
            java.lang.Throwable r0 = r0.p
            defpackage.vs.P(r11, r0)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv.run():void");
    }

    public void d(CancellationException cancellationException) {
    }

    public Object h(Object obj) {
        return obj;
    }
}
