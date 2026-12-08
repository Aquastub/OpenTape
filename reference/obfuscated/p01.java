package defpackage;

import android.os.Bundle;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class p01 implements rj0 {
    public final /* synthetic */ int p;
    public final Object q;

    public /* synthetic */ p01(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        View view;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                k51 k51Var = (k51) obj;
                if (lj0Var != lj0.ON_CREATE) {
                    t0.n("Next event must be ON_CREATE");
                    return;
                }
                uj0Var.getLifecycle().b(this);
                Bundle a = k51Var.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    t0.o("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    String str = stringArrayList.get(i2);
                    i2++;
                    String str2 = str;
                    try {
                        Class<? extends U> asSubclass = Class.forName(str2, false, p01.class.getClassLoader()).asSubclass(f51.class);
                        asSubclass.getClass();
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                newInstance.getClass();
                                if (!(k51Var instanceof en1)) {
                                    te0.A(k51Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                dn1 viewModelStore = ((en1) k51Var).getViewModelStore();
                                h51 savedStateRegistry = k51Var.getSavedStateRegistry();
                                LinkedHashMap linkedHashMap = viewModelStore.a;
                                LinkedHashMap linkedHashMap2 = viewModelStore.a;
                                Iterator it = fj.c1(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    xm1 xm1Var = (xm1) linkedHashMap2.get(it.next());
                                    if (xm1Var != null) {
                                        kr1.c(xm1Var, savedStateRegistry, k51Var.getLifecycle());
                                    }
                                }
                                if (!fj.c1(linkedHashMap2.keySet()).isEmpty()) {
                                    savedStateRegistry.d();
                                }
                            } catch (Exception e) {
                                te0.m(fo.l("Failed to instantiate ", str2), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        te0.m(ev.p("Class ", str2, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                qk qkVar = (qk) obj;
                qk.access$ensureViewModelStore(qkVar);
                qkVar.getLifecycle().b(this);
                return;
            case 2:
                new HashMap();
                u90[] u90VarArr = (u90[]) obj;
                if (u90VarArr.length > 0) {
                    u90 u90Var = u90VarArr[0];
                    throw null;
                }
                if (u90VarArr.length <= 0) {
                    return;
                }
                u90 u90Var2 = u90VarArr[0];
                throw null;
            case 3:
                if (lj0Var != lj0.ON_STOP || (view = ((h60) obj).W) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            default:
                if (lj0Var != lj0.ON_CREATE) {
                    te0.A(lj0Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    uj0Var.getLifecycle().b(this);
                    ((d51) obj).b();
                    return;
                }
        }
    }
}
