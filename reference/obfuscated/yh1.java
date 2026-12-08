package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yh1 {
    public static final yh1 p;
    public static final yh1 q;
    public static final yh1 r;
    public static final yh1 s;
    public static final /* synthetic */ yh1[] t;

    static {
        yh1 yh1Var = new yh1("SUCCESSFUL", 0);
        p = yh1Var;
        yh1 yh1Var2 = new yh1("REREGISTER", 1);
        q = yh1Var2;
        yh1 yh1Var3 = new yh1("CANCELLED", 2);
        r = yh1Var3;
        yh1 yh1Var4 = new yh1("ALREADY_SELECTED", 3);
        s = yh1Var4;
        t = new yh1[]{yh1Var, yh1Var2, yh1Var3, yh1Var4};
    }

    public static yh1 valueOf(String str) {
        return (yh1) Enum.valueOf(yh1.class, str);
    }

    public static yh1[] values() {
        return (yh1[]) t.clone();
    }
}
