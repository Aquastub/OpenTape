package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class y9 extends kr1 {
    public static volatile y9 h;
    public static final x9 i = new x9(0);
    public final hu g = new hu();

    public static y9 M() {
        if (h != null) {
            return h;
        }
        synchronized (y9.class) {
            try {
                if (h == null) {
                    h = new y9();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h;
    }
}
