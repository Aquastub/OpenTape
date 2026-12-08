package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class cs1 {
    public static final String a = cm0.i("WorkerFactory");

    public final ll0 a(Context context, String str, WorkerParameters workerParameters) {
        Class cls;
        ll0 ll0Var;
        String str2 = a;
        try {
            cls = Class.forName(str).asSubclass(ll0.class);
        } catch (Throwable th) {
            cm0.e().c(str2, "Invalid class: " + str, th);
            cls = null;
        }
        if (cls != null) {
            try {
                ll0Var = (ll0) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                cm0.e().c(str2, "Could not instantiate " + str, th2);
            }
            if (ll0Var != null || !ll0Var.isUsed()) {
                return ll0Var;
            }
            t0.o(fo.n("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
            return null;
        }
        ll0Var = null;
        if (ll0Var != null) {
        }
        return ll0Var;
    }
}
