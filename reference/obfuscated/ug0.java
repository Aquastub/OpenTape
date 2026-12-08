package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ug0 implements vi0 {
    public static final ug0 a = new ug0();
    public static final tg0 b = tg0.b;

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        sc.g(zsVar);
        return new JsonArray((List) new da(hh0.a, 0).e(zsVar));
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        JsonArray jsonArray = (JsonArray) obj;
        jsonArray.getClass();
        sc.d(bzVar);
        hh0 hh0Var = hh0.a;
        ca caVar = new ca(hh0Var.getDescriptor(), 0);
        int size = jsonArray.size();
        yk b2 = bzVar.b(caVar);
        Iterator<JsonElement> it = jsonArray.iterator();
        for (int i = 0; i < size; i++) {
            b2.k(caVar, i, hh0Var, it.next());
        }
        b2.a(caVar);
    }
}
