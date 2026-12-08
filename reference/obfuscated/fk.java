package defpackage;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fk implements rj0 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ fk(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        Window window;
        View peekDecorView;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                qk qkVar = (qk) obj;
                if (lj0Var == lj0.ON_STOP && (window = qkVar.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                qk.b((qk) obj, uj0Var, lj0Var);
                break;
            default:
                j51 j51Var = (j51) obj;
                if (lj0Var != lj0.ON_START) {
                    if (lj0Var == lj0.ON_STOP) {
                        j51Var.h = false;
                        break;
                    }
                } else {
                    j51Var.h = true;
                    break;
                }
                break;
        }
    }
}
