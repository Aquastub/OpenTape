package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lj0 {
    private static final /* synthetic */ kz $ENTRIES;
    private static final /* synthetic */ lj0[] $VALUES;
    public static final jj0 Companion;
    public static final lj0 ON_ANY;
    public static final lj0 ON_CREATE;
    public static final lj0 ON_DESTROY;
    public static final lj0 ON_PAUSE;
    public static final lj0 ON_RESUME;
    public static final lj0 ON_START;
    public static final lj0 ON_STOP;

    static {
        lj0 lj0Var = new lj0("ON_CREATE", 0);
        ON_CREATE = lj0Var;
        lj0 lj0Var2 = new lj0("ON_START", 1);
        ON_START = lj0Var2;
        lj0 lj0Var3 = new lj0("ON_RESUME", 2);
        ON_RESUME = lj0Var3;
        lj0 lj0Var4 = new lj0("ON_PAUSE", 3);
        ON_PAUSE = lj0Var4;
        lj0 lj0Var5 = new lj0("ON_STOP", 4);
        ON_STOP = lj0Var5;
        lj0 lj0Var6 = new lj0("ON_DESTROY", 5);
        ON_DESTROY = lj0Var6;
        lj0 lj0Var7 = new lj0("ON_ANY", 6);
        ON_ANY = lj0Var7;
        lj0[] lj0VarArr = {lj0Var, lj0Var2, lj0Var3, lj0Var4, lj0Var5, lj0Var6, lj0Var7};
        $VALUES = lj0VarArr;
        $ENTRIES = new lz(lj0VarArr);
        Companion = new jj0();
    }

    public static lj0 valueOf(String str) {
        return (lj0) Enum.valueOf(lj0.class, str);
    }

    public static lj0[] values() {
        return (lj0[]) $VALUES.clone();
    }

    public final mj0 d() {
        switch (kj0.a[ordinal()]) {
            case 1:
            case 2:
                return mj0.r;
            case 3:
            case 4:
                return mj0.s;
            case 5:
                return mj0.t;
            case 6:
                return mj0.p;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                te0.b();
                return null;
        }
    }
}
