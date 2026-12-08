package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class eq {
    public final Object a = new Object();
    public final ICustomTabsService b;
    public final zp c;
    public final ComponentName d;

    public eq(ICustomTabsService iCustomTabsService, zp zpVar, ComponentName componentName) {
        this.b = iCustomTabsService;
        this.c = zpVar;
        this.d = componentName;
    }

    public final void a(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.a) {
            try {
                try {
                    this.b.postMessage(this.c, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
