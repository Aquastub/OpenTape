package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.android.billingclient.api.InAppMessageResponseListener;
import com.android.billingclient.api.InAppMessageResult;
import com.android.billingclient.api.a;
import com.google.android.gms.internal.play_billing.zzc;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class rt1 extends ResultReceiver {
    public final /* synthetic */ InAppMessageResponseListener p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt1(a aVar, Handler handler, InAppMessageResponseListener inAppMessageResponseListener) {
        super(handler);
        this.p = inAppMessageResponseListener;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        InAppMessageResult inAppMessageResult;
        if (bundle == null) {
            inAppMessageResult = new InAppMessageResult(0, null);
        } else {
            int i2 = zzc.a;
            int i3 = bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
            String string = bundle.getString("IN_APP_MESSAGE_PURCHASE_TOKEN");
            bundle.getString("IN_APP_MESSAGE_PURCHASE_ID");
            inAppMessageResult = new InAppMessageResult(string, i3, 0);
        }
        this.p.onInAppMessageResponse(inAppMessageResult);
    }
}
