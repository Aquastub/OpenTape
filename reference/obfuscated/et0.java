package defpackage;

import android.app.Notification;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class et0 extends gt0 {
    public CharSequence b;

    @Override // defpackage.gt0
    public final void a(y4 y4Var) {
        new Notification.BigTextStyle((Notification.Builder) y4Var.q).setBigContentTitle(null).bigText(this.b);
    }

    @Override // defpackage.gt0
    public final String b() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
