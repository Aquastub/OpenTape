package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class b60 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ c60 q;

    public /* synthetic */ b60(c60 c60Var, int i) {
        this.p = i;
        this.q = c60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        c60 c60Var = this.q;
        switch (i) {
            case 0:
                ViewParent parent = c60Var.s.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                c60Var.a();
                View view = c60Var.s;
                if (view.isEnabled() && !view.isLongClickable() && c60Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    c60Var.v = true;
                    break;
                }
                break;
        }
    }
}
