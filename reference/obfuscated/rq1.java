package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class rq1 {
    private final String enumName;
    private final int enumOrdinal;
    public static final nq1 r;
    public static final oq1 s;
    public static final pq1 t;
    public static final /* synthetic */ rq1[] u;
    public final sq1 p;
    public final int q;

    /* JADX INFO: Fake field, exist only in values array */
    rq1 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    rq1 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    rq1 EF2;

    static {
        rq1 rq1Var = new rq1("DOUBLE", 0, sq1.DOUBLE, 1);
        rq1 rq1Var2 = new rq1("FLOAT", 1, sq1.FLOAT, 5);
        sq1 sq1Var = sq1.LONG;
        rq1 rq1Var3 = new rq1("INT64", 2, sq1Var, 0);
        rq1 rq1Var4 = new rq1("UINT64", 3, sq1Var, 0);
        sq1 sq1Var2 = sq1.INT;
        rq1 rq1Var5 = new rq1("INT32", 4, sq1Var2, 0);
        rq1 rq1Var6 = new rq1("FIXED64", 5, sq1Var, 1);
        rq1 rq1Var7 = new rq1("FIXED32", 6, sq1Var2, 5);
        rq1 rq1Var8 = new rq1("BOOL", 7, sq1.BOOLEAN, 0);
        nq1 nq1Var = new nq1("STRING", 8, sq1.STRING, 2);
        r = nq1Var;
        sq1 sq1Var3 = sq1.MESSAGE;
        oq1 oq1Var = new oq1("GROUP", 9, sq1Var3, 3);
        s = oq1Var;
        pq1 pq1Var = new pq1("MESSAGE", 10, sq1Var3, 2);
        t = pq1Var;
        u = new rq1[]{rq1Var, rq1Var2, rq1Var3, rq1Var4, rq1Var5, rq1Var6, rq1Var7, rq1Var8, nq1Var, oq1Var, pq1Var, new qq1("BYTES", 11, sq1.BYTE_STRING, 2), new rq1("UINT32", 12, sq1Var2, 0), new rq1("ENUM", 13, sq1.ENUM, 0), new rq1("SFIXED32", 14, sq1Var2, 5), new rq1("SFIXED64", 15, sq1Var, 1), new rq1("SINT32", 16, sq1Var2, 0), new rq1("SINT64", 17, sq1Var, 0)};
    }

    public rq1(String str, int i, sq1 sq1Var, int i2) {
        this.p = sq1Var;
        this.q = i2;
    }

    public static rq1 valueOf(String str) {
        for (rq1 value : values()) if (value.name().equals(str)) return value;
        throw new IllegalArgumentException("No enum constant " + str);
    }

    public static rq1[] values() {
        return (rq1[]) u.clone();
    }
}
