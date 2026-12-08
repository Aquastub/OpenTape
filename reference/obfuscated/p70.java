package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class p70 implements db0, k51, en1 {
    public final h60 p;
    public final dn1 q;
    public xj0 r = null;
    public i51 s = null;

    public p70(h60 h60Var, dn1 dn1Var) {
        this.p = h60Var;
        this.q = dn1Var;
    }

    public final void a(lj0 lj0Var) {
        this.r.e(lj0Var);
    }

    public final void b() {
        if (this.r == null) {
            this.r = new xj0(this);
            j51 j51Var = new j51(this, new c51(this, 1));
            this.s = new i51(j51Var);
            j51Var.a();
            ef0.g0(this);
        }
    }

    @Override // defpackage.db0
    public final qp getDefaultViewModelCreationExtras() {
        Application application;
        h60 h60Var = this.p;
        Context applicationContext = h60Var.G().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        nr0 nr0Var = new nr0(0);
        LinkedHashMap linkedHashMap = nr0Var.a;
        if (application != null) {
            linkedHashMap.put(zm1.d, application);
        }
        linkedHashMap.put(ef0.e, this);
        linkedHashMap.put(ef0.f, this);
        Bundle bundle = h60Var.v;
        if (bundle != null) {
            linkedHashMap.put(ef0.g, bundle);
        }
        return nr0Var;
    }

    @Override // defpackage.uj0
    public final nj0 getLifecycle() {
        b();
        return this.r;
    }

    @Override // defpackage.k51
    public final h51 getSavedStateRegistry() {
        b();
        return this.s.b;
    }

    @Override // defpackage.en1
    public final dn1 getViewModelStore() {
        b();
        return this.q;
    }
}
