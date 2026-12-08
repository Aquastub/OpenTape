package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class s51 {
    public static final Class a;
    public static final hk1 b;
    public static final hk1 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        az0 az0Var = az0.c;
        hk1 hk1Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            az0 az0Var2 = az0.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                hk1Var = (hk1) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = hk1Var;
        c = new hk1();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += aj.j(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (aj.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (aj.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += aj.j(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += aj.j(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int intValue = ((Integer) list.get(i2)).intValue();
            i += aj.i((intValue >> 31) ^ (intValue << 1));
        }
        return i;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += aj.j((longValue >> 63) ^ (longValue << 1));
        }
        return i;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += aj.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += aj.j(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(hk1 hk1Var, Object obj, Object obj2) {
        hk1Var.getClass();
        y90 y90Var = (y90) obj;
        gk1 gk1Var = y90Var.unknownFields;
        gk1 gk1Var2 = ((y90) obj2).unknownFields;
        gk1 gk1Var3 = gk1.f;
        if (!gk1Var3.equals(gk1Var2)) {
            if (gk1Var3.equals(gk1Var)) {
                int i = gk1Var.a + gk1Var2.a;
                int[] copyOf = Arrays.copyOf(gk1Var.b, i);
                System.arraycopy(gk1Var2.b, 0, copyOf, gk1Var.a, gk1Var2.a);
                Object[] copyOf2 = Arrays.copyOf(gk1Var.c, i);
                System.arraycopy(gk1Var2.c, 0, copyOf2, gk1Var.a, gk1Var2.a);
                gk1Var = new gk1(i, copyOf, copyOf2, true);
            } else {
                gk1Var.getClass();
                if (!gk1Var2.equals(gk1Var3)) {
                    if (!gk1Var.e) {
                        te0.u();
                        return;
                    }
                    int i2 = gk1Var.a + gk1Var2.a;
                    gk1Var.a(i2);
                    System.arraycopy(gk1Var2.b, 0, gk1Var.b, gk1Var.a, gk1Var2.a);
                    System.arraycopy(gk1Var2.c, 0, gk1Var.c, gk1Var.a, gk1Var2.a);
                    gk1Var.a = i2;
                }
            }
        }
        y90Var.unknownFields = gk1Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3++;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                ajVar.getClass();
                ajVar.t(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3 += 8;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void o(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += aj.j(((Integer) list.get(i4)).intValue());
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void p(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3 += 4;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3 += 8;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void r(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                ajVar.getClass();
                ajVar.r(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3 += 4;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void s(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += aj.j(((Integer) list.get(i4)).intValue());
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += aj.j(((Long) list.get(i4)).longValue());
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3 += 4;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = aj.f;
            i3 += 8;
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ajVar.C(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += aj.i((intValue2 >> 31) ^ (intValue2 << 1));
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            ajVar.D((intValue3 >> 31) ^ (intValue3 << 1));
            i2++;
        }
    }

    public static void x(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                ajVar.E(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += aj.j((longValue2 >> 63) ^ (longValue2 << 1));
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            ajVar.F((longValue3 >> 63) ^ (longValue3 << 1));
            i2++;
        }
    }

    public static void y(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += aj.i(((Integer) list.get(i4)).intValue());
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, io1 io1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aj ajVar = (aj) io1Var.q;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ajVar.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ajVar.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += aj.j(((Long) list.get(i4)).longValue());
        }
        ajVar.D(i3);
        while (i2 < list.size()) {
            ajVar.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static Object j(Object obj, int i, cf0 cf0Var, Object obj2, hk1 hk1Var) {
        return obj2;
    }
}
