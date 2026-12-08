package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rc implements vi0 {
    public static final rc a = new rc();
    public static final tx0 b = new tx0("kotlin.Boolean", sx0.s);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        return Boolean.valueOf(zsVar.t());
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        bzVar.w(((Boolean) obj).booleanValue());
    }
}
