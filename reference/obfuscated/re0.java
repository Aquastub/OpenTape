package defpackage;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class re0 {
    public static /* synthetic */ NotificationChannel d() {
        return new NotificationChannel(SuperwallPaywallActivity.NOTIFICATION_CHANNEL_ID, "Trial Reminder Notifications", 3);
    }

    public static /* synthetic */ AudioFocusRequest.Builder h() {
        return new AudioFocusRequest.Builder(1);
    }
}
