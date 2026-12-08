package defpackage;

import android.webkit.WebView;
import com.superwall.sdk.paywall.view.webview.WebviewFallbackClient;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.TestModeState;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf1 implements o80 {
    public final /* synthetic */ int p;

    public /* synthetic */ bf1(int i) {
        this.p = i;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        TestModeState.TestModeSessionData resetEntitlements$lambda$11;
        TestModeState _init_$lambda$0;
        UniversalRequestStoreOuterClass.UniversalRequestStore createDataStore$lambda$2;
        ak1 _init_$lambda$02;
        switch (this.p) {
            case 0:
                resetEntitlements$lambda$11 = TestMode.resetEntitlements$lambda$11((TestModeState.TestModeSessionData) obj);
                return resetEntitlements$lambda$11;
            case 1:
                _init_$lambda$0 = TestModeState.Updates.SetInactive._init_$lambda$0((TestModeState) obj);
                return _init_$lambda$0;
            case 2:
                createDataStore$lambda$2 = UniversalRequestDataStoreProvider.createDataStore$lambda$2((cp) obj);
                return createDataStore$lambda$2;
            default:
                _init_$lambda$02 = WebviewFallbackClient._init_$lambda$0((WebView) obj);
                return _init_$lambda$02;
        }
    }
}
