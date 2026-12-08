package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class dt0 extends gt0 {
    public IconCompat b;
    public IconCompat c;
    public boolean d;

    @Override // defpackage.gt0
    public final void a(y4 y4Var) {
        Bitmap a;
        Notification.Builder builder = (Notification.Builder) y4Var.q;
        Context context = (Context) y4Var.p;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(null);
        IconCompat iconCompat = this.b;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                ct0.a(bigContentTitle, iconCompat.f(context));
            } else if (iconCompat.d() == 1) {
                IconCompat iconCompat2 = this.b;
                int i = iconCompat2.a;
                if (i == -1) {
                    Object obj = iconCompat2.b;
                    a = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i == 1) {
                    a = (Bitmap) iconCompat2.b;
                } else {
                    if (i != 5) {
                        b20.g(iconCompat2, "called getBitmap() on ");
                        return;
                    }
                    a = IconCompat.a((Bitmap) iconCompat2.b, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(a);
            }
        }
        if (this.d) {
            IconCompat iconCompat3 = this.c;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(iconCompat3.f(context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            ct0.c(bigContentTitle, false);
            ct0.b(bigContentTitle, null);
        }
    }

    @Override // defpackage.gt0
    public final String b() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
