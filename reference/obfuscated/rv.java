package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class rv extends cv {
    public int m;

    public rv(bp1 bp1Var) {
        super(bp1Var);
        if (bp1Var instanceof ob0) {
            this.e = 2;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.cv
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vu vuVar = (vu) obj;
            vuVar.a(vuVar);
        }
    }
}
