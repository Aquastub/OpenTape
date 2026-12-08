package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class l51 implements an1 {
    public final Application a;
    public final zm1 b;
    public final Bundle c;
    public final nj0 d;
    public final h51 e;

    public l51(Application application, k51 k51Var, Bundle bundle) {
        zm1 zm1Var;
        this.e = k51Var.getSavedStateRegistry();
        this.d = k51Var.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (zm1.c == null) {
                zm1.c = new zm1(application);
            }
            zm1Var = zm1.c;
            zm1Var.getClass();
        } else {
            zm1Var = new zm1(null);
        }
        this.b = zm1Var;
    }

    public final xm1 a(Class cls, String str) {
        z41 z41Var;
        cls.getClass();
        nj0 nj0Var = this.d;
        if (nj0Var == null) {
            b20.h("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom = l6.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor a = (!isAssignableFrom || application == null) ? m51.a(cls, m51.b) : m51.a(cls, m51.a);
        if (a == null) {
            if (application != null) {
                return this.b.create(cls);
            }
            if (bn1.a == null) {
                bn1.a = new bn1();
            }
            bn1.a.getClass();
            return ef0.b0(cls);
        }
        h51 h51Var = this.e;
        h51Var.getClass();
        Bundle a2 = h51Var.a(str);
        if (a2 == null) {
            a2 = this.c;
        }
        if (a2 == null) {
            z41Var = new z41();
        } else {
            ClassLoader classLoader = z41.class.getClassLoader();
            classLoader.getClass();
            a2.setClassLoader(classLoader);
            sn0 sn0Var = new sn0(a2.size());
            for (String str2 : a2.keySet()) {
                str2.getClass();
                sn0Var.put(str2, a2.get(str2));
            }
            z41Var = new z41(sn0Var.b());
        }
        a51 a51Var = new a51(str, z41Var);
        a51Var.g(nj0Var, h51Var);
        mj0 mj0Var = ((xj0) nj0Var).i;
        if (mj0Var == mj0.q || mj0Var.compareTo(mj0.s) >= 0) {
            h51Var.d();
        } else {
            nj0Var.a(new ut(nj0Var, h51Var));
        }
        xm1 b = (!isAssignableFrom || application == null) ? m51.b(cls, a, z41Var) : m51.b(cls, a, application, z41Var);
        b.addCloseable("androidx.lifecycle.savedstate.vm.tag", a51Var);
        return b;
    }

    @Override // defpackage.an1
    public final xm1 create(Class cls, qp qpVar) {
        qpVar.getClass();
        String str = (String) qpVar.a(cn1.b);
        if (str == null) {
            t0.o("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (qpVar.a(ef0.e) == null || qpVar.a(ef0.f) == null) {
            if (this.d != null) {
                return a(cls, str);
            }
            t0.o("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) qpVar.a(zm1.d);
        boolean isAssignableFrom = l6.class.isAssignableFrom(cls);
        Constructor a = (!isAssignableFrom || application == null) ? m51.a(cls, m51.b) : m51.a(cls, m51.a);
        return a == null ? this.b.create(cls, qpVar) : (!isAssignableFrom || application == null) ? m51.b(cls, a, ef0.a0(qpVar)) : m51.b(cls, a, application, ef0.a0(qpVar));
    }

    @Override // defpackage.an1
    public final xm1 create(ji0 ji0Var, qp qpVar) {
        return create(vs.K(ji0Var), qpVar);
    }

    @Override // defpackage.an1
    public final xm1 create(Class cls) {
        cls.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return a(cls, canonicalName);
        }
        t0.k("Local and anonymous classes can not be ViewModels");
        return null;
    }
}
