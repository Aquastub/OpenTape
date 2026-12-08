package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class b70 implements a70 {
    public final int a;
    public final /* synthetic */ c70 b;

    public b70(c70 c70Var, int i) {
        this.b = c70Var;
        this.a = i;
    }

    @Override // defpackage.a70
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        c70 c70Var = this.b;
        h60 h60Var = c70Var.x;
        int i = this.a;
        if (h60Var == null || i >= 0 || !h60Var.f().O(-1, 0)) {
            return c70Var.P(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
