package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ef1 {
    public static final ef1 p;
    public static final /* synthetic */ ef1[] q;

    static {
        ef1 ef1Var = new ef1("FULL", 0);
        p = ef1Var;
        q = new ef1[]{ef1Var, new ef1("FULL_STANDALONE", 1), new ef1("SHORT", 2), new ef1("SHORT_STANDALONE", 3), new ef1("NARROW", 4), new ef1("NARROW_STANDALONE", 5)};
    }

    public static ef1 valueOf(String str) {
        return (ef1) Enum.valueOf(ef1.class, str);
    }

    public static ef1[] values() {
        return (ef1[]) q.clone();
    }
}
