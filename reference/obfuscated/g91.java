package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class g91 implements vi0 {
    public static final g91 a = new g91();
    public static final tx0 b = new tx0("kotlin.Short", sx0.z);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        return Short.valueOf(zsVar.o());
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        bzVar.v(((Number) obj).shortValue());
    }
}
