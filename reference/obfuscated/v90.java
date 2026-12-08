package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class v90 implements jq0 {
    public static final v90 b = new v90(0);
    public final /* synthetic */ int a;

    public /* synthetic */ v90(int i) {
        this.a = i;
    }

    @Override // defpackage.jq0
    public final vz0 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!y90.class.isAssignableFrom(cls)) {
                    t0.k("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (vz0) y90.d(cls.asSubclass(y90.class)).c(3);
                } catch (Exception e) {
                    te0.m("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.jq0
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return y90.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
