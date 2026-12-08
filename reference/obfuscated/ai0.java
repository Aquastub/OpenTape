package defpackage;

import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ai0 implements vi0 {
    public static final ai0 a = new ai0();
    public static final c71 b = ef0.N("kotlinx.serialization.json.JsonPrimitive", sx0.A, new a71[0]);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        JsonElement g = sc.g(zsVar).g();
        if (g instanceof JsonPrimitive) {
            return (JsonPrimitive) g;
        }
        throw xc.c(-1, g.toString(), "Unexpected JSON element, expected JsonPrimitive, had " + x11.a(g.getClass()));
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
        jsonPrimitive.getClass();
        sc.d(bzVar);
        if (jsonPrimitive instanceof JsonNull) {
            bzVar.u(sh0.a, JsonNull.INSTANCE);
        } else {
            bzVar.u(ph0.a, (oh0) jsonPrimitive);
        }
    }
}
