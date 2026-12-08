package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hm0 implements vi0 {
    public static final hm0 a = new hm0();
    public static final tx0 b = new tx0("kotlin.Long", sx0.y);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        return Long.valueOf(zsVar.m());
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        bzVar.r(((Number) obj).longValue());
    }
}
