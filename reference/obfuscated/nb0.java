package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nb0 {
    public static final nb0 d;
    public final boolean a;
    public final lb0 b;
    public final mb0 c;

    static {
        lb0 lb0Var = lb0.a;
        mb0 mb0Var = mb0.b;
        d = new nb0(false, lb0Var, mb0Var);
        new nb0(true, lb0Var, mb0Var);
    }

    public nb0(boolean z, lb0 lb0Var, mb0 mb0Var) {
        lb0Var.getClass();
        mb0Var.getClass();
        this.a = z;
        this.b = lb0Var;
        this.c = mb0Var;
    }

    public final String toString() {
        StringBuilder u = fo.u("HexFormat(\n    upperCase = ");
        u.append(this.a);
        u.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a("        ", u);
        u.append('\n');
        u.append("    ),");
        u.append('\n');
        u.append("    number = NumberHexFormat(");
        u.append('\n');
        this.c.a("        ", u);
        u.append('\n');
        u.append("    )");
        u.append('\n');
        u.append(")");
        return u.toString();
    }
}
