package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ji {
    public static final ji c = new ji();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, ii iiVar, lj0 lj0Var, Class cls) {
        lj0 lj0Var2 = (lj0) hashMap.get(iiVar);
        if (lj0Var2 == null || lj0Var == lj0Var2) {
            if (lj0Var2 == null) {
                hashMap.put(iiVar, lj0Var);
            }
        } else {
            String name = iiVar.b.getName();
            String name2 = cls.getName();
            t0.k(ev.t(fo.w("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value "), String.valueOf(lj0Var2), ", new value ", String.valueOf(lj0Var)));
        }
    }

    public final hi a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            hi hiVar = (hi) hashMap2.get(superclass);
            if (hiVar == null) {
                hiVar = a(superclass, null);
            }
            hashMap.putAll(hiVar.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            hi hiVar2 = (hi) hashMap2.get(cls2);
            if (hiVar2 == null) {
                hiVar2 = a(cls2, null);
            }
            for (Map.Entry entry : hiVar2.b.entrySet()) {
                b(hashMap, (ii) entry.getKey(), (lj0) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            nu0 nu0Var = (nu0) method.getAnnotation(nu0.class);
            if (nu0Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!uj0.class.isAssignableFrom(parameterTypes[0])) {
                        t0.k("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                lj0 value = nu0Var.value();
                if (parameterTypes.length > 1) {
                    if (!lj0.class.isAssignableFrom(parameterTypes[1])) {
                        t0.k("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != lj0.ON_ANY) {
                        t0.k("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    t0.k("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new ii(i, method), value, cls);
                z = true;
            }
        }
        hi hiVar3 = new hi(hashMap);
        hashMap2.put(cls, hiVar3);
        this.b.put(cls, Boolean.valueOf(z));
        return hiVar3;
    }
}
