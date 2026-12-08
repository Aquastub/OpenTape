package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vo {
    public static final vo p;
    public static final vo q;
    public static final vo r;
    public static final /* synthetic */ vo[] s;

    static {
        vo voVar = new vo("COROUTINE_SUSPENDED", 0);
        p = voVar;
        vo voVar2 = new vo("UNDECIDED", 1);
        q = voVar2;
        vo voVar3 = new vo("RESUMED", 2);
        r = voVar3;
        s = new vo[]{voVar, voVar2, voVar3};
    }

    public static vo valueOf(String str) {
        return (vo) Enum.valueOf(vo.class, str);
    }

    public static vo[] values() {
        return (vo[]) s.clone();
    }
}
