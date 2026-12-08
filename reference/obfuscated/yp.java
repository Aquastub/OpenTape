package defpackage;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yp implements Runnable {
    public final /* synthetic */ int p = 1;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;
    public final /* synthetic */ Parcelable s;
    public final /* synthetic */ Object t;

    public yp(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.t = systemForegroundService;
        this.q = i;
        this.s = notification;
        this.r = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        int i2 = this.q;
        Parcelable parcelable = this.s;
        Object obj = this.t;
        int i3 = this.r;
        switch (i) {
            case 0:
                ((zp) obj).q.c(i2, i3, (Bundle) parcelable);
                break;
            default:
                SystemForegroundService systemForegroundService = (SystemForegroundService) obj;
                Notification notification = (Notification) parcelable;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 31) {
                    if (i4 < 29) {
                        systemForegroundService.startForeground(i2, notification);
                        break;
                    } else {
                        od1.a(systemForegroundService, i2, notification, i3);
                        break;
                    }
                } else {
                    pd1.a(systemForegroundService, i2, notification, i3);
                    break;
                }
        }
    }

    public yp(zp zpVar, int i, int i2, Bundle bundle) {
        this.t = zpVar;
        this.q = i;
        this.r = i2;
        this.s = bundle;
    }
}
