package defpackage;

import android.view.View;
import com.superwall.sdk.customercenter.CustomerCenterActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ CustomerCenterActivity q;

    public /* synthetic */ gq(CustomerCenterActivity customerCenterActivity, int i) {
        this.p = i;
        this.q = customerCenterActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        CustomerCenterActivity customerCenterActivity = this.q;
        switch (i) {
            case 0:
                CustomerCenterActivity.renderToolbar$lambda$14(customerCenterActivity, view);
                break;
            case 1:
                CustomerCenterActivity.updateBanner$lambda$42$lambda$41(customerCenterActivity, view);
                break;
            case 2:
                CustomerCenterActivity.updateBanner$lambda$44$lambda$43(customerCenterActivity, view);
                break;
            default:
                CustomerCenterActivity.renderToolbar$lambda$13(customerCenterActivity, view);
                break;
        }
    }
}
