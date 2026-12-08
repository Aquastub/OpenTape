package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class uo1 extends x6 {
    @Override // defpackage.y6
    public final boolean b() {
        if (!super.b() || !zu0.V("MULTI_PROCESS")) {
            return false;
        }
        int i = so1.a;
        if (vo1.f.b()) {
            return xo1.a.getStatics().isMultiProcessEnabled();
        }
        throw vo1.a();
    }
}
