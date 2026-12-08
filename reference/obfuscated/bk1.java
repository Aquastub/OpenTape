package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bk1 implements vi0 {
    public static final bk1 b = new bk1();
    public final /* synthetic */ mz a = new mz(ak1.a, "kotlin.Unit");

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        this.a.deserialize(zsVar);
        return ak1.a;
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        ak1 ak1Var = (ak1) obj;
        ak1Var.getClass();
        this.a.serialize(bzVar, ak1Var);
    }
}
