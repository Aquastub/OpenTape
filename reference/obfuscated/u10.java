package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class u10 {
    public static final u10 p;
    public static final /* synthetic */ u10[] q;

    static {
        u10 u10Var = new u10("TOP_DOWN", 0);
        p = u10Var;
        q = new u10[]{u10Var, new u10("BOTTOM_UP", 1)};
    }

    public static u10 valueOf(String str) {
        return (u10) Enum.valueOf(u10.class, str);
    }

    public static u10[] values() {
        return (u10[]) q.clone();
    }
}
