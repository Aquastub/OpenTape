package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class oe0 extends me0 {
    public int a = 0;
    public final Context b;
    public IGetInstallReferrerService c;
    public ne0 d;

    public oe0(Context context) {
        this.b = context.getApplicationContext();
    }

    @Override // defpackage.me0
    public final void a() {
        this.a = 3;
        if (this.d != null) {
            zu0.X("Unbinding from service.");
            this.b.unbindService(this.d);
            this.d = null;
        }
        this.c = null;
    }

    @Override // defpackage.me0
    public final u70 b() {
        if (!c()) {
            t0.o("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.b.getPackageName());
        try {
            return new u70(this.c.D1(bundle), 13);
        } catch (RemoteException e) {
            zu0.Y("RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    @Override // defpackage.me0
    public final boolean c() {
        return (this.a != 2 || this.c == null || this.d == null) ? false : true;
    }

    @Override // defpackage.me0
    public final void d(pe0 pe0Var) {
        ServiceInfo serviceInfo;
        if (c()) {
            zu0.X("Service connection is valid. No need to re-initialize.");
            pe0Var.onInstallReferrerSetupFinished(0);
            return;
        }
        int i = this.a;
        if (i == 1) {
            zu0.Y("Client is already in the process of connecting to the service.");
            pe0Var.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i == 3) {
            zu0.Y("Client was already closed and can't be reused. Please create another instance.");
            pe0Var.onInstallReferrerSetupFinished(3);
            return;
        }
        zu0.X("Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.b;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.a = 0;
            zu0.X("Install Referrer service unavailable on device.");
            pe0Var.onInstallReferrerSetupFinished(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    ne0 ne0Var = new ne0(this, pe0Var);
                    this.d = ne0Var;
                    try {
                        if (context.bindService(intent2, ne0Var, 1)) {
                            zu0.X("Service was bonded successfully.");
                            return;
                        }
                        zu0.Y("Connection to service is blocked.");
                        this.a = 0;
                        pe0Var.onInstallReferrerSetupFinished(1);
                        return;
                    } catch (SecurityException unused) {
                        zu0.Y("No permission to connect to service.");
                        this.a = 0;
                        pe0Var.onInstallReferrerSetupFinished(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        zu0.Y("Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.a = 0;
        pe0Var.onInstallReferrerSetupFinished(2);
    }
}
