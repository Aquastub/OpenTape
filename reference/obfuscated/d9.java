package defpackage;

import android.app.Notification;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.TextView;
import androidx.work.impl.foreground.SystemForegroundService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d9 implements Runnable {
    public final /* synthetic */ int p;
    public final int q;
    public final Object r;
    public final Object s;

    public /* synthetic */ d9(Object obj, int i, Parcelable parcelable, int i2) {
        this.p = i2;
        this.s = obj;
        this.q = i;
        this.r = parcelable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Object obj = this.r;
        int i2 = this.q;
        Object obj2 = this.s;
        switch (i) {
            case 0:
                i9.d((TextView) obj, (Typeface) obj2, i2);
                break;
            case 1:
                ((zp) obj2).q.e(i2, (Bundle) obj);
                break;
            case 2:
                ((ld1) obj).b(i2, (Intent) obj2);
                break;
            default:
                ((SystemForegroundService) obj2).t.notify(i2, (Notification) obj);
                break;
        }
    }

    public /* synthetic */ d9(Object obj, Object obj2, int i, int i2) {
        this.p = i2;
        this.r = obj;
        this.s = obj2;
        this.q = i;
    }
}
