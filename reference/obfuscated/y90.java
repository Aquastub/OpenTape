package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class y90 extends f0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, y90> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected gk1 unknownFields;

    public y90() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = gk1.f;
    }

    public static y90 d(Class cls) {
        y90 y90Var = defaultInstanceMap.get(cls);
        if (y90Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                y90Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (y90Var != null) {
            return y90Var;
        }
        y90 y90Var2 = (y90) ((y90) qk1.d(cls)).c(6);
        if (y90Var2 != null) {
            defaultInstanceMap.put(cls, y90Var2);
            return y90Var2;
        }
        w31.d();
        return null;
    }

    public static Object e(Method method, y90 y90Var, Object... objArr) {
        try {
            return method.invoke(y90Var, objArr);
        } catch (IllegalAccessException e) {
            te0.m("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            te0.m("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(y90 y90Var, boolean z) {
        byte byteValue = ((Byte) y90Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        az0 az0Var = az0.c;
        az0Var.getClass();
        boolean c = az0Var.a(y90Var.getClass()).c(y90Var);
        if (z) {
            y90Var.c(2);
        }
        return c;
    }

    public static void j(Class cls, y90 y90Var) {
        y90Var.h();
        defaultInstanceMap.put(cls, y90Var);
    }

    @Override // defpackage.f0
    public final int a(r51 r51Var) {
        int i;
        int i2;
        if (g()) {
            if (r51Var == null) {
                az0 az0Var = az0.c;
                az0Var.getClass();
                i2 = az0Var.a(getClass()).i(this);
            } else {
                i2 = r51Var.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            t0.o(ev.m(i2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & DescriptorProtos.Edition.EDITION_MAX_VALUE) != Integer.MAX_VALUE) {
            return i3 & DescriptorProtos.Edition.EDITION_MAX_VALUE;
        }
        if (r51Var == null) {
            az0 az0Var2 = az0.c;
            az0Var2.getClass();
            i = az0Var2.a(getClass()).i(this);
        } else {
            i = r51Var.i(this);
        }
        k(i);
        return i;
    }

    @Override // defpackage.f0
    public final void b(aj ajVar) {
        az0 az0Var = az0.c;
        az0Var.getClass();
        r51 a = az0Var.a(getClass());
        io1 io1Var = ajVar.a;
        if (io1Var == null) {
            io1Var = new io1(ajVar);
        }
        a.e(this, io1Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        az0 az0Var = az0.c;
        az0Var.getClass();
        return az0Var.a(getClass()).f(this, (y90) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= DescriptorProtos.Edition.EDITION_MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            az0 az0Var = az0.c;
            az0Var.getClass();
            return az0Var.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            az0 az0Var2 = az0.c;
            az0Var2.getClass();
            this.memoizedHashCode = az0Var2.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    public final y90 i() {
        return (y90) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            t0.o(ev.m(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & DescriptorProtos.Edition.EDITION_MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = kq0.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        kq0.c(this, sb, 0);
        return sb.toString();
    }
}
