package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gs1 {
    private final String enumName;
    private final int enumOrdinal;
    public static final gs1 r;
    public static final gs1 s;
    public static final gs1 t;
    public static final gs1 u;
    public static final /* synthetic */ gs1[] v;
    public static final /* synthetic */ lz w;
    public final char p;
    public final char q;

    static {
        gs1 gs1Var = new gs1("OBJ", 0, '{', '}');
        r = gs1Var;
        gs1 gs1Var2 = new gs1("LIST", 1, '[', ']');
        s = gs1Var2;
        gs1 gs1Var3 = new gs1("MAP", 2, '{', '}');
        t = gs1Var3;
        gs1 gs1Var4 = new gs1("POLY_OBJ", 3, '[', ']');
        u = gs1Var4;
        gs1[] gs1VarArr = {gs1Var, gs1Var2, gs1Var3, gs1Var4};
        v = gs1VarArr;
        w = new lz(gs1VarArr);
    }

    public gs1(String str, int i, char c, char c2) {
        this.enumName = str;
        this.enumOrdinal = i;
        this.p = c;
        this.q = c2;
    }

    public String name() { return this.enumName; }
    public int ordinal() { return this.enumOrdinal; }
    @Override public String toString() { return this.enumName; }

    public static gs1 valueOf(String str) {
        for (gs1 value : values()) if (value.name().equals(str)) return value;
        throw new IllegalArgumentException("No enum constant " + str);
    }

    public static gs1[] values() {
        return (gs1[]) v.clone();
    }
}
