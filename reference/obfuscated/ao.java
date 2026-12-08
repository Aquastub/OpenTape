package defpackage;

import android.view.KeyEvent;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ao implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ KeyEvent.Callback q;

    public /* synthetic */ ao(KeyEvent.Callback callback, int i) {
        this.p = i;
        this.q = callback;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i = this.p;
        KeyEvent.Callback callback = this.q;
        switch (i) {
            case 0:
                ((CoordinatorLayout) callback).r(0);
                break;
            default:
                MainActivity mainActivity = (MainActivity) callback;
                mainActivity.R.getViewTreeObserver().removeOnPreDrawListener(this);
                mainActivity.s(true);
                break;
        }
        return true;
    }
}
