package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class pg implements f90 {
    public final jo p;
    public final int q;
    public final cd r;

    public pg(jo joVar, int i, cd cdVar) {
        this.p = joVar;
        this.q = i;
        this.r = cdVar;
    }

    @Override // defpackage.f90
    public final t30 a(jo joVar, int i, cd cdVar) {
        jo joVar2 = this.p;
        jo plus = joVar.plus(joVar2);
        cd cdVar2 = cd.p;
        cd cdVar3 = this.r;
        int i2 = this.q;
        if (cdVar == cdVar2) {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = DescriptorProtos.Edition.EDITION_MAX_VALUE;
                            }
                        }
                    }
                }
                i = i2;
            }
            cdVar = cdVar3;
        }
        return (ef0.J(plus, joVar2) && i == i2 && cdVar == cdVar3) ? this : d(plus, i, cdVar);
    }

    public abstract Object c(py0 py0Var, rn rnVar);

    @Override // defpackage.t30
    public Object collect(v30 v30Var, rn rnVar) {
        Object Z = ef0.Z(new ng(v30Var, this, null, 0), rnVar);
        return Z == vo.p ? Z : ak1.a;
    }

    public abstract pg d(jo joVar, int i, cd cdVar);

    public t30 e() {
        return null;
    }

    public oy0 f(uo uoVar) {
        int i = this.q;
        if (i == -3) {
            i = -2;
        }
        s80 ogVar = new og(this, null, 0);
        oy0 oy0Var = new oy0(xc.L(uoVar, this.p), ef0.F(i, 4, this.r));
        oy0Var.d0(xo.r, oy0Var, ogVar);
        return oy0Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        vy vyVar = vy.p;
        jo joVar = this.p;
        if (joVar != vyVar) {
            arrayList.add("context=" + joVar);
        }
        int i = this.q;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        cd cdVar = cd.p;
        cd cdVar2 = this.r;
        if (cdVar2 != cdVar) {
            arrayList.add("onBufferOverflow=" + cdVar2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return ev.r(sb, fj.M0(arrayList, ", ", null, null, null, 62), ']');
    }
}
