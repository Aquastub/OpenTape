package defpackage;

import android.content.res.Resources;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc1 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ SuperwallPaywallActivity q;

    public /* synthetic */ nc1(int i, SuperwallPaywallActivity superwallPaywallActivity) {
        this.p = i;
        this.q = superwallPaywallActivity;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 notifications$lambda$0;
        boolean onCreate$lambda$2;
        int i = this.p;
        SuperwallPaywallActivity superwallPaywallActivity = this.q;
        switch (i) {
            case 0:
                notifications$lambda$0 = SuperwallPaywallActivity.notifications$lambda$0(superwallPaywallActivity, (o80) obj);
                return notifications$lambda$0;
            default:
                onCreate$lambda$2 = SuperwallPaywallActivity.onCreate$lambda$2(superwallPaywallActivity, (Resources) obj);
                return Boolean.valueOf(onCreate$lambda$2);
        }
    }
}
