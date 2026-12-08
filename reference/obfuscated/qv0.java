package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.QueryPurchasesParams;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class qv0 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static Context b;
    public static BillingClient c;
    public static boolean d;
    public static boolean e;
    public static boolean f;

    public static void a() {
        d = false;
        if (e) {
            e = false;
            b(b);
        }
    }

    public static void b(Context context) {
        if (b == null) {
            b = context.getApplicationContext();
        }
        if (d) {
            e = true;
            return;
        }
        d = true;
        if (c == null) {
            c = BillingClient.newBuilder(b).setListener(new pv0()).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
        }
        if (!c.isReady()) {
            c.startConnection(new po(24));
        } else {
            f = true;
            c.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build(), new te0());
        }
    }
}
