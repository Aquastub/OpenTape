package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bc {
    public static final bc A;
    public static final /* synthetic */ bc[] B;
    public static final bc p;
    public static final bc q;
    public static final bc r;
    public static final bc s;
    public static final bc t;
    public static final bc u;
    public static final bc v;
    public static final bc w;
    public static final bc x;
    public static final bc y;
    public static final bc z;

    static {
        bc bcVar = new bc("BILLING_CONNECTED", 0);
        p = bcVar;
        bc bcVar2 = new bc("BILLING_CONNECTION_FAILED", 1);
        q = bcVar2;
        bc bcVar3 = new bc("BILLING_DISCONNECTED", 2);
        r = bcVar3;
        bc bcVar4 = new bc("QUERY_PRODUCT_DETAILS_COMPLETE", 3);
        s = bcVar4;
        bc bcVar5 = new bc("QUERY_PRODUCT_DETAILS_FAILED", 4);
        t = bcVar5;
        bc bcVar6 = new bc("QUERY_OWNED_PURCHASES_COMPLETE", 5);
        u = bcVar6;
        bc bcVar7 = new bc("QUERY_OWNED_PURCHASES_FAILED", 6);
        v = bcVar7;
        bc bcVar8 = new bc("PURCHASE_COMPLETE", 7);
        w = bcVar8;
        bc bcVar9 = new bc("PURCHASE_FAILED", 8);
        x = bcVar9;
        bc bcVar10 = new bc("PURCHASE_CANCELLED", 9);
        y = bcVar10;
        bc bcVar11 = new bc("PURCHASE_ACKNOWLEDGE_SUCCESS", 10);
        z = bcVar11;
        bc bcVar12 = new bc("PURCHASE_ACKNOWLEDGE_FAILED", 11);
        A = bcVar12;
        B = new bc[]{bcVar, bcVar2, bcVar3, bcVar4, bcVar5, bcVar6, bcVar7, bcVar8, bcVar9, bcVar10, bcVar11, bcVar12, new bc("CONSUME_PURCHASE_SUCCESS", 12), new bc("CONSUME_PURCHASE_FAILED", 13)};
    }

    public static bc valueOf(String str) {
        return (bc) Enum.valueOf(bc.class, str);
    }

    public static bc[] values() {
        return (bc[]) B.clone();
    }
}
