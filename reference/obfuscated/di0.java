package defpackage;

import java.util.List;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class di0 extends bi0 {
    public final JsonObject j;
    public final List k;
    public final int l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di0(rg0 rg0Var, JsonObject jsonObject) {
        super(rg0Var, jsonObject, (String) null, 12);
        rg0Var.getClass();
        this.j = jsonObject;
        List Z0 = fj.Z0(jsonObject.p.keySet());
        this.k = Z0;
        this.l = Z0.size() * 2;
        this.m = -1;
    }

    @Override // defpackage.bi0, defpackage.z
    public final JsonElement F(String str) {
        str.getClass();
        return this.m % 2 == 0 ? eh0.c(str) : (JsonElement) zn0.K(str, this.j);
    }

    @Override // defpackage.bi0, defpackage.z
    public final String R(a71 a71Var, int i) {
        a71Var.getClass();
        return (String) this.k.get(i / 2);
    }

    @Override // defpackage.bi0, defpackage.z
    public final JsonElement T() {
        return this.j;
    }

    @Override // defpackage.bi0
    /* renamed from: Y */
    public final JsonObject T() {
        return this.j;
    }

    @Override // defpackage.bi0, defpackage.z, defpackage.xk
    public final void a(a71 a71Var) {
        a71Var.getClass();
    }

    @Override // defpackage.bi0, defpackage.xk
    public final int w(a71 a71Var) {
        a71Var.getClass();
        int i = this.m;
        if (i >= this.l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.m = i2;
        return i2;
    }
}
