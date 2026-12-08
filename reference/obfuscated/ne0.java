package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ne0 implements ServiceConnection {
    public final pe0 p;
    public final /* synthetic */ oe0 q;

    public ne0(oe0 oe0Var, pe0 pe0Var) {
        this.q = oe0Var;
        this.p = pe0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IGetInstallReferrerService proxy;
        zu0.X("Install Referrer service connected.");
        int i = IGetInstallReferrerService.Stub.p;
        if (iBinder == null) {
            proxy = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            proxy = queryLocalInterface instanceof IGetInstallReferrerService ? (IGetInstallReferrerService) queryLocalInterface : new IGetInstallReferrerService.Stub.Proxy(iBinder);
        }
        oe0 oe0Var = this.q;
        oe0Var.c = proxy;
        oe0Var.a = 2;
        this.p.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zu0.Y("Install Referrer service disconnected.");
        oe0 oe0Var = this.q;
        oe0Var.c = null;
        oe0Var.a = 0;
        this.p.onInstallReferrerServiceDisconnected();
    }
}
