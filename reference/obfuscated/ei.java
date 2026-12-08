package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ei {
    public static final ei p;
    public static final ei q;
    public static final /* synthetic */ ei[] r;

    static {
        ei eiVar = new ei("NONE", 0);
        p = eiVar;
        ei eiVar2 = new ei("ALL_JSON_OBJECTS", 1);
        ei eiVar3 = new ei("POLYMORPHIC", 2);
        q = eiVar3;
        r = new ei[]{eiVar, eiVar2, eiVar3};
    }

    public static ei valueOf(String str) {
        return (ei) Enum.valueOf(ei.class, str);
    }

    public static ei[] values() {
        return (ei[]) r.clone();
    }
}
