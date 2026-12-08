package defpackage;

import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yh0 extends z {
    public final JsonElement f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh0(rg0 rg0Var, JsonElement jsonElement, String str) {
        super(rg0Var, str);
        rg0Var.getClass();
        jsonElement.getClass();
        this.f = jsonElement;
        this.a.add("primitive");
    }

    @Override // defpackage.z
    public final JsonElement F(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f;
        }
        t0.k("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.z
    public final JsonElement T() {
        return this.f;
    }

    @Override // defpackage.xk
    public final int w(a71 a71Var) {
        a71Var.getClass();
        return 0;
    }
}
