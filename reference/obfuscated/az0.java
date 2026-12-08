package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class az0 {
    public static final az0 c = new az0();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final io1 a = new io1(1);

    public final r51 a(Class cls) {
        r00 r00Var;
        r51 w;
        Class cls2;
        df0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        r51 r51Var = (r51) concurrentHashMap.get(cls);
        if (r51Var != null) {
            return r51Var;
        }
        io1 io1Var = this.a;
        io1Var.getClass();
        Class cls3 = s51.a;
        if (!y90.class.isAssignableFrom(cls) && (cls2 = s51.a) != null && !cls2.isAssignableFrom(cls)) {
            t0.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        vz0 a = ((on0) io1Var.q).a(cls);
        if ((a.d & 2) == 2) {
            if (y90.class.isAssignableFrom(cls)) {
                w = new mq0(s51.c, s00.a, a.a);
            } else {
                hk1 hk1Var = s51.b;
                r00 r00Var2 = s00.b;
                if (r00Var2 == null) {
                    t0.o("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                w = new mq0(hk1Var, r00Var2, a.a);
            }
        } else if (y90.class.isAssignableFrom(cls)) {
            ss0 ss0Var = ts0.b;
            tk0 tk0Var = uk0.b;
            hk1 hk1Var2 = s51.c;
            r00 r00Var3 = fo.A(a.a()) != 1 ? s00.a : null;
            xn0 xn0Var = yn0.b;
            if (!(a instanceof vz0)) {
                int[] iArr = lq0.n;
                te0.y();
                return null;
            }
            w = lq0.w(a, ss0Var, tk0Var, hk1Var2, r00Var3, xn0Var);
        } else {
            ss0 ss0Var2 = ts0.a;
            tk0 tk0Var2 = uk0.a;
            hk1 hk1Var3 = s51.b;
            if (fo.A(a.a()) != 1) {
                r00 r00Var4 = s00.b;
                if (r00Var4 == null) {
                    t0.o("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                r00Var = r00Var4;
            } else {
                r00Var = null;
            }
            xn0 xn0Var2 = yn0.a;
            if (!(a instanceof vz0)) {
                int[] iArr2 = lq0.n;
                te0.y();
                return null;
            }
            w = lq0.w(a, ss0Var2, tk0Var2, hk1Var3, r00Var, xn0Var2);
        }
        r51 r51Var2 = (r51) concurrentHashMap.putIfAbsent(cls, w);
        return r51Var2 != null ? r51Var2 : w;
    }
}
