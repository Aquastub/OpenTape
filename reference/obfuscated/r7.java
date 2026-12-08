package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class r7 extends vs {
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;

    public /* synthetic */ r7(Object obj, int i) {
        this.w = i;
        this.x = obj;
    }

    @Override // defpackage.vs, defpackage.hn1
    public void p() {
        int i = this.w;
        Object obj = this.x;
        switch (i) {
            case 0:
                ((p7) obj).q.K.setVisibility(0);
                break;
            case 1:
                z7 z7Var = (z7) obj;
                z7Var.K.setVisibility(0);
                if (z7Var.K.getParent() instanceof View) {
                    View view = (View) z7Var.K.getParent();
                    WeakHashMap weakHashMap = pm1.a;
                    view.requestApplyInsets();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.hn1
    public final void r() {
        int i = this.w;
        Object obj = this.x;
        switch (i) {
            case 0:
                z7 z7Var = ((p7) obj).q;
                z7Var.K.setAlpha(1.0f);
                z7Var.N.d(null);
                z7Var.N = null;
                break;
            case 1:
                z7 z7Var2 = (z7) obj;
                z7Var2.K.setAlpha(1.0f);
                z7Var2.N.d(null);
                z7Var2.N = null;
                break;
            default:
                z7 z7Var3 = (z7) ((n8) obj).r;
                z7Var3.K.setVisibility(8);
                PopupWindow popupWindow = z7Var3.L;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (z7Var3.K.getParent() instanceof View) {
                    View view = (View) z7Var3.K.getParent();
                    WeakHashMap weakHashMap = pm1.a;
                    view.requestApplyInsets();
                }
                z7Var3.K.e();
                z7Var3.N.d(null);
                z7Var3.N = null;
                ViewGroup viewGroup = z7Var3.P;
                WeakHashMap weakHashMap2 = pm1.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }
}
