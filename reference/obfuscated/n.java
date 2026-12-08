package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n {
    public static final n c;
    public static final n d;
    public final boolean a;
    public final Throwable b;

    static {
        if (x.s) {
            d = null;
            c = null;
        } else {
            d = new n(null, false);
            c = new n(null, true);
        }
    }

    public n(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
