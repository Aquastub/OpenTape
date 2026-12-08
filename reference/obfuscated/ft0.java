package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.owner.tapee.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ft0 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public int i;
    public gt0 k;
    public CharSequence l;
    public Bundle n;
    public String o;
    public final boolean p;
    public final Notification q;
    public final ArrayList r;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final boolean j = true;
    public boolean m = false;

    public ft0(Context context, String str) {
        Notification notification = new Notification();
        this.q = notification;
        this.a = context;
        this.o = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.i = 0;
        this.r = new ArrayList();
        this.p = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Notification a() {
        Bundle bundle;
        int i;
        ArrayList arrayList;
        int i2;
        y4 y4Var = new y4();
        y4Var.s = new Bundle();
        y4Var.r = this;
        Context context = this.a;
        y4Var.p = context;
        if (Build.VERSION.SDK_INT >= 26) {
            y4Var.q = u6.a(context, this.o);
        } else {
            y4Var.q = new Notification.Builder(context);
        }
        Notification.Builder builder = (Notification.Builder) y4Var.q;
        Notification notification = this.q;
        Context context2 = null;
        int i3 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        Notification.Builder builder2 = (Notification.Builder) y4Var.q;
        IconCompat iconCompat = this.h;
        builder2.setLargeIcon(iconCompat == null ? null : iconCompat.f(context));
        ((Notification.Builder) y4Var.q).setSubText(this.l).setUsesChronometer(false).setPriority(this.i);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            bt0 bt0Var = (bt0) obj;
            if (bt0Var.b == null && (i2 = bt0Var.e) != 0) {
                bt0Var.b = IconCompat.b(i2);
            }
            IconCompat iconCompat2 = bt0Var.b;
            boolean z = bt0Var.c;
            Bundle bundle2 = bt0Var.a;
            Notification.Action.Builder builder3 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.f(context2) : context2, bt0Var.f, bt0Var.g);
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            bundle3.putBoolean("android.support.allowGeneratedReplies", z);
            builder3.setAllowGeneratedReplies(z);
            bundle3.putInt("android.support.action.semanticAction", 0);
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 28) {
                g9.q(builder3);
            }
            if (i5 >= 29) {
                v9.l(builder3);
            }
            if (i5 >= 31) {
                ht0.a(builder3);
            }
            if (i5 >= 37) {
                it0.a(builder3);
                it0.b(builder3);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", bt0Var.d);
            builder3.addExtras(bundle3);
            ((Notification.Builder) y4Var.q).addAction(builder3.build());
            context2 = null;
        }
        Bundle bundle4 = this.n;
        if (bundle4 != null) {
            ((Bundle) y4Var.s).putAll(bundle4);
        }
        ((Notification.Builder) y4Var.q).setShowWhen(this.j);
        ((Notification.Builder) y4Var.q).setLocalOnly(this.m);
        ((Notification.Builder) y4Var.q).setGroup(null);
        ((Notification.Builder) y4Var.q).setSortKey(null);
        ((Notification.Builder) y4Var.q).setGroupSummary(false);
        ((Notification.Builder) y4Var.q).setCategory(null);
        ((Notification.Builder) y4Var.q).setColor(0);
        ((Notification.Builder) y4Var.q).setVisibility(0);
        ((Notification.Builder) y4Var.q).setPublicVersion(null);
        ((Notification.Builder) y4Var.q).setSound(notification.sound, notification.audioAttributes);
        int i6 = Build.VERSION.SDK_INT;
        ArrayList arrayList3 = this.r;
        ArrayList arrayList4 = this.c;
        if (i6 < 28) {
            if (arrayList4 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList4.size());
                Iterator it = arrayList4.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    te0.y();
                    throw null;
                }
            }
            if (arrayList != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList;
                } else {
                    ma maVar = new ma(arrayList3.size() + arrayList.size());
                    maVar.addAll(arrayList);
                    maVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(maVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList3.get(i7);
                i7++;
                ((Notification.Builder) y4Var.q).addPerson((String) obj2);
            }
        }
        ArrayList arrayList5 = this.d;
        if (arrayList5.size() > 0) {
            if (this.n == null) {
                this.n = new Bundle();
            }
            Bundle bundle5 = this.n.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList5.size()) {
                String num = Integer.toString(i8);
                bt0 bt0Var2 = (bt0) arrayList5.get(i8);
                Bundle bundle8 = new Bundle();
                if (bt0Var2.b == null && (i = bt0Var2.e) != 0) {
                    bt0Var2.b = IconCompat.b(i);
                }
                IconCompat iconCompat3 = bt0Var2.b;
                Bundle bundle9 = bt0Var2.a;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.c() : i3);
                bundle8.putCharSequence("title", bt0Var2.f);
                bundle8.putParcelable("actionIntent", bt0Var2.g);
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", bt0Var2.c);
                bundle8.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", bt0Var2.d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i8++;
                i3 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.n == null) {
                this.n = new Bundle();
            }
            this.n.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) y4Var.s).putBundle("android.car.EXTENSIONS", bundle6);
        }
        ((Notification.Builder) y4Var.q).setExtras(this.n);
        ((Notification.Builder) y4Var.q).setRemoteInputHistory(null);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            u6.k((Notification.Builder) y4Var.q);
            u6.q((Notification.Builder) y4Var.q);
            u6.r((Notification.Builder) y4Var.q);
            u6.s((Notification.Builder) y4Var.q);
            u6.m((Notification.Builder) y4Var.q);
            if (!TextUtils.isEmpty(this.o)) {
                ((Notification.Builder) y4Var.q).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i9 >= 28) {
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                it2.next().getClass();
                te0.y();
                throw null;
            }
        }
        if (i9 >= 29) {
            v9.j((Notification.Builder) y4Var.q, this.p);
            v9.k((Notification.Builder) y4Var.q);
        }
        if (i9 >= 36) {
            j1.f((Notification.Builder) y4Var.q);
        }
        ft0 ft0Var = (ft0) y4Var.r;
        gt0 gt0Var = ft0Var.k;
        if (gt0Var != null) {
            gt0Var.a(y4Var);
        }
        int i10 = Build.VERSION.SDK_INT;
        Notification.Builder builder4 = (Notification.Builder) y4Var.q;
        Notification build = i10 >= 26 ? builder4.build() : builder4.build();
        if (gt0Var != null) {
            ft0Var.k.getClass();
        }
        if (gt0Var != null && (bundle = build.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", gt0Var.b());
        }
        return build;
    }

    public final void c(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 27) {
            Resources resources = this.a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
            }
        }
        PorterDuff.Mode mode = IconCompat.k;
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.b = bitmap;
        this.h = iconCompat;
    }

    public final void d(gt0 gt0Var) {
        if (this.k != gt0Var) {
            this.k = gt0Var;
            if (((ft0) gt0Var.a) != this) {
                gt0Var.a = this;
                d(gt0Var);
            }
        }
    }
}
