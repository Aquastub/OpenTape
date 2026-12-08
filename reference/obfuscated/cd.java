package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cd {
    public static final cd p;
    public static final cd q;
    public static final cd r;
    public static final /* synthetic */ cd[] s;

    static {
        cd cdVar = new cd("SUSPEND", 0);
        p = cdVar;
        cd cdVar2 = new cd("DROP_OLDEST", 1);
        q = cdVar2;
        cd cdVar3 = new cd("DROP_LATEST", 2);
        r = cdVar3;
        s = new cd[]{cdVar, cdVar2, cdVar3};
    }

    public static cd valueOf(String str) {
        return (cd) Enum.valueOf(cd.class, str);
    }

    public static cd[] values() {
        return (cd[]) s.clone();
    }
}
