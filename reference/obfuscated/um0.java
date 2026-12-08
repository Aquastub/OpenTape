package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.View;
import android.widget.ImageView;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um0 implements Runnable {
    public final /* synthetic */ int p = 2;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ um0(wm0 wm0Var, int i, String str, Bitmap bitmap) {
        this.s = wm0Var;
        this.q = i;
        this.t = str;
        this.r = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.p) {
            case 0:
                wm0 wm0Var = (wm0) this.s;
                int i2 = this.q;
                String str = (String) this.t;
                Bitmap bitmap = (Bitmap) this.r;
                if (i2 != wm0Var.j) {
                    return;
                }
                wm0Var.d.put(str, bitmap);
                rm0 rm0Var = (rm0) wm0Var.b.a.e;
                rm0Var.getClass();
                while (true) {
                    n8[] n8VarArr = xm0.m;
                    if (i >= 30) {
                        return;
                    }
                    if (((String) n8VarArr[i].q).equals(str)) {
                        rm0Var.notifyItemChanged(i);
                        return;
                    }
                    i++;
                }
            case 1:
                xo0 xo0Var = (xo0) this.s;
                int i3 = this.q;
                Bitmap bitmap2 = (Bitmap) this.r;
                View view = (View) this.t;
                View view2 = xo0Var.b;
                ImageView imageView = xo0Var.d;
                if (i3 != xo0Var.k) {
                    return;
                }
                int[] b = xo0Var.b(bitmap2);
                int i4 = b[0];
                int i5 = b[1];
                imageView.setImageBitmap(bitmap2);
                imageView.setVisibility(0);
                if (!xo0Var.j) {
                    int max = Math.max(i4, i5);
                    String str2 = xo0Var.h;
                    if (str2 != null) {
                        xo0Var.a.f0(new mk(xo0Var, str2, max, 6));
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                view.getGlobalVisibleRect(rect);
                view2.getGlobalVisibleRect(rect2);
                float[] fArr = {rect.exactCenterX() - rect2.exactCenterX(), rect.exactCenterY() - rect2.exactCenterY()};
                Matrix matrix = new Matrix();
                matrix.setRotate(-view2.getRotation());
                matrix.mapVectors(fArr);
                float max2 = Math.max(0.05f, view.getWidth() / i4);
                float f = fArr[0];
                float f2 = fArr[1];
                View[] viewArr = {xo0Var.c, imageView};
                while (i < 2) {
                    View view3 = viewArr[i];
                    view3.setScaleX(max2);
                    view3.setScaleY(max2);
                    view3.setTranslationX(f);
                    view3.setTranslationY(f2);
                    view3.animate().scaleX(1.0f).scaleY(1.0f).translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(220L).start();
                    i++;
                }
                view2.animate().alpha(1.0f).setDuration(220L).start();
                if (!xo0Var.j || xo0Var.f == null) {
                    return;
                }
                xo0Var.e();
                return;
            default:
                final Uploader uploader = (Uploader) this.s;
                final TransportContext transportContext = (TransportContext) this.t;
                final int i6 = this.q;
                Runnable runnable = (Runnable) this.r;
                SynchronizationGuard synchronizationGuard = uploader.f;
                try {
                    try {
                        EventStore eventStore = uploader.c;
                        Objects.requireNonNull(eventStore);
                        synchronizationGuard.i(new n4(eventStore, 22));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) uploader.a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            synchronizationGuard.i(new SynchronizationGuard.CriticalSection() { // from class: vk1
                                @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                                public final Object h() {
                                    Uploader.this.d.a(transportContext, i6 + 1);
                                    return null;
                                }
                            });
                        } else {
                            uploader.a(transportContext, i6);
                        }
                    } catch (SynchronizationException unused) {
                        uploader.d.a(transportContext, i6 + 1);
                    }
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    runnable.run();
                    throw th;
                }
        }
    }

    public /* synthetic */ um0(xo0 xo0Var, int i, Bitmap bitmap, View view) {
        this.s = xo0Var;
        this.q = i;
        this.r = bitmap;
        this.t = view;
    }

    public /* synthetic */ um0(Uploader uploader, TransportContext transportContext, int i, Runnable runnable) {
        this.s = uploader;
        this.t = transportContext;
        this.q = i;
        this.r = runnable;
    }
}
