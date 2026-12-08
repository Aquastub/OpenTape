package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xo {
    public static final xo p;
    public static final xo q;
    public static final xo r;
    public static final xo s;
    public static final /* synthetic */ xo[] t;

    static {
        xo xoVar = new xo("DEFAULT", 0);
        p = xoVar;
        xo xoVar2 = new xo("LAZY", 1);
        q = xoVar2;
        xo xoVar3 = new xo("ATOMIC", 2);
        r = xoVar3;
        xo xoVar4 = new xo("UNDISPATCHED", 3);
        s = xoVar4;
        t = new xo[]{xoVar, xoVar2, xoVar3, xoVar4};
    }

    public static xo valueOf(String str) {
        return (xo) Enum.valueOf(xo.class, str);
    }

    public static xo[] values() {
        return (xo[]) t.clone();
    }
}
