package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class s8 extends c60 {
    public final /* synthetic */ y8 y;
    public final /* synthetic */ b9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(b9 b9Var, b9 b9Var2, y8 y8Var) {
        super(b9Var2);
        this.z = b9Var;
        this.y = y8Var;
    }

    @Override // defpackage.c60
    public final h91 b() {
        return this.y;
    }

    @Override // defpackage.c60
    public final boolean c() {
        b9 b9Var = this.z;
        if (b9Var.getInternalPopup().a()) {
            return true;
        }
        b9Var.u.k(b9Var.getTextDirection(), b9Var.getTextAlignment());
        return true;
    }
}
