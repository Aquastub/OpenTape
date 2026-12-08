package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ t8(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                b9 b9Var = (b9) obj;
                if (!b9Var.getInternalPopup().a()) {
                    b9Var.u.k(b9Var.getTextDirection(), b9Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = b9Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 1:
                y8 y8Var = (y8) obj;
                b9 b9Var2 = y8Var.V;
                if (!b9Var2.isAttachedToWindow() || !b9Var2.getGlobalVisibleRect(y8Var.T)) {
                    y8Var.dismiss();
                    break;
                } else {
                    y8Var.r();
                    y8Var.show();
                    break;
                }
                break;
            case 2:
                cg cgVar = (cg) obj;
                ArrayList arrayList = cgVar.w;
                if (cgVar.a() && arrayList.size() > 0) {
                    int i2 = 0;
                    if (!((bg) arrayList.get(0)).a.N) {
                        View view = cgVar.D;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                ((bg) obj2).a.show();
                            }
                            break;
                        } else {
                            cgVar.dismiss();
                            break;
                        }
                    }
                }
                break;
            default:
                va1 va1Var = (va1) obj;
                bq0 bq0Var = va1Var.w;
                if (va1Var.a() && !bq0Var.N) {
                    View view2 = va1Var.B;
                    if (view2 != null && view2.isShown()) {
                        bq0Var.show();
                        break;
                    } else {
                        va1Var.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
