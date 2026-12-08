package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ua0 extends bp1 {
    @Override // defpackage.vu
    public final void a(vu vuVar) {
        cv cvVar = this.h;
        if (cvVar.c && !cvVar.j) {
            cvVar.d((int) ((((cv) cvVar.l.get(0)).g * ((ta0) this.b).q0) + 0.5f));
        }
    }

    @Override // defpackage.bp1
    public final void d() {
        vm vmVar = this.b;
        ta0 ta0Var = (ta0) vmVar;
        int i = ta0Var.r0;
        int i2 = ta0Var.s0;
        int i3 = ta0Var.u0;
        cv cvVar = this.h;
        if (i3 == 1) {
            if (i != -1) {
                cvVar.l.add(vmVar.T.d.h);
                this.b.T.d.h.k.add(cvVar);
                cvVar.f = i;
            } else if (i2 != -1) {
                cvVar.l.add(vmVar.T.d.i);
                this.b.T.d.i.k.add(cvVar);
                cvVar.f = -i2;
            } else {
                cvVar.b = true;
                cvVar.l.add(vmVar.T.d.i);
                this.b.T.d.i.k.add(cvVar);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            cvVar.l.add(vmVar.T.e.h);
            this.b.T.e.h.k.add(cvVar);
            cvVar.f = i;
        } else if (i2 != -1) {
            cvVar.l.add(vmVar.T.e.i);
            this.b.T.e.i.k.add(cvVar);
            cvVar.f = -i2;
        } else {
            cvVar.b = true;
            cvVar.l.add(vmVar.T.e.i);
            this.b.T.e.i.k.add(cvVar);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.bp1
    public final void e() {
        vm vmVar = this.b;
        int i = ((ta0) vmVar).u0;
        cv cvVar = this.h;
        if (i == 1) {
            vmVar.Y = cvVar.g;
        } else {
            vmVar.Z = cvVar.g;
        }
    }

    @Override // defpackage.bp1
    public final void f() {
        this.h.c();
    }

    @Override // defpackage.bp1
    public final boolean k() {
        return false;
    }

    public final void m(cv cvVar) {
        cv cvVar2 = this.h;
        cvVar2.k.add(cvVar);
        cvVar.l.add(cvVar2);
    }
}
