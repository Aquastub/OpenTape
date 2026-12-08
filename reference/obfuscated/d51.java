package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d51 implements g51 {
    public final h51 a;
    public boolean b;
    public Bundle c;
    public final jd1 d;

    public d51(h51 h51Var, en1 en1Var) {
        h51Var.getClass();
        this.a = h51Var;
        this.d = new jd1(new c51(en1Var, 0));
    }

    @Override // defpackage.g51
    public final Bundle a() {
        Bundle O = ef0.O((xv0[]) Arrays.copyOf(new xv0[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            O.putAll(bundle);
        }
        for (Map.Entry entry : ((e51) this.d.getValue()).a.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((i60) ((z41) entry.getValue()).a.e).a();
            if (!a.isEmpty()) {
                str.getClass();
                O.putBundle(str, a);
            }
        }
        this.b = false;
        return O;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle a = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle O = ef0.O((xv0[]) Arrays.copyOf(new xv0[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            O.putAll(bundle);
        }
        if (a != null) {
            O.putAll(a);
        }
        this.c = O;
        this.b = true;
    }
}
