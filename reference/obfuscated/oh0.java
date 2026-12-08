package defpackage;

import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class oh0 extends JsonPrimitive {
    public final boolean p;
    public final a71 q;
    public final String r;

    public oh0(Object obj, boolean z, a71 a71Var) {
        obj.getClass();
        this.p = z;
        this.q = a71Var;
        this.r = obj.toString();
        if (a71Var == null || a71Var.isInline()) {
            return;
        }
        t0.k("Failed requirement.");
        throw null;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public final String b() {
        return this.r;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public final boolean d() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oh0.class != obj.getClass()) {
            return false;
        }
        oh0 oh0Var = (oh0) obj;
        return this.p == oh0Var.p && ef0.J(this.r, oh0Var.r);
    }

    public final int hashCode() {
        return this.r.hashCode() + (Boolean.hashCode(this.p) * 31);
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public final String toString() {
        boolean z = this.p;
        String str = this.r;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        lb1.a(str, sb);
        return sb.toString();
    }
}
