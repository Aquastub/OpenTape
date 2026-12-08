package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zm1 extends bn1 {
    public static zm1 c;
    public static final hz0 d = new hz0(21);
    public final Application b;

    public zm1(Application application) {
        this.b = application;
    }

    public final xm1 a(Class cls, Application application) {
        if (!l6.class.isAssignableFrom(cls)) {
            return super.create(cls);
        }
        try {
            xm1 xm1Var = (xm1) cls.getConstructor(Application.class).newInstance(application);
            xm1Var.getClass();
            return xm1Var;
        } catch (IllegalAccessException e) {
            te0.l("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            te0.l("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            te0.l("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            te0.l("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    @Override // defpackage.bn1, defpackage.an1
    public final xm1 create(Class cls, qp qpVar) {
        qpVar.getClass();
        if (this.b != null) {
            return create(cls);
        }
        Application application = (Application) qpVar.a(d);
        if (application != null) {
            return a(cls, application);
        }
        if (!l6.class.isAssignableFrom(cls)) {
            return ef0.b0(cls);
        }
        t0.k("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // defpackage.bn1, defpackage.an1
    public final xm1 create(Class cls) {
        cls.getClass();
        Application application = this.b;
        if (application != null) {
            return a(cls, application);
        }
        b20.h("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }
}
