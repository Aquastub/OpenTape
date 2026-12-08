package defpackage;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class w60 {
    public static final j91 b = new j91(0);
    public final /* synthetic */ c70 a;

    public w60(c70 c70Var) {
        this.a = c70Var;
    }

    public static Class b(String str, ClassLoader classLoader) {
        j91 j91Var = b;
        j91 j91Var2 = (j91) j91Var.get(classLoader);
        if (j91Var2 == null) {
            j91Var2 = new j91(0);
            j91Var.put(classLoader, j91Var2);
        }
        Class cls = (Class) j91Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        j91Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(String str, ClassLoader classLoader) {
        try {
            return b(str, classLoader);
        } catch (ClassCastException e) {
            throw new ck(ev.p("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ck(ev.p("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final h60 a(String str) {
        try {
            return (h60) c(str, this.a.u.x.getClassLoader()).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new ck(ev.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new ck(ev.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new ck(ev.p("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new ck(ev.p("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
