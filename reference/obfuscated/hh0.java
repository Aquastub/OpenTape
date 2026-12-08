package defpackage;

import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hh0 implements vi0 {
    public static final hh0 a = new hh0();
    public static final c71 b = ef0.M("kotlinx.serialization.json.JsonElement", sw0.t, new a71[0], new k30(15));

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        return sc.g(zsVar).g();
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        JsonElement jsonElement = (JsonElement) obj;
        jsonElement.getClass();
        sc.d(bzVar);
        if (jsonElement instanceof JsonPrimitive) {
            bzVar.u(ai0.a, jsonElement);
            return;
        }
        if (jsonElement instanceof JsonObject) {
            bzVar.u(wh0.a, jsonElement);
        } else if (jsonElement instanceof JsonArray) {
            bzVar.u(ug0.a, jsonElement);
        } else {
            te0.b();
        }
    }
}
