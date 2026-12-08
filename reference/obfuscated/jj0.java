package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jj0 {
    public static lj0 a(mj0 mj0Var) {
        mj0Var.getClass();
        int ordinal = mj0Var.ordinal();
        if (ordinal == 2) {
            return lj0.ON_DESTROY;
        }
        if (ordinal == 3) {
            return lj0.ON_STOP;
        }
        if (ordinal != 4) {
            return null;
        }
        return lj0.ON_PAUSE;
    }
}
