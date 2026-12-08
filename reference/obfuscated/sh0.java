package defpackage;

import kotlinx.serialization.json.JsonNull;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sh0 implements vi0 {
    public static final sh0 a = new sh0();
    public static final c71 b = ef0.N("kotlinx.serialization.json.JsonNull", f71.s, new a71[0]);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        sc.g(zsVar);
        if (zsVar.B()) {
            throw new ch0("Expected 'null' literal");
        }
        return JsonNull.INSTANCE;
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        ((JsonNull) obj).getClass();
        sc.d(bzVar);
        bzVar.t();
    }
}
