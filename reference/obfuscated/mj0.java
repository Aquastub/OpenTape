package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mj0 {
    public static final mj0 p;
    public static final mj0 q;
    public static final mj0 r;
    public static final mj0 s;
    public static final mj0 t;
    public static final /* synthetic */ mj0[] u;

    static {
        mj0 mj0Var = new mj0("DESTROYED", 0);
        p = mj0Var;
        mj0 mj0Var2 = new mj0("INITIALIZED", 1);
        q = mj0Var2;
        mj0 mj0Var3 = new mj0("CREATED", 2);
        r = mj0Var3;
        mj0 mj0Var4 = new mj0("STARTED", 3);
        s = mj0Var4;
        mj0 mj0Var5 = new mj0("RESUMED", 4);
        t = mj0Var5;
        u = new mj0[]{mj0Var, mj0Var2, mj0Var3, mj0Var4, mj0Var5};
    }

    public static mj0 valueOf(String str) {
        return (mj0) Enum.valueOf(mj0.class, str);
    }

    public static mj0[] values() {
        return (mj0[]) u.clone();
    }

    public final boolean d(mj0 mj0Var) {
        return compareTo(mj0Var) >= 0;
    }
}
