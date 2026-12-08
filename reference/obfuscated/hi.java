package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hi {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public hi(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            lj0 lj0Var = (lj0) entry.getValue();
            List list = (List) this.a.get(lj0Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(lj0Var, list);
            }
            list.add((ii) entry.getKey());
        }
    }

    public static void a(List list, uj0 uj0Var, lj0 lj0Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ii iiVar = (ii) list.get(size);
                Method method = iiVar.b;
                try {
                    int i = iiVar.a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, uj0Var);
                    } else if (i == 2) {
                        method.invoke(obj, uj0Var, lj0Var);
                    }
                } catch (IllegalAccessException e) {
                    b20.i(e);
                    return;
                } catch (InvocationTargetException e2) {
                    te0.m("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
