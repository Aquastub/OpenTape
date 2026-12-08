package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class yn0 {
    public static final xn0 a;
    public static final xn0 b;

    static {
        az0 az0Var = az0.c;
        xn0 xn0Var = null;
        try {
            xn0Var = (xn0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = xn0Var;
        b = new xn0();
    }
}
