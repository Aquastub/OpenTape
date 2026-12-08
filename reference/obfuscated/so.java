package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class so {
    public static final so p;
    public static final so q;
    public static final so r;
    public static final so s;
    public static final so t;
    public static final /* synthetic */ so[] u;

    static {
        so soVar = new so("CPU_ACQUIRED", 0);
        p = soVar;
        so soVar2 = new so("BLOCKING", 1);
        q = soVar2;
        so soVar3 = new so("PARKING", 2);
        r = soVar3;
        so soVar4 = new so("DORMANT", 3);
        s = soVar4;
        so soVar5 = new so("TERMINATED", 4);
        t = soVar5;
        u = new so[]{soVar, soVar2, soVar3, soVar4, soVar5};
    }

    public static so valueOf(String str) {
        return (so) Enum.valueOf(so.class, str);
    }

    public static so[] values() {
        return (so[]) u.clone();
    }
}
