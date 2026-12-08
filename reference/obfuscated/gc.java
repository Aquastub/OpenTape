package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.UnfetchedProduct;
import com.owner.tapee.TapeeApp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes2.dex */
public final class gc {
    public final List a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final BillingClient f;

    public gc(TapeeApp tapeeApp, List list, wa waVar) {
        this.a = list;
        if (list == null) {
            t0.o("Both productSubscriptions and productInAppPurchases missing. Define at least one of them.");
            throw null;
        }
        BillingClient.Builder builderNewBuilder = BillingClient.newBuilder(tapeeApp);
        PendingPurchasesParams.Builder builderNewBuilder2 = PendingPurchasesParams.newBuilder();
        builderNewBuilder2.getClass();
        builderNewBuilder2.enableOneTimeProducts();
        builderNewBuilder.enablePendingPurchases(builderNewBuilder2.build());
        builderNewBuilder.enableAutoServiceReconnection();
        BillingClient billingClientBuild = builderNewBuilder.setListener(new PurchasesUpdatedListener() { // from class: cc
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list2) {
                bc bcVar;
                billingResult.getClass();
                int responseCode = billingResult.getResponseCode();
                gc gcVar = this.p;
                if (responseCode != 0 || list2 == null) {
                    bcVar = billingResult.getResponseCode() == 1 ? bc.y : bc.x;
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Purchase purchase = (Purchase) it.next();
                        purchase.getClass();
                        gcVar.b(purchase);
                    }
                    gcVar.a(list2);
                    bcVar = bc.w;
                }
                new Handler(Looper.getMainLooper()).post(new dc(gcVar, bcVar, billingResult.getDebugMessage(), Integer.valueOf(billingResult.getResponseCode()), Integer.valueOf(billingResult.getOnPurchasesUpdatedSubResponseCode())));
            }
        }).build();
        billingClientBuild.getClass();
        this.f = billingClientBuild;
        if (billingClientBuild.isReady()) {
            f(this, bc.p, "BillingClient already connected, skipping.", null, 12);
        } else {
            billingClientBuild.startConnection(new io1(this, 13));
        }
    }

    public static void f(gc gcVar, bc bcVar, String str, Integer num, int i) {
        String str2 = (i & 2) != 0 ? null : str;
        Integer num2 = (i & 4) != 0 ? null : num;
        gcVar.getClass();
        new Handler(Looper.getMainLooper()).post(new dc(gcVar, bcVar, str2, num2, null));
    }

    public final void a(List list) {
        list.getClass();
        BillingClient billingClient = this.f;
        if (!billingClient.isReady()) {
            f(this, bc.A, "Billing not ready", null, 12);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Purchase purchase = (Purchase) it.next();
            if (!purchase.isAcknowledged() && purchase.getPurchaseState() == 1) {
                AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
                acknowledgePurchaseParamsBuild.getClass();
                billingClient.acknowledgePurchase(acknowledgePurchaseParamsBuild, new n4(this, 3));
            }
        }
    }

    public final synchronized void b(Purchase purchase) {
        try {
            ArrayList arrayList = this.b;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!ef0.J(((Purchase) obj).getOrderId(), purchase.getOrderId())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            String originalJson = purchase.getOriginalJson();
            originalJson.getClass();
            String signature = purchase.getSignature();
            signature.getClass();
            if (xc.l0(originalJson, signature)) {
                arrayList3.add(purchase);
            }
            this.b.clear();
            this.b.addAll(arrayList3);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        List list = this.a;
        if (list != null && !list.isEmpty()) {
            arrayList.add(BillingClient.ProductType.INAPP);
        }
        return arrayList;
    }

    public final void d(final ArrayList arrayList, final int i, final ArrayList arrayList2) {
        if (i != arrayList.size()) {
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType((String) arrayList.get(i)).build();
            queryPurchasesParamsBuild.getClass();
            this.f.queryPurchasesAsync(queryPurchasesParamsBuild, new PurchasesResponseListener() { // from class: ec
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    billingResult.getClass();
                    list.getClass();
                    int responseCode = billingResult.getResponseCode();
                    gc gcVar = this.p;
                    if (responseCode != 0) {
                        gc.f(gcVar, bc.v, billingResult.getDebugMessage(), Integer.valueOf(billingResult.getResponseCode()), 8);
                    } else {
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.addAll(list);
                        gcVar.d(arrayList, i + 1, arrayList3);
                    }
                }
            });
            return;
        }
        ArrayList arrayList3 = this.b;
        arrayList3.clear();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            b((Purchase) obj);
        }
        a(arrayList3);
        f(this, bc.u, arrayList2.toString(), null, 12);
    }

    public final void e(final ArrayList arrayList, final int i, final ArrayList arrayList2, final ArrayList arrayList3) {
        if (i == arrayList.size()) {
            ArrayList arrayList4 = this.c;
            arrayList4.clear();
            arrayList4.addAll(arrayList2);
            ArrayList arrayList5 = this.d;
            arrayList5.clear();
            arrayList5.addAll(arrayList3);
            f(this, bc.s, "Products details: " + arrayList2 + " \nUnfetched products: " + arrayList3, null, 12);
            return;
        }
        String str = (String) arrayList.get(i);
        ArrayList arrayList6 = new ArrayList();
        boolean zJ = ef0.J(str, BillingClient.ProductType.INAPP);
        List list = xy.p;
        if (zJ) {
            List list2 = this.a;
            if (list2 != null) {
                list = list2;
            }
        } else {
            ef0.J(str, BillingClient.ProductType.SUBS);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QueryProductDetailsParams.Product productBuild = QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(str).build();
            productBuild.getClass();
            arrayList6.add(productBuild);
        }
        QueryProductDetailsParams.Builder productList = QueryProductDetailsParams.newBuilder().setProductList(arrayList6);
        productList.getClass();
        this.f.queryProductDetailsAsync(productList.build(), new ProductDetailsResponseListener() { // from class: fc
            @Override // com.android.billingclient.api.ProductDetailsResponseListener
            public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
                billingResult.getClass();
                queryProductDetailsResult.getClass();
                int responseCode = billingResult.getResponseCode();
                gc gcVar = this.p;
                if (responseCode != 0) {
                    gc.f(gcVar, bc.t, billingResult.getDebugMessage(), Integer.valueOf(billingResult.getResponseCode()), 8);
                    return;
                }
                List<ProductDetails> productDetailsList = queryProductDetailsResult.getProductDetailsList();
                productDetailsList.getClass();
                ArrayList arrayList7 = arrayList2;
                arrayList7.addAll(productDetailsList);
                List<UnfetchedProduct> unfetchedProductList = queryProductDetailsResult.getUnfetchedProductList();
                unfetchedProductList.getClass();
                ArrayList arrayList8 = arrayList3;
                arrayList8.addAll(unfetchedProductList);
                gcVar.e(arrayList, i + 1, arrayList7, arrayList8);
            }
        });
    }
}
