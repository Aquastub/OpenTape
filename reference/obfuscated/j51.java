package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class j51 {
    public final k51 a;
    public final c51 b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final hz0 c = new hz0(7);
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    public j51(k51 k51Var, c51 c51Var) {
        this.a = k51Var;
        this.b = c51Var;
    }

    public final void a() {
        k51 k51Var = this.a;
        if (((xj0) k51Var.getLifecycle()).i != mj0.q) {
            t0.o("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                t0.o("SavedStateRegistry was already attached.");
                return;
            }
            this.b.invoke();
            k51Var.getLifecycle().a(new fk(this, 2));
            this.e = true;
        }
    }
}
