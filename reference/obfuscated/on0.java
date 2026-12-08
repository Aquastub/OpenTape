package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class on0 implements jq0 {
    public jq0[] a;

    @Override // defpackage.jq0
    public final vz0 a(Class cls) {
        for (jq0 jq0Var : this.a) {
            if (jq0Var.b(cls)) {
                return jq0Var.a(cls);
            }
        }
        b20.h("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.jq0
    public final boolean b(Class cls) {
        for (jq0 jq0Var : this.a) {
            if (jq0Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
