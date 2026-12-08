package defpackage;

import android.window.OnBackInvokedCallback;
import com.google.android.material.motion.MaterialBackHandler;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class s7 implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s7(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((z7) obj).E();
                break;
            case 1:
                ((InWindowPaywallHost) obj).onBackPressed();
                break;
            case 2:
                ((MaterialBackHandler) obj).e();
                break;
            case 3:
                ((eu0) obj).invoke();
                break;
            default:
                ((fg1) obj).run();
                break;
        }
    }
}
