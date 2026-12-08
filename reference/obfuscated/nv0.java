package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nv0 {
    public final mv0 a;
    public final View b;
    public final int c;
    public final int d;
    public FrameLayout e;
    public Runnable f;
    public boolean g;

    public nv0(mv0 mv0Var, View view, int i, int i2) {
        this.a = mv0Var;
        this.b = view;
        this.c = i;
        this.d = i2;
    }

    public static mv0 c(Context context) {
        for (Object obj = context; obj instanceof ContextWrapper; obj = ((ContextWrapper) obj).getBaseContext()) {
            if (obj instanceof mv0) {
                return (mv0) obj;
            }
            if (obj instanceof Activity) {
                return null;
            }
        }
        return null;
    }

    public static ContextThemeWrapper d(Activity activity, mv0 mv0Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(activity, R.style.dialogTheme);
        if (((MainActivity) mv0Var).L == 1) {
            Configuration configuration = new Configuration(activity.getResources().getConfiguration());
            configuration.orientation = 1;
            int i = configuration.screenWidthDp;
            configuration.screenWidthDp = configuration.screenHeightDp;
            configuration.screenHeightDp = i;
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
        return contextThemeWrapper;
    }

    public static int e(ContextThemeWrapper contextThemeWrapper) {
        DisplayMetrics displayMetrics = contextThemeWrapper.getResources().getDisplayMetrics();
        return Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static nv0 g(mv0 mv0Var) {
        ViewGroup viewGroup = (ViewGroup) ((MainActivity) mv0Var).findViewById(R.id.dialog_layer);
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            Object tag = viewGroup.getChildAt(childCount).getTag();
            if (tag instanceof nv0) {
                nv0 nv0Var = (nv0) tag;
                if (nv0Var.e != null && !nv0Var.g) {
                    return nv0Var;
                }
            }
        }
        return null;
    }

    public static int h(ContextThemeWrapper contextThemeWrapper, int i, int i2) {
        return Math.min(Math.round(i * contextThemeWrapper.getResources().getDisplayMetrics().density), Math.round(i2 * 0.92f));
    }

    public final void a() {
        FrameLayout frameLayout;
        if (this.g || (frameLayout = this.e) == null) {
            return;
        }
        this.g = true;
        frameLayout.setOnClickListener(null);
        frameLayout.setClickable(false);
        frameLayout.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(93L).withEndAction(new jv0(frameLayout, 0));
        Runnable runnable = this.f;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final int b(ViewGroup viewGroup, int i) {
        int height = ((MainActivity) this.a).L == 1 ? viewGroup.getHeight() : viewGroup.getWidth();
        return height <= 0 ? i : Math.min(i, height - (Math.round(viewGroup.getResources().getDisplayMetrics().density * 16.0f) * 2));
    }

    public final void f() {
        mv0 mv0Var = this.a;
        ViewGroup viewGroup = (ViewGroup) ((MainActivity) mv0Var).findViewById(R.id.dialog_layer);
        Context context = viewGroup.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setBackgroundColor(-268435456);
        this.e.setTag(this);
        this.e.setOnClickListener(new iq(this, 5));
        View view = this.b;
        view.setClickable(true);
        int round = Math.round(context.getResources().getDisplayMetrics().density * 16.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b(viewGroup, ((MainActivity) mv0Var).L == 1 ? this.d : this.c), -2, 17);
        layoutParams.topMargin = round;
        layoutParams.bottomMargin = round;
        this.e.addView(view, layoutParams);
        viewGroup.addView(this.e, new FrameLayout.LayoutParams(-1, -1));
        this.e.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.e.animate().alpha(1.0f).setDuration(140L);
        view.setScaleX(0.96f);
        view.setScaleY(0.96f);
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L);
    }
}
