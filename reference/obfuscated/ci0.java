package defpackage;

import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ci0 extends z {
    public final JsonArray f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci0(rg0 rg0Var, JsonArray jsonArray) {
        super(rg0Var, null);
        rg0Var.getClass();
        jsonArray.getClass();
        this.f = jsonArray;
        this.g = jsonArray.p.size();
        this.h = -1;
    }

    @Override // defpackage.z
    public final JsonElement F(String str) {
        str.getClass();
        return (JsonElement) this.f.p.get(Integer.parseInt(str));
    }

    @Override // defpackage.z
    public final String R(a71 a71Var, int i) {
        a71Var.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.z
    public final JsonElement T() {
        return this.f;
    }

    @Override // defpackage.xk
    public final int w(a71 a71Var) {
        a71Var.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }
}
