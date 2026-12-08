package defpackage;

import java.util.LinkedHashMap;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ei0 extends zh0 {
    public String i;
    public boolean j;

    @Override // defpackage.zh0
    public final JsonElement J() {
        return new JsonObject((LinkedHashMap) this.h);
    }

    @Override // defpackage.zh0
    public final void M(String str, JsonElement jsonElement) {
        str.getClass();
        jsonElement.getClass();
        if (!this.j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
            String str2 = this.i;
            if (str2 == null) {
                ef0.J0("tag");
                throw null;
            }
            linkedHashMap.put(str2, jsonElement);
            this.j = true;
            return;
        }
        if (jsonElement instanceof JsonPrimitive) {
            this.i = ((JsonPrimitive) jsonElement).b();
            this.j = false;
        } else {
            if (jsonElement instanceof JsonObject) {
                throw xc.b(wh0.b);
            }
            if (jsonElement instanceof JsonArray) {
                throw xc.b(ug0.b);
            }
            te0.b();
        }
    }
}
