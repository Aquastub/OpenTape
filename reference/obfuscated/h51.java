package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class h51 {
    public final j51 a;
    public e7 b;

    public h51(j51 j51Var) {
        this.a = j51Var;
    }

    public final Bundle a(String str) {
        j51 j51Var = this.a;
        if (!j51Var.g) {
            t0.o("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = j51Var.f;
        if (bundle == null) {
            return null;
        }
        Bundle v = bundle.containsKey(str) ? fu1.v(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            j51Var.f = null;
        }
        return v;
    }

    public final g51 b() {
        g51 g51Var;
        j51 j51Var = this.a;
        synchronized (j51Var.c) {
            Iterator it = j51Var.d.entrySet().iterator();
            do {
                g51Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                g51 g51Var2 = (g51) entry.getValue();
                if (ef0.J(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    g51Var = g51Var2;
                }
            } while (g51Var == null);
        }
        return g51Var;
    }

    public final void c(String str, g51 g51Var) {
        g51Var.getClass();
        j51 j51Var = this.a;
        synchronized (j51Var.c) {
            if (j51Var.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            j51Var.d.put(str, g51Var);
        }
    }

    public final void d() {
        if (!this.a.h) {
            t0.o("Can not perform this action after onSaveInstanceState");
            return;
        }
        e7 e7Var = this.b;
        if (e7Var == null) {
            e7Var = new e7(this);
        }
        this.b = e7Var;
        try {
            gj0.class.getDeclaredConstructor(null);
            e7 e7Var2 = this.b;
            if (e7Var2 != null) {
                ((LinkedHashSet) e7Var2.b).add(gj0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + gj0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
