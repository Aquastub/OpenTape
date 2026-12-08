package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xj1 extends t51 {
    public final ThreadLocal t;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public xj1(defpackage.rn r3, defpackage.jo r4) {
        /*
            r2 = this;
            yj1 r0 = defpackage.yj1.p
            ho r1 = r4.get(r0)
            if (r1 != 0) goto Ld
            jo r0 = r4.plus(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.t = r0
            jo r3 = r3.getContext()
            wa r0 = defpackage.wa.r
            ho r3 = r3.get(r0)
            boolean r3 = r3 instanceof defpackage.lo
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = defpackage.sc.a0(r4, r3)
            defpackage.sc.V(r4, r3)
            r2.h0(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj1.<init>(rn, jo):void");
    }

    @Override // defpackage.t51
    public final void e0() {
        g0();
    }

    public final boolean f0() {
        boolean z = this.threadLocalIsSet && this.t.get() == null;
        this.t.remove();
        return !z;
    }

    public final void g0() {
        if (this.threadLocalIsSet) {
            xv0 xv0Var = (xv0) this.t.get();
            if (xv0Var != null) {
                sc.V((jo) xv0Var.p, xv0Var.q);
            }
            this.t.remove();
        }
    }

    public final void h0(jo joVar, Object obj) {
        this.threadLocalIsSet = true;
        this.t.set(new xv0(joVar, obj));
    }

    @Override // defpackage.t51, defpackage.pg0
    public final void o(Object obj) {
        g0();
        Object w0 = ef0.w0(obj);
        rn rnVar = this.s;
        jo context = rnVar.getContext();
        Object a0 = sc.a0(context, null);
        xj1 k0 = a0 != sc.k ? xc.k0(rnVar, context, a0) : null;
        try {
            rnVar.resumeWith(w0);
            if (k0 == null || k0.f0()) {
                sc.V(context, a0);
            }
        } catch (Throwable th) {
            if (k0 == null || k0.f0()) {
                sc.V(context, a0);
            }
            throw th;
        }
    }
}
