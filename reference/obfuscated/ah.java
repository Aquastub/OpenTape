package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ah extends g61 {
    public final jd t;
    public final /* synthetic */ AtomicReferenceArray u;

    public ah(long j, ah ahVar, jd jdVar, int i) {
        super(j, ahVar, i);
        this.t = jdVar;
        this.u = new AtomicReferenceArray(ld.b * 2);
    }

    @Override // defpackage.g61
    public final int g() {
        return ld.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0047, code lost:
    
        n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004c, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // defpackage.g61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r5, defpackage.jo r6) {
        /*
            r4 = this;
            int r6 = defpackage.ld.b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.u
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.l(r5)
            boolean r1 = r6 instanceof defpackage.do1
            jd r2 = r4.t
            r3 = 0
            if (r1 != 0) goto L50
            boolean r1 = r6 instanceof defpackage.eo1
            if (r1 == 0) goto L21
            goto L50
        L21:
            my r1 = defpackage.ld.j
            if (r6 == r1) goto L47
            my r1 = defpackage.ld.k
            if (r6 != r1) goto L2a
            goto L47
        L2a:
            my r1 = defpackage.ld.g
            if (r6 == r1) goto L11
            my r1 = defpackage.ld.f
            if (r6 != r1) goto L33
            goto L11
        L33:
            my r4 = defpackage.ld.i
            if (r6 == r4) goto L6a
            my r4 = defpackage.ld.d
            if (r6 != r4) goto L3c
            goto L6a
        L3c:
            my r4 = defpackage.ld.l
            if (r6 != r4) goto L41
            goto L6a
        L41:
            java.lang.String r4 = "unexpected state: "
            defpackage.te0.j(r6, r4)
            return
        L47:
            r4.n(r5, r3)
            if (r0 == 0) goto L6a
            r2.getClass()
            return
        L50:
            if (r0 == 0) goto L55
            my r1 = defpackage.ld.j
            goto L57
        L55:
            my r1 = defpackage.ld.k
        L57:
            boolean r6 = r4.k(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.n(r5, r3)
            r6 = r0 ^ 1
            r4.m(r5, r6)
            if (r0 == 0) goto L6a
            r2.getClass()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah.h(int, jo):void");
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.u;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.u.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            jd jdVar = this.t;
            jdVar.getClass();
            jdVar.J((this.r * ld.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.u.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.u.set((i * 2) + 1, obj);
    }
}
