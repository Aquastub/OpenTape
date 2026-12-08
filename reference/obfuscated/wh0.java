package defpackage;

import java.util.Map;
import kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wh0 implements vi0 {
    public static final wh0 a = new wh0();
    public static final vh0 b = vh0.b;

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        sc.g(zsVar);
        return new JsonObject((Map) qd.b(mb1.a, hh0.a).deserialize(zsVar));
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        JsonObject jsonObject = (JsonObject) obj;
        jsonObject.getClass();
        sc.d(bzVar);
        qd.b(mb1.a, hh0.a).serialize(bzVar, jsonObject);
    }
}
