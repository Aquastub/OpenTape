package defpackage;

import android.content.Context;
import android.content.Intent;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.superwall.sdk.customercenter.CustomerCenterManager;
import com.superwall.sdk.customercenter.PurchasePresentationBuilder;
import com.superwall.sdk.models.customer.SubscriptionTransaction;
import com.superwall.sdk.paywall.view.webview.SWWebView;
import com.superwall.sdk.store.AutomaticPurchaseController;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import java.io.File;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb implements s80 {
    public final /* synthetic */ int p;

    public /* synthetic */ eb(int i) {
        this.p = i;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        BillingClient _init_$lambda$2;
        xv0 invoke$lambda$3;
        uj ujVar;
        ak1 _init_$lambda$0;
        ak1 _init_$lambda$22;
        int subscriptionPresentations$lambda$6;
        ak1 onRenderCrashed$lambda$3;
        Object obj3;
        switch (this.p) {
            case 0:
                _init_$lambda$2 = AutomaticPurchaseController._init_$lambda$2((Context) obj, (PurchasesUpdatedListener) obj2);
                return _init_$lambda$2;
            case 1:
                invoke$lambda$3 = CleanupDirectory.invoke$lambda$3((xv0) obj, (File) obj2);
                return invoke$lambda$3;
            case 2:
                String str = (String) obj;
                ho hoVar = (ho) obj2;
                str.getClass();
                hoVar.getClass();
                if (str.length() == 0) {
                    return hoVar.toString();
                }
                return str + ", " + hoVar;
            case 3:
                jo joVar = (jo) obj;
                ho hoVar2 = (ho) obj2;
                joVar.getClass();
                hoVar2.getClass();
                jo minusKey = joVar.minusKey(hoVar2.getKey());
                vy vyVar = vy.p;
                if (minusKey == vyVar) {
                    return hoVar2;
                }
                wa waVar = wa.r;
                lo loVar = (lo) minusKey.get(waVar);
                if (loVar == null) {
                    ujVar = new uj(hoVar2, minusKey);
                } else {
                    jo minusKey2 = minusKey.minusKey(waVar);
                    if (minusKey2 == vyVar) {
                        return new uj(loVar, hoVar2);
                    }
                    ujVar = new uj(loVar, new uj(hoVar2, minusKey2));
                }
                return ujVar;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                obj3 = bool;
                break;
            case 5:
                return ((jo) obj).plus((ho) obj2);
            case 6:
                return ((jo) obj).plus((ho) obj2);
            case 7:
                _init_$lambda$0 = CustomerCenterManager._init_$lambda$0((Context) obj, (Intent) obj2);
                return _init_$lambda$0;
            case 8:
                _init_$lambda$22 = CustomerCenterManager._init_$lambda$2(((Long) obj).longValue(), (d80) obj2);
                return _init_$lambda$22;
            case 9:
                return Boolean.valueOf(ef0.J(obj, obj2));
            case 10:
                subscriptionPresentations$lambda$6 = PurchasePresentationBuilder.subscriptionPresentations$lambda$6((SubscriptionTransaction) obj, (SubscriptionTransaction) obj2);
                return Integer.valueOf(subscriptionPresentations$lambda$6);
            case 11:
                onRenderCrashed$lambda$3 = SWWebView.onRenderCrashed$lambda$3(((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
                return onRenderCrashed$lambda$3;
            case 12:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 13:
                return obj;
            case 14:
                if (obj == null) {
                    return null;
                }
                te0.y();
                return null;
            default:
                obj3 = (kf1) obj;
                break;
        }
        return obj3;
    }
}
