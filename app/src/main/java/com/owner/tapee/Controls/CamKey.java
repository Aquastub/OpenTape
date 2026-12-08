package com.owner.tapee.Controls;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import defpackage.e31;
import defpackage.mi;
import defpackage.rz0;
import defpackage.us1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class CamKey extends LinearLayout {
    public final TextView p;
    public final FrameLayout q;
    public final FrameLayout r;
    public final ImageView s;
    public mi t;
    public int u;
    public boolean v;
    public boolean w;

    public CamKey(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str;
        int i;
        this.u = -1;
        setOrientation(1);
        setGravity(17);
        setClickable(true);
        setFocusable(true);
        boolean z = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz0.a);
            str = obtainStyledAttributes.getString(2);
            i = obtainStyledAttributes.getResourceId(1, 0);
            z = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        } else {
            str = null;
            i = 0;
        }
        this.t = z ? us1.r : null;
        TextView c = c(context);
        this.p = c;
        c.setText(str);
        if (z) {
            c.setTextColor(-2391821);
        }
        addView(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.q = frameLayout;
        frameLayout.setBackground(us1.P(context, e(14)));
        int e = e(3);
        frameLayout.setPadding(e, e, e, e);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImportantForAccessibility(2);
        if (i != 0) {
            imageView.setImageResource(i);
        }
        frameLayout2.addView(imageView, new FrameLayout.LayoutParams(e(24), e(24), 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout, new LinearLayout.LayoutParams(e(55), e(46)));
        a();
        b();
    }

    public static TextView c(Context context) {
        TextView textView = new TextView(context);
        textView.setTextSize(0, d(context, 11.0f));
        textView.setTypeface(e31.a(context, R.font.figtree_w700));
        textView.setLetterSpacing(0.08f);
        textView.setTextColor(-1381648);
        float f = context.getResources().getDisplayMetrics().density;
        textView.setShadowLayer(0.5f * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, -16777216);
        textView.setIncludeFontPadding(false);
        textView.setImportantForAccessibility(2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = Math.round(context.getResources().getDisplayMetrics().density * 3.0f);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    public static float d(Context context, float f) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return Math.min(TypedValue.applyDimension(2, f, displayMetrics), f * 1.15f * displayMetrics.density);
    }

    public final void a() {
        TextView textView = this.p;
        textView.setVisibility((!(textView.getText() != null && textView.getText().length() > 0) || this.w) ? 8 : 0);
    }

    public final void b() {
        mi miVar;
        Context context = getContext();
        if (this.v) {
            miVar = us1.q;
        } else {
            miVar = this.t;
            if (miVar == null) {
                miVar = us1.p;
            }
        }
        this.r.setBackground(us1.S(context, miVar, e(11)));
        this.s.setImageTintList(ColorStateList.valueOf(this.v ? -15461354 : this.t != null ? this.u : -1));
    }

    public final int e(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public void setCompact(boolean z) {
        if (this.w == z) {
            return;
        }
        this.w = z;
        FrameLayout frameLayout = this.q;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams.width = e((z ? 41 : 49) + 6);
        layoutParams.height = e(46);
        frameLayout.setLayoutParams(layoutParams);
        int i = z ? 22 : 24;
        this.s.setLayoutParams(new FrameLayout.LayoutParams(e(i), e(i), 17));
        a();
    }

    public void setIcon(int i) {
        this.s.setImageResource(i);
    }

    public void setLabel(CharSequence charSequence) {
        this.p.setText(charSequence);
        a();
    }

    public void setOn(boolean z) {
        if (this.v == z) {
            return;
        }
        this.v = z;
        b();
    }
}
