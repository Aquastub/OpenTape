package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i51 {
    public final j51 a;
    public final h51 b;

    public i51(j51 j51Var) {
        this.a = j51Var;
        this.b = new h51(j51Var);
    }

    public final void a(Bundle bundle) {
        j51 j51Var = this.a;
        k51 k51Var = j51Var.a;
        if (!j51Var.e) {
            j51Var.a();
        }
        if (((xj0) k51Var.getLifecycle()).i.compareTo(mj0.s) >= 0) {
            te0.A(((xj0) k51Var.getLifecycle()).i, "performRestore cannot be called when owner is ");
            return;
        }
        if (j51Var.g) {
            t0.o("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundle2 = fu1.v(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        j51Var.f = bundle2;
        j51Var.g = true;
    }

    public final void b(Bundle bundle) {
        j51 j51Var = this.a;
        Bundle O = ef0.O((xv0[]) Arrays.copyOf(new xv0[0], 0));
        Bundle bundle2 = j51Var.f;
        if (bundle2 != null) {
            O.putAll(bundle2);
        }
        synchronized (j51Var.c) {
            for (Map.Entry entry : j51Var.d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle a = ((g51) entry.getValue()).a();
                str.getClass();
                O.putBundle(str, a);
            }
        }
        if (O.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", O);
    }
}
