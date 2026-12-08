package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class at0 implements vi0 {
    public static final at0 a = new at0();
    public static final zs0 b = zs0.a;

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        throw new h71("'kotlin.Nothing' does not have instances");
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        ((Void) obj).getClass();
        throw new h71("'kotlin.Nothing' cannot be serialized");
    }
}
