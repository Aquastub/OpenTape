package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Premium.ProCtaButton;
import com.owner.tapee.R;
import com.sun.jna.Function;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class o00 {
    public zo0 A;
    public boolean B;
    public String C;
    public boolean D;
    public final Rect E;
    public final MainActivity a;
    public final xo0 b;
    public final View c;
    public final View d;
    public final ProgressBar e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final View j;
    public final View k;
    public final View l;
    public final View m;
    public final View n;
    public final ImageView o;
    public final ProCtaButton p;
    public final TextView q;
    public final LinearLayout r;
    public List s = Collections.EMPTY_LIST;
    public boolean t;
    public String u;
    public Runnable v;
    public final m00 w;
    public final ColorDrawable x;
    public ObjectAnimator y;
    public Bitmap z;

    public o00(MainActivity mainActivity, xo0 xo0Var) {
        ColorDrawable colorDrawable = new ColorDrawable(-268435456);
        this.x = colorDrawable;
        this.E = new Rect();
        this.a = mainActivity;
        this.b = xo0Var;
        View findViewById = mainActivity.findViewById(R.id.processing);
        this.c = findViewById;
        this.d = mainActivity.findViewById(R.id.processing_card);
        this.e = (ProgressBar) mainActivity.findViewById(R.id.progressBar);
        this.f = (ImageView) mainActivity.findViewById(R.id.processing_result_icon);
        this.g = (TextView) mainActivity.findViewById(R.id.processing_result_text);
        this.h = (TextView) mainActivity.findViewById(R.id.processing_location);
        this.i = (TextView) mainActivity.findViewById(R.id.processing_meta);
        View findViewById2 = mainActivity.findViewById(R.id.processing_thumb_box);
        this.j = findViewById2;
        ImageView imageView = (ImageView) mainActivity.findViewById(R.id.processing_thumb);
        this.o = imageView;
        this.k = mainActivity.findViewById(R.id.processing_thumb_play);
        View findViewById3 = mainActivity.findViewById(R.id.processing_close);
        this.l = findViewById3;
        kr1.t(findViewById3);
        this.m = mainActivity.findViewById(R.id.processing_upsell);
        this.n = mainActivity.findViewById(R.id.processing_upsell_divider);
        ProCtaButton proCtaButton = (ProCtaButton) mainActivity.findViewById(R.id.processing_remove_watermark);
        this.p = proCtaButton;
        proCtaButton.m(0.85f);
        int[] g = ProCtaButton.g(mainActivity, 0.85f);
        ViewGroup.LayoutParams layoutParams = proCtaButton.getLayoutParams();
        final int i = 0;
        layoutParams.width = g[0];
        final int i2 = 1;
        layoutParams.height = g[1];
        proCtaButton.setLayoutParams(layoutParams);
        this.q = (TextView) mainActivity.findViewById(R.id.processing_pro_reason);
        this.r = (LinearLayout) mainActivity.findViewById(R.id.processing_pro_tools);
        this.w = new m00(this, 1);
        colorDrawable.setAlpha(0);
        findViewById.setBackground(colorDrawable);
        imageView.setClipToOutline(true);
        findViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: n00
            public final /* synthetic */ o00 q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                o00 o00Var = this.q;
                switch (i3) {
                    case 0:
                        String str = o00Var.C;
                        if (str != null) {
                            xo0 xo0Var2 = o00Var.b;
                            Bitmap bitmap = o00Var.z;
                            boolean z = o00Var.B;
                            View view2 = o00Var.j;
                            View view3 = xo0Var2.b;
                            if (!xo0Var2.c() && bitmap != null) {
                                xo0Var2.h = str;
                                xo0Var2.i = bitmap;
                                xo0Var2.j = z;
                                xo0Var2.c.setVisibility(z ? 0 : 8);
                                xo0Var2.g = System.currentTimeMillis();
                                xo0Var2.a.h0(true);
                                view3.setVisibility(0);
                                view3.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                int i4 = xo0Var2.k + 1;
                                xo0Var2.k = i4;
                                view3.post(new um0(xo0Var2, i4, bitmap, view2));
                                break;
                            }
                        }
                        break;
                    default:
                        o00Var.a(true);
                        break;
                }
            }
        });
        findViewById3.setOnClickListener(new View.OnClickListener(this) { // from class: n00
            public final /* synthetic */ o00 q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                o00 o00Var = this.q;
                switch (i3) {
                    case 0:
                        String str = o00Var.C;
                        if (str != null) {
                            xo0 xo0Var2 = o00Var.b;
                            Bitmap bitmap = o00Var.z;
                            boolean z = o00Var.B;
                            View view2 = o00Var.j;
                            View view3 = xo0Var2.b;
                            if (!xo0Var2.c() && bitmap != null) {
                                xo0Var2.h = str;
                                xo0Var2.i = bitmap;
                                xo0Var2.j = z;
                                xo0Var2.c.setVisibility(z ? 0 : 8);
                                xo0Var2.g = System.currentTimeMillis();
                                xo0Var2.a.h0(true);
                                view3.setVisibility(0);
                                view3.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                int i4 = xo0Var2.k + 1;
                                xo0Var2.k = i4;
                                view3.post(new um0(xo0Var2, i4, bitmap, view2));
                                break;
                            }
                        }
                        break;
                    default:
                        o00Var.a(true);
                        break;
                }
            }
        });
        proCtaButton.setOnClickListener(new hq(i2, this, mainActivity));
    }

    public final void a(boolean z) {
        m00 m00Var = this.w;
        View view = this.c;
        view.removeCallbacks(m00Var);
        view.animate().cancel();
        int i = 0;
        this.D = false;
        view.setClickable(false);
        xo0 xo0Var = this.b;
        xo0Var.a();
        xo0Var.d.setImageDrawable(null);
        xo0Var.i = null;
        xo0Var.h = null;
        xo0Var.k++;
        this.z = null;
        this.A = null;
        String str = this.C;
        this.C = null;
        if (str != null) {
            this.a.f0(new l00(str, i));
        }
        if (z && view.getVisibility() == 0) {
            view.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(130L).withEndAction(new m00(this, 0)).start();
        } else {
            c();
        }
    }

    public final void b() {
        int i = 0;
        while (true) {
            LinearLayout linearLayout = this.r;
            if (i >= linearLayout.getChildCount()) {
                ProCtaButton proCtaButton = this.p;
                proCtaButton.animate().cancel();
                proCtaButton.setAlpha(1.0f);
                proCtaButton.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                proCtaButton.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                return;
            }
            View childAt = linearLayout.getChildAt(i);
            childAt.animate().cancel();
            childAt.setAlpha(1.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i++;
        }
    }

    public final void c() {
        View view = this.c;
        view.setVisibility(8);
        view.setAlpha(1.0f);
        d(false);
        View view2 = this.d;
        view2.animate().cancel();
        view2.setAlpha(1.0f);
        view2.setScaleX(1.0f);
        view2.setScaleY(1.0f);
        this.o.setImageDrawable(null);
        this.j.setVisibility(8);
        b();
    }

    public final void d(boolean z) {
        ObjectAnimator objectAnimator = this.y;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.y = null;
        }
        this.c.setClickable(z);
        ColorDrawable colorDrawable = this.x;
        if (!z) {
            colorDrawable.setAlpha(0);
            return;
        }
        ObjectAnimator duration = ObjectAnimator.ofInt(colorDrawable, "alpha", colorDrawable.getAlpha(), Function.USE_VARARGS).setDuration(180L);
        this.y = duration;
        duration.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(boolean r28) {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o00.e(boolean):void");
    }
}
