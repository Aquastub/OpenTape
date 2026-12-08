package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.owner.tapee.Controls.AmountHintView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bi1 {
    public static final ai1[] i = {new ai1("Filter options", R.id.filter_options, 2, "Tap to customize your filter."), new ai1("Zoom", R.id.zoom_pill, 3, "Hold T to zoom in. Hold W to zoom out."), new ai1("Record", R.id.record, 2, "Tap to record. Tap again to stop."), new ai1("Video or photo", R.id.modes, 2, "Tap to switch between video and photo mode."), new ai1("Import", R.id.gallery, 3, "Use filters on your own videos and photos."), new ai1("Settings", R.id.config, 3, "Tap to open more options.")};
    public static final int j = 8;
    public final MainActivity a;
    public final kn0 b;
    public boolean c = false;
    public int d = -1;
    public boolean e;
    public boolean f;
    public boolean g;
    public ii1 h;

    public bi1(MainActivity mainActivity, kn0 kn0Var) {
        this.a = mainActivity;
        this.b = kn0Var;
    }

    public final void a(boolean z) {
        if (this.g) {
            return;
        }
        if (z) {
            TapeeApp.u.b(null, "tutorial_complete");
        }
        int i2 = 1;
        this.g = true;
        this.e = false;
        ii1 ii1Var = this.h;
        if (ii1Var != null) {
            ii1Var.P = null;
            ii1Var.R = null;
            ci1 ci1Var = new ci1(ii1Var, i2);
            if (ii1Var.O && ii1Var.isAttachedToWindow()) {
                ii1Var.w.animate().cancel();
                ii1Var.v.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(300L).start();
                ii1Var.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(300L).withEndAction(ci1Var).start();
            } else {
                ii1Var.u.postDelayed(ci1Var, 300L);
            }
            this.h = null;
        }
        MainActivity mainActivity = this.b.a;
        byte[] bArr = MainActivity.U1;
        if (mainActivity.isFinishing() || mainActivity.isDestroyed() || !mainActivity.G0.c) {
            return;
        }
        mainActivity.C(false);
        ((SharedPreferences) TapeeApp.v.q).edit().putBoolean("firstStart", true).apply();
        bi1 bi1Var = mainActivity.G0;
        bi1Var.d = -1;
        bi1Var.c = false;
        bi1Var.e = false;
        bi1Var.f = false;
        bi1Var.g = false;
        if (!mainActivity.I0) {
            mainActivity.g();
        }
        mainActivity.q();
        mainActivity.v0.a();
        String[] strArr = j20.a;
        int indexOf = Arrays.asList(strArr).indexOf("boostr");
        int i3 = indexOf >= 0 ? indexOf : 0;
        if (mainActivity.b1 == null && mainActivity.c1 == null) {
            mainActivity.U0 = i3;
            mainActivity.V0 = strArr[i3];
            ((SharedPreferences) TapeeApp.v.q).edit().putInt("last_filter", i3).apply();
            y10 y10Var = mainActivity.v0;
            int i4 = y10Var.h;
            if (i3 != i4) {
                y10Var.h = i3;
                y10Var.notifyItemChanged(i4);
                y10Var.notifyItemChanged(i3);
            }
        } else {
            mainActivity.l(i3);
        }
        if (mainActivity.s0 || mainActivity.I0) {
            return;
        }
        mainActivity.z0();
    }

    public final boolean b() {
        return this.c && this.f && !this.g;
    }

    public final void c() {
        boolean z = this.e;
        this.e = false;
        if (z) {
            MainActivity mainActivity = this.b.a;
            mainActivity.r1.removeCallbacks(mainActivity.X);
            mainActivity.W = false;
            mainActivity.r0();
            AmountHintView amountHintView = mainActivity.U;
            if (amountHintView != null && amountHintView.getVisibility() == 0) {
                mainActivity.U.animate().cancel();
                mainActivity.U.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(200L).withEndAction(new fn0(mainActivity, 5));
            }
        }
        View findViewById = this.a.findViewById(R.id.filter_button);
        if (findViewById == null || findViewById.getVisibility() != 0 || findViewById.getWidth() <= 0) {
            a(true);
            return;
        }
        this.d = 7;
        this.f = true;
        ii1 ii1Var = this.h;
        StringBuilder sb = new StringBuilder();
        int i2 = j;
        sb.append(i2);
        sb.append(" of ");
        sb.append(i2);
        String sb2 = sb.toString();
        ii1Var.R = findViewById;
        ii1Var.D = true;
        ii1Var.E = SystemClock.uptimeMillis();
        ii1Var.g(findViewById, 2, "Filters", "Tap to see all filters.", sb2);
    }

    public final void d() {
        MainActivity mainActivity = this.a;
        View findViewById = mainActivity.findViewById(R.id.camera_container);
        View findViewById2 = mainActivity.findViewById(R.id.render_view2);
        if (findViewById == null || findViewById2 == null || findViewById2.getWidth() == 0) {
            c();
            return;
        }
        this.d = 6;
        this.e = true;
        ii1 ii1Var = this.h;
        ii1Var.R = findViewById2;
        ii1Var.D = false;
        ii1Var.d();
        ii1Var.f(findViewById);
        ii1Var.S = 4;
        ii1Var.C = true;
        ii1Var.B.setText("Swipe up and down");
        View view = ii1Var.A;
        view.setContentDescription("Swipe up and down");
        View view2 = ii1Var.w;
        view2.animate().cancel();
        view2.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        view2.setVisibility(8);
        view.setVisibility(0);
        ii1Var.e(view);
        MainActivity mainActivity2 = this.b.a;
        byte[] bArr = MainActivity.U1;
        mainActivity2.g0(0L);
    }

    public final void e(int i2) {
        if (this.c) {
            MainActivity mainActivity = this.a;
            if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                return;
            }
            while (i2 < 6) {
                ai1[] ai1VarArr = i;
                View findViewById = mainActivity.findViewById(ai1VarArr[i2].a);
                if (findViewById != null && findViewById.getVisibility() == 0 && findViewById.getWidth() > 0) {
                    this.d = i2;
                    ai1 ai1Var = ai1VarArr[i2];
                    ii1 ii1Var = this.h;
                    int i3 = ai1Var.b;
                    String str = ai1Var.c;
                    String str2 = ai1Var.d;
                    String str3 = (i2 + 1) + " of " + j;
                    ii1Var.R = null;
                    ii1Var.D = false;
                    ii1Var.g(findViewById, i3, str, str2, str3);
                    return;
                }
                i2++;
            }
            d();
        }
    }

    public final void f() {
        if (!this.c || this.g) {
            return;
        }
        int i2 = this.d + 1;
        Bundle bundle = new Bundle();
        bundle.putInt("step", i2);
        TapeeApp.u.b(bundle, "tutorial_skipped");
        if (this.f) {
            a(false);
        } else if (this.e) {
            c();
        } else {
            d();
        }
    }

    public final void g(final View view, int i2, int i3, final long j2) {
        if (this.c) {
            MainActivity mainActivity = this.a;
            if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                return;
            }
            final int width = view.getWidth();
            final int height = view.getHeight();
            if ((width <= 0 || height <= 0 || width != i2 || height != i3 || !mainActivity.hasWindowFocus() || view.isLayoutRequested()) && j2 < 3000) {
                view.postDelayed(new Runnable() { // from class: zh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        bi1.this.g(view, width, height, j2 + 150);
                    }
                }, 150L);
                return;
            }
            TapeeApp.u.b(null, "tutorial_start");
            ii1 ii1Var = new ii1(mainActivity, (ViewGroup) mainActivity.findViewById(R.id.main_root));
            this.h = ii1Var;
            ii1Var.setElevation(mainActivity.getResources().getDisplayMetrics().density * 60.0f);
            this.h.setListener(new u70(this, 21));
            ((ViewGroup) mainActivity.findViewById(android.R.id.content)).addView(this.h, new ViewGroup.LayoutParams(-1, -1));
            this.h.post(new df1(this, 2));
        }
    }
}
