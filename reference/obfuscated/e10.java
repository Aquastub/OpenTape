package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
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
public final class e10 {
    public static final e10 q;
    public static final e10 r;
    public static final e10[] s;
    public static final /* synthetic */ e10[] t;
    public final int p;

    /* JADX INFO: Fake field, exist only in values array */
    e10 EF0;

    static {
        zf0 zf0Var = zf0.DOUBLE;
        e10 e10Var = new e10("DOUBLE", 0, 0, 1, zf0Var);
        zf0 zf0Var2 = zf0.FLOAT;
        e10 e10Var2 = new e10("FLOAT", 1, 1, 1, zf0Var2);
        zf0 zf0Var3 = zf0.LONG;
        e10 e10Var3 = new e10("INT64", 2, 2, 1, zf0Var3);
        e10 e10Var4 = new e10("UINT64", 3, 3, 1, zf0Var3);
        zf0 zf0Var4 = zf0.INT;
        e10 e10Var5 = new e10("INT32", 4, 4, 1, zf0Var4);
        e10 e10Var6 = new e10("FIXED64", 5, 5, 1, zf0Var3);
        e10 e10Var7 = new e10("FIXED32", 6, 6, 1, zf0Var4);
        zf0 zf0Var5 = zf0.BOOLEAN;
        e10 e10Var8 = new e10("BOOL", 7, 7, 1, zf0Var5);
        zf0 zf0Var6 = zf0.STRING;
        e10 e10Var9 = new e10("STRING", 8, 8, 1, zf0Var6);
        zf0 zf0Var7 = zf0.MESSAGE;
        e10 e10Var10 = new e10("MESSAGE", 9, 9, 1, zf0Var7);
        zf0 zf0Var8 = zf0.BYTE_STRING;
        e10 e10Var11 = new e10("BYTES", 10, 10, 1, zf0Var8);
        e10 e10Var12 = new e10("UINT32", 11, 11, 1, zf0Var4);
        zf0 zf0Var9 = zf0.ENUM;
        e10 e10Var13 = new e10("ENUM", 12, 12, 1, zf0Var9);
        e10 e10Var14 = new e10("SFIXED32", 13, 13, 1, zf0Var4);
        e10 e10Var15 = new e10("SFIXED64", 14, 14, 1, zf0Var3);
        e10 e10Var16 = new e10("SINT32", 15, 15, 1, zf0Var4);
        e10 e10Var17 = new e10("SINT64", 16, 16, 1, zf0Var3);
        e10 e10Var18 = new e10("GROUP", 17, 17, 1, zf0Var7);
        e10 e10Var19 = new e10("DOUBLE_LIST", 18, 18, 2, zf0Var);
        e10 e10Var20 = new e10("FLOAT_LIST", 19, 19, 2, zf0Var2);
        e10 e10Var21 = new e10("INT64_LIST", 20, 20, 2, zf0Var3);
        e10 e10Var22 = new e10("UINT64_LIST", 21, 21, 2, zf0Var3);
        e10 e10Var23 = new e10("INT32_LIST", 22, 22, 2, zf0Var4);
        e10 e10Var24 = new e10("FIXED64_LIST", 23, 23, 2, zf0Var3);
        e10 e10Var25 = new e10("FIXED32_LIST", 24, 24, 2, zf0Var4);
        e10 e10Var26 = new e10("BOOL_LIST", 25, 25, 2, zf0Var5);
        e10 e10Var27 = new e10("STRING_LIST", 26, 26, 2, zf0Var6);
        e10 e10Var28 = new e10("MESSAGE_LIST", 27, 27, 2, zf0Var7);
        e10 e10Var29 = new e10("BYTES_LIST", 28, 28, 2, zf0Var8);
        e10 e10Var30 = new e10("UINT32_LIST", 29, 29, 2, zf0Var4);
        e10 e10Var31 = new e10("ENUM_LIST", 30, 30, 2, zf0Var9);
        e10 e10Var32 = new e10("SFIXED32_LIST", 31, 31, 2, zf0Var4);
        e10 e10Var33 = new e10("SFIXED64_LIST", 32, 32, 2, zf0Var3);
        e10 e10Var34 = new e10("SINT32_LIST", 33, 33, 2, zf0Var4);
        e10 e10Var35 = new e10("SINT64_LIST", 34, 34, 2, zf0Var3);
        e10 e10Var36 = new e10("DOUBLE_LIST_PACKED", 35, 35, 3, zf0Var);
        q = e10Var36;
        e10 e10Var37 = new e10("FLOAT_LIST_PACKED", 36, 36, 3, zf0Var2);
        e10 e10Var38 = new e10("INT64_LIST_PACKED", 37, 37, 3, zf0Var3);
        e10 e10Var39 = new e10("UINT64_LIST_PACKED", 38, 38, 3, zf0Var3);
        e10 e10Var40 = new e10("INT32_LIST_PACKED", 39, 39, 3, zf0Var4);
        e10 e10Var41 = new e10("FIXED64_LIST_PACKED", 40, 40, 3, zf0Var3);
        e10 e10Var42 = new e10("FIXED32_LIST_PACKED", 41, 41, 3, zf0Var4);
        e10 e10Var43 = new e10("BOOL_LIST_PACKED", 42, 42, 3, zf0Var5);
        e10 e10Var44 = new e10("UINT32_LIST_PACKED", 43, 43, 3, zf0Var4);
        e10 e10Var45 = new e10("ENUM_LIST_PACKED", 44, 44, 3, zf0Var9);
        e10 e10Var46 = new e10("SFIXED32_LIST_PACKED", 45, 45, 3, zf0Var4);
        e10 e10Var47 = new e10("SFIXED64_LIST_PACKED", 46, 46, 3, zf0Var3);
        e10 e10Var48 = new e10("SINT32_LIST_PACKED", 47, 47, 3, zf0Var4);
        e10 e10Var49 = new e10("SINT64_LIST_PACKED", 48, 48, 3, zf0Var3);
        r = e10Var49;
        t = new e10[]{e10Var, e10Var2, e10Var3, e10Var4, e10Var5, e10Var6, e10Var7, e10Var8, e10Var9, e10Var10, e10Var11, e10Var12, e10Var13, e10Var14, e10Var15, e10Var16, e10Var17, e10Var18, e10Var19, e10Var20, e10Var21, e10Var22, e10Var23, e10Var24, e10Var25, e10Var26, e10Var27, e10Var28, e10Var29, e10Var30, e10Var31, e10Var32, e10Var33, e10Var34, e10Var35, e10Var36, e10Var37, e10Var38, e10Var39, e10Var40, e10Var41, e10Var42, e10Var43, e10Var44, e10Var45, e10Var46, e10Var47, e10Var48, e10Var49, new e10("GROUP_LIST", 49, 49, 2, zf0Var7), new e10("MAP", 50, 50, 4, zf0.VOID)};
        e10[] values = values();
        s = new e10[values.length];
        for (e10 e10Var50 : values) {
            s[e10Var50.p] = e10Var50;
        }
    }

    public e10(String str, int i, int i2, int i3, zf0 zf0Var) {
        this.p = i2;
        int A = fo.A(i3);
        if (A == 1) {
            zf0Var.getClass();
        } else if (A == 3) {
            zf0Var.getClass();
        }
        if (i3 == 1) {
            zf0Var.ordinal();
        }
    }

    public static e10 valueOf(String str) {
        return (e10) Enum.valueOf(e10.class, str);
    }

    public static e10[] values() {
        return (e10[]) t.clone();
    }
}
