package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t01 {
    public static final t01 p;
    public static final /* synthetic */ t01[] q;

    static {
        t01 t01Var = new t01("ALLOW", 0);
        p = t01Var;
        q = new t01[]{t01Var, new t01("PREVENT_WHEN_EMPTY", 1), new t01("PREVENT", 2)};
    }

    public static t01 valueOf(String str) {
        return (t01) Enum.valueOf(t01.class, str);
    }

    public static t01[] values() {
        return (t01[]) q.clone();
    }
}
