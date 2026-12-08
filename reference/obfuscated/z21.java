package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class z21 {
    public static final z21 p;
    public static final z21 q;
    public static final z21 r;
    public static final /* synthetic */ z21[] s;

    static {
        z21 z21Var = new z21("STRICT", 0);
        p = z21Var;
        z21 z21Var2 = new z21("SMART", 1);
        q = z21Var2;
        z21 z21Var3 = new z21("LENIENT", 2);
        r = z21Var3;
        s = new z21[]{z21Var, z21Var2, z21Var3};
    }

    public static z21 valueOf(String str) {
        return (z21) Enum.valueOf(z21.class, str);
    }

    public static z21[] values() {
        return (z21[]) s.clone();
    }
}
