package defpackage;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class y1 implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ y1(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.p;
        Message message4 = null;
        message4 = null;
        Object obj = this.q;
        switch (i) {
            case 0:
                ((r2) obj).a();
                break;
            case 1:
                h5 h5Var = (h5) obj;
                if (view == h5Var.i && (message3 = h5Var.k) != null) {
                    message4 = Message.obtain(message3);
                } else if (view == h5Var.l && (message2 = h5Var.n) != null) {
                    message4 = Message.obtain(message2);
                } else if (view == h5Var.o && (message = h5Var.q) != null) {
                    message4 = Message.obtain(message);
                }
                if (message4 != null) {
                    message4.sendToTarget();
                }
                h5Var.E.obtainMessage(1, h5Var.b).sendToTarget();
                break;
            default:
                hg1 hg1Var = ((Toolbar) obj).e0;
                sp0 sp0Var = hg1Var != null ? hg1Var.q : null;
                if (sp0Var != null) {
                    sp0Var.collapseActionView();
                    break;
                }
                break;
        }
    }
}
