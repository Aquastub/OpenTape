package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class m30 {
    public static final m30 p;
    public static final m30 q;
    public static final m30 r;
    public static final /* synthetic */ m30[] s;

    static {
        m30 m30Var = new m30("FIT_CENTER", 0);
        p = m30Var;
        m30 m30Var2 = new m30("FIT_WIDTH", 1);
        q = m30Var2;
        m30 m30Var3 = new m30("FIT_HEIGHT", 2);
        r = m30Var3;
        s = new m30[]{m30Var, m30Var2, m30Var3, new m30("CENTER_CROP", 3)};
    }

    public static m30 valueOf(String str) {
        return (m30) Enum.valueOf(m30.class, str);
    }

    public static m30[] values() {
        return (m30[]) s.clone();
    }
}
