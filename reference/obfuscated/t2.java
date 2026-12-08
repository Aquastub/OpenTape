package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import com.owner.tapee.TapeeApp;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t2 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Activity q;

    public /* synthetic */ t2(Activity activity, int i) {
        this.p = i;
        this.q = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        w2 w2Var;
        Application application;
        int i = this.p;
        Activity activity = this.q;
        switch (i) {
            case 0:
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = x2.g;
                Method method = x2.f;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    activity.recreate();
                    return;
                }
                var r5 = 27;
                var r6 = 26;
                if (((i2 != 26 && i2 != 27) || method != null) && (x2.e != null || x2.d != null)) {
                    try {
                        Object obj2 = x2.c.get(activity);
                        if (obj2 != null && (obj = x2.b.get(activity)) != null) {
                            Application application2 = activity.getApplication();
                            w2 w2Var2 = new w2(activity);
                            application2.registerActivityLifecycleCallbacks(w2Var2);
                            boolean z = true;
                            handler.post(new k2(1, (Object) w2Var2, obj2, false));
                            if (i2 != 26 && i2 != 27) {
                                z = false;
                            }
                            try {
                                if (z) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        r5 = application2;
                                        r6 = w2Var2;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        application = application2;
                                        w2Var = w2Var2;
                                        handler.post(new k2(2, (Object) application, (Object) w2Var, false));
                                        throw th;
                                    }
                                } else {
                                    r5 = application2;
                                    r6 = w2Var2;
                                    activity.recreate();
                                }
                                handler.post(new k2(2, (Object) r5, (Object) r6, false));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                application = r5;
                                w2Var = r6;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                TapeeApp.u.b(null, "ads_upsell_accepted");
                mc1.b(activity, "ads_upsell", "No ads");
                return;
            default:
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                kr1.I(activity, "No ad available right now, try again later", false);
                return;
        }
    }
}
