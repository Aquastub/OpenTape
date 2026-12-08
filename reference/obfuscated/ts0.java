package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class ts0 {
    public static final ss0 a;
    public static final ss0 b;

    static {
        az0 az0Var = az0.c;
        ss0 ss0Var = null;
        try {
            ss0Var = (ss0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ss0Var;
        b = new ss0();
    }
}
