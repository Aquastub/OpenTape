package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.superwall.sdk.network.device.DeviceHelper;
import com.superwall.sdk.paywall.view.webview.LocalResourceHandler;
import com.superwall.sdk.paywall.view.webview.SWWebView;
import com.superwall.sdk.storage.core_data.CoreDataManager;
import com.superwall.sdk.storage.core_data.SuperwallDatabase;
import com.unity3d.services.core.di.UnityAdsModule;
import java.io.File;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Context q;

    public /* synthetic */ eo(Context context, int i) {
        this.p = i;
        this.q = context;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        SuperwallDatabase superwallDatabase_delegate$lambda$0;
        Context _init_$lambda$0;
        GestureDetector gestureDetector_delegate$lambda$0;
        LocalResourceHandler localResourceHandler_delegate$lambda$2;
        File glInfoDataStore$lambda$2;
        File webViewConfigurationDataStore$lambda$3;
        int i = this.p;
        Context context = this.q;
        switch (i) {
            case 0:
                superwallDatabase_delegate$lambda$0 = CoreDataManager.superwallDatabase_delegate$lambda$0(context);
                return superwallDatabase_delegate$lambda$0;
            case 1:
                _init_$lambda$0 = DeviceHelper._init_$lambda$0(context);
                return _init_$lambda$0;
            case 2:
                File q = xc.q(context, "firebaseSessions/sessionConfigsDataStore.data");
                FirebaseSessionsComponent.MainModule.Companion.b(q);
                return q;
            case 3:
                File q2 = xc.q(context, "firebaseSessions/sessionDataStore.data");
                FirebaseSessionsComponent.MainModule.Companion.b(q2);
                return q2;
            case 4:
                gestureDetector_delegate$lambda$0 = SWWebView.gestureDetector_delegate$lambda$0(context);
                return gestureDetector_delegate$lambda$0;
            case 5:
                localResourceHandler_delegate$lambda$2 = SWWebView.localResourceHandler_delegate$lambda$2(context);
                return localResourceHandler_delegate$lambda$2;
            case 6:
                glInfoDataStore$lambda$2 = UnityAdsModule.glInfoDataStore$lambda$2(context);
                return glInfoDataStore$lambda$2;
            default:
                webViewConfigurationDataStore$lambda$3 = UnityAdsModule.webViewConfigurationDataStore$lambda$3(context);
                return webViewConfigurationDataStore$lambda$3;
        }
    }
}
