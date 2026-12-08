package defpackage;

import android.content.DialogInterface;
import com.superwall.sdk.customercenter.CustomerCenterActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ fq(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                CustomerCenterActivity.renderSheet$lambda$55((CustomerCenterActivity) obj, dialogInterface);
                break;
            case 1:
                CustomerCenterActivity.renderRestoreResult$lambda$65$lambda$64((CustomerCenterActivity) obj, dialogInterface);
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
