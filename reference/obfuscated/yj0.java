package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class yj0 extends Service implements uj0 {
    public final t9 p;

    public yj0() {
        t9 t9Var = new t9();
        t9Var.a = new xj0(this);
        t9Var.b = new Handler(Looper.getMainLooper());
        this.p = t9Var;
    }

    @Override // defpackage.uj0
    public final nj0 getLifecycle() {
        return (xj0) this.p.a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        t9 t9Var = this.p;
        t9Var.getClass();
        t9Var.r(lj0.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        t9 t9Var = this.p;
        t9Var.getClass();
        t9Var.r(lj0.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        t9 t9Var = this.p;
        t9Var.getClass();
        t9Var.r(lj0.ON_STOP);
        t9Var.r(lj0.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        t9 t9Var = this.p;
        t9Var.getClass();
        t9Var.r(lj0.ON_START);
        super.onStart(intent, i);
    }
}
