package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fj0 {
    public static final fj0 p;
    public static final fj0 q;
    public static final /* synthetic */ fj0[] r;

    /* JADX INFO: Fake field, exist only in values array */
    fj0 EF0;

    static {
        fj0 fj0Var = new fj0("SYNCHRONIZED", 0);
        fj0 fj0Var2 = new fj0("PUBLICATION", 1);
        p = fj0Var2;
        fj0 fj0Var3 = new fj0("NONE", 2);
        q = fj0Var3;
        r = new fj0[]{fj0Var, fj0Var2, fj0Var3};
    }

    public static fj0 valueOf(String str) {
        return (fj0) Enum.valueOf(fj0.class, str);
    }

    public static fj0[] values() {
        return (fj0[]) r.clone();
    }
}
