package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class qg extends pg {
    public final /* synthetic */ int s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qg(Object obj, jo joVar, int i, cd cdVar, int i2) {
        super(joVar, i, cdVar);
        this.s = i2;
        this.t = obj;
    }

    @Override // defpackage.pg
    public Object c(py0 py0Var, rn rnVar) {
        int i = this.s;
        ak1 ak1Var = ak1.a;
        Object obj = this.t;
        switch (i) {
            case 0:
                Object invoke = ((s80) obj).invoke(py0Var, rnVar);
                return invoke == vo.p ? invoke : ak1Var;
            default:
                t61 t61Var = new t61(py0Var);
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    xc.H(py0Var, null, null, new og((t30) it.next(), t61Var, null, 2), 3);
                }
                return ak1Var;
        }
    }

    @Override // defpackage.pg
    public pg d(jo joVar, int i, cd cdVar) {
        int i2 = this.s;
        Object obj = this.t;
        switch (i2) {
            case 0:
                return new qg((s80) obj, joVar, i, cdVar, 0);
            default:
                return new qg((Iterable) obj, joVar, i, cdVar, 1);
        }
    }

    @Override // defpackage.pg
    public oy0 f(uo uoVar) {
        switch (this.s) {
            case 1:
                s80 ogVar = new og(this, null, 0);
                oy0 oy0Var = new oy0(xc.L(uoVar, this.p), ef0.F(this.q, 4, cd.p));
                oy0Var.d0(xo.p, oy0Var, ogVar);
                return oy0Var;
            default:
                return super.f(uoVar);
        }
    }

    @Override // defpackage.pg
    public String toString() {
        switch (this.s) {
            case 0:
                return "block[" + ((s80) this.t) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }
}
