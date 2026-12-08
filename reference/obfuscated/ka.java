package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ka {
    public static final int a;

    static {
        Object l31Var;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            l31Var = property != null ? ub1.j0(property) : null;
        } catch (Throwable th) {
            l31Var = new l31(th);
        }
        Integer num = (Integer) (l31Var instanceof l31 ? null : l31Var);
        a = num != null ? num.intValue() : 2097152;
    }
}
