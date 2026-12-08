package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class dq implements ServiceConnection {
    public Context p;

    public abstract void a(cq cqVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.p != null) {
            a(new cq(ICustomTabsService.Stub.asInterface(iBinder), componentName));
        } else {
            t0.o("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
    }
}
