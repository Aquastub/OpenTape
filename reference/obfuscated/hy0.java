package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hy0 extends uy {
    final /* synthetic */ iy0 this$0;

    /* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
    public static final class a extends uy {
        final /* synthetic */ iy0 this$0;

        public a(iy0 iy0Var) {
            this.this$0 = iy0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            iy0 iy0Var = this.this$0;
            int i = iy0Var.p + 1;
            iy0Var.p = i;
            if (i == 1 && iy0Var.s) {
                iy0Var.u.e(lj0.ON_START);
                iy0Var.s = false;
            }
        }
    }

    public hy0(iy0 iy0Var) {
        this.this$0 = iy0Var;
    }

    @Override // defpackage.uy, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = o21.q;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((o21) findFragmentByTag).p = this.this$0.w;
        }
    }

    @Override // defpackage.uy, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        iy0 iy0Var = this.this$0;
        int i = iy0Var.q - 1;
        iy0Var.q = i;
        if (i == 0) {
            Handler handler = iy0Var.t;
            handler.getClass();
            handler.postDelayed(iy0Var.v, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        v9.i(activity, new a(this.this$0));
    }

    @Override // defpackage.uy, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        iy0 iy0Var = this.this$0;
        int i = iy0Var.p - 1;
        iy0Var.p = i;
        if (i == 0 && iy0Var.r) {
            iy0Var.u.e(lj0.ON_STOP);
            iy0Var.s = true;
        }
    }
}
