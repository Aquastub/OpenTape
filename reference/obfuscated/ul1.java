package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class ul1 {
    public final ja a;
    public final ja b;
    public final ja c;

    public ul1(ja jaVar, ja jaVar2, ja jaVar3) {
        this.a = jaVar;
        this.b = jaVar2;
        this.c = jaVar3;
    }

    public abstract vl1 a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ja jaVar = this.c;
        Class cls2 = (Class) jaVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        jaVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        ja jaVar = this.a;
        Method method = (Method) jaVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, ul1.class.getClassLoader()).getDeclaredMethod("read", ul1.class);
        jaVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        ja jaVar = this.b;
        Method method = (Method) jaVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, ul1.class);
        jaVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((vl1) this).e.readParcelable(vl1.class.getClassLoader());
    }

    public final wl1 g() {
        String readString = ((vl1) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (wl1) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            te0.m("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            te0.m("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            te0.m("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            te0.m("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void h(int i);

    public final void i(wl1 wl1Var) {
        if (wl1Var == null) {
            ((vl1) this).e.writeString(null);
            return;
        }
        try {
            ((vl1) this).e.writeString(b(wl1Var.getClass()).getName());
            vl1 a = a();
            try {
                d(wl1Var.getClass()).invoke(null, wl1Var, a);
                Parcel parcel = a.e;
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                te0.m("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                te0.m("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                te0.m("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                te0.m("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            te0.m(wl1Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
