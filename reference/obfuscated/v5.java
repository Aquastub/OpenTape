package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.superwall.sdk.billing.BillingAvailability;
import com.superwall.sdk.billing.BillingError;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.customercenter.CustomerCenterManager;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandler;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ v5(Context context, String str) {
        this.p = 16;
        this.r = context;
        this.q = str;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        MeasurementManager measurementManager;
        ak1 ak1Var;
        ak1 present$lambda$4;
        ak1 onBillingSetupFinished$lambda$24;
        ak1 sendErrorsToAllPendingRequests$lambda$30$lambda$29;
        ak1 executeRequestOnUIThread$lambda$20$lambda$19;
        ak1 onceOnMain$lambda$0;
        String[] names;
        ak1 loadSuccess$lambda$2;
        ak1 loadFailure$lambda$3;
        String onMessageReceived$lambda$0;
        boolean resetForWebViewReload$lambda$7$lambda$6;
        File unityAdsDataStoreFile;
        int i = this.p;
        int i2 = 0;
        Object obj = this.q;
        Object obj2 = this.r;
        switch (i) {
            case 0:
                measurementManager = ((AndroidAttribution) obj).getMeasurementManager((Context) obj2);
                return measurementManager;
            case 1:
                ak1Var = CommonInitAwaitingGetHeaderBiddingToken.tokenSuccess$lambda$0((CommonInitAwaitingGetHeaderBiddingToken) obj, (String) obj2);
                return ak1Var;
            case 2:
                present$lambda$4 = CustomerCenterManager.present$lambda$4((CustomerCenterManager) obj, (CustomerCenterManager.Session) obj2);
                return present$lambda$4;
            case 3:
                mz mzVar = (mz) obj;
                String str = (String) obj2;
                jz jzVar = (jz) mzVar.c;
                if (jzVar == null) {
                    Enum[] enumArr = (Enum[]) mzVar.b;
                    jzVar = new jz(str, enumArr.length);
                    for (Enum r0 : enumArr) {
                        jzVar.j(r0.name(), false);
                    }
                }
                return jzVar;
            case 4:
                onBillingSetupFinished$lambda$24 = GoogleBillingWrapper.onBillingSetupFinished$lambda$24((BillingResult) obj, (GoogleBillingWrapper) obj2);
                return onBillingSetupFinished$lambda$24;
            case 5:
                sendErrorsToAllPendingRequests$lambda$30$lambda$29 = GoogleBillingWrapper.sendErrorsToAllPendingRequests$lambda$30$lambda$29((o80) obj, (BillingError) obj2);
                return sendErrorsToAllPendingRequests$lambda$30$lambda$29;
            case 6:
                executeRequestOnUIThread$lambda$20$lambda$19 = GoogleBillingWrapper.executeRequestOnUIThread$lambda$20$lambda$19((o80) obj, (BillingAvailability.Unavailable) obj2);
                return executeRequestOnUIThread$lambda$20$lambda$19;
            case 7:
                onceOnMain$lambda$0 = InWindowPaywallHost.onceOnMain$lambda$0((AtomicBoolean) obj, (d80) obj2);
                return onceOnMain$lambda$0;
            case 8:
                a71 a71Var = (a71) obj;
                rg0 rg0Var = (rg0) obj2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                xg0 xg0Var = rg0Var.a;
                po K = xc.K(rg0Var, a71Var);
                int d = a71Var.d();
                for (int i3 = 0; i3 < d; i3++) {
                    List f = a71Var.f(i3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : f) {
                        if (obj3 instanceof qh0) {
                            arrayList.add(obj3);
                        }
                    }
                    qh0 qh0Var = (qh0) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (qh0Var != null && (names = qh0Var.names()) != null) {
                        for (String str2 : names) {
                            xc.l(linkedHashMap, a71Var, str2, i3);
                        }
                    }
                    String r = K != null ? K.r(a71Var, a71Var.e(i3)) : null;
                    if (r != null) {
                        xc.l(linkedHashMap, a71Var, r, i3);
                    }
                }
                return linkedHashMap.isEmpty() ? yy.p : linkedHashMap;
            case 9:
                a71 a71Var2 = (a71) obj;
                po poVar = (po) obj2;
                int d2 = a71Var2.d();
                String[] strArr = new String[d2];
                while (i2 < d2) {
                    strArr[i2] = poVar.r(a71Var2, a71Var2.e(i2));
                    i2++;
                }
                return strArr;
            case 10:
                loadSuccess$lambda$2 = LegacyLoadUseCase.loadSuccess$lambda$2((LegacyLoadUseCase) obj, (AdObject) obj2);
                return loadSuccess$lambda$2;
            case 11:
                loadFailure$lambda$3 = LegacyLoadUseCase.loadFailure$lambda$3((LegacyLoadUseCase) obj, (LoadResult.Failure) obj2);
                return loadFailure$lambda$3;
            case 12:
                onMessageReceived$lambda$0 = MaxAdRevenueListener.onMessageReceived$lambda$0((MaxAdRevenueListener) obj, (Bundle) obj2);
                return onMessageReceived$lambda$0;
            case 13:
                return ef0.M((String) obj, xb1.v, new a71[0], new c((mz) obj2, 24));
            case 14:
                resetForWebViewReload$lambda$7$lambda$6 = PaywallMessageHandler.resetForWebViewReload$lambda$7$lambda$6((PaywallMessageHandler) obj, (Date) obj2);
                return Boolean.valueOf(resetForWebViewReload$lambda$7$lambda$6);
            case 15:
                return ef0.M((String) obj, sw0.t, new a71[0], new c61((d61) obj2, i2));
            default:
                unityAdsDataStoreFile = ContextExtensionsKt.unityAdsDataStoreFile((Context) obj2, (String) obj);
                return unityAdsDataStoreFile;
        }
    }

    public /* synthetic */ v5(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }
}
