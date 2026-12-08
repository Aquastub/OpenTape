package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class e7 implements g51 {
    public final /* synthetic */ int a;
    public final Object b;

    public e7(h51 h51Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        h51Var.c("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.g51
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((g7) obj).getDelegate().getClass();
                return bundle;
            default:
                Bundle O = ef0.O((xv0[]) Arrays.copyOf(new xv0[0], 0));
                List Z0 = fj.Z0((LinkedHashSet) obj);
                O.putStringArrayList("classes_to_restore", Z0 instanceof ArrayList ? (ArrayList) Z0 : new ArrayList<>(Z0));
                return O;
        }
    }

    public e7(g7 g7Var) {
        this.a = 0;
        this.b = g7Var;
    }
}
