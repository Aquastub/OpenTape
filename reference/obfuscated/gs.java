package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gs implements bs {
    public static final gs p;
    public static final gs q;
    public static final gs r;
    public static final /* synthetic */ gs[] s;

    static {
        gs gsVar = new gs("SENSITIVE", 0);
        p = gsVar;
        gs gsVar2 = new gs("INSENSITIVE", 1);
        q = gsVar2;
        gs gsVar3 = new gs("STRICT", 2);
        gs gsVar4 = new gs("LENIENT", 3);
        r = gsVar4;
        s = new gs[]{gsVar, gsVar2, gsVar3, gsVar4};
    }

    public static gs valueOf(String str) {
        return (gs) Enum.valueOf(gs.class, str);
    }

    public static gs[] values() {
        return (gs[]) s.clone();
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            msVar.b = true;
            return i;
        }
        if (ordinal == 1) {
            msVar.b = false;
            return i;
        }
        if (ordinal == 2) {
            msVar.c = true;
            return i;
        }
        if (ordinal != 3) {
            return i;
        }
        msVar.c = false;
        return i;
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "ParseCaseSensitive(true)";
        }
        if (ordinal == 1) {
            return "ParseCaseSensitive(false)";
        }
        if (ordinal == 2) {
            return "ParseStrict(true)";
        }
        if (ordinal == 3) {
            return "ParseStrict(false)";
        }
        t0.o("Unreachable");
        return null;
    }
}
