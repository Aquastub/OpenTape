package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class w2 implements Application.ActivityLifecycleCallbacks {
    public Object p;
    public Activity q;
    public final int r;
    public boolean s = false;
    public boolean t = false;
    public boolean u = false;

    public w2(Activity activity) {
        this.q = activity;
        this.r = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.q == activity) {
            this.q = null;
            this.t = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.t || this.u || this.s) {
            return;
        }
        Object obj = this.p;
        try {
            Object obj2 = x2.c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.r) {
                x2.g.postAtFrontOfQueue(new k2(3, x2.b.get(activity), obj2, false));
                this.u = true;
                this.p = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.q == activity) {
            this.s = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
