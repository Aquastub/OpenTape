package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class jb0 extends vm {
    public vm[] q0 = new vm[4];
    public int r0 = 0;

    public final void R(int i, ap1 ap1Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            vm vmVar = this.q0[i2];
            ArrayList arrayList2 = ap1Var.a;
            if (!arrayList2.contains(vmVar)) {
                arrayList2.add(vmVar);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            zu0.Q(this.q0[i3], i, arrayList, ap1Var);
        }
    }

    public void S() {
    }
}
