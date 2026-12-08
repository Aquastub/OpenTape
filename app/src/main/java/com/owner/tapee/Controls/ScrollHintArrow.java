package com.owner.tapee.Controls;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import com.owner.tapee.Controls.ScrollHintArrow;
import com.unity3d.services.UnityAdsConstants;
import defpackage.wb;
import defpackage.x51;
import defpackage.y51;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ScrollHintArrow extends View {
    public static final /* synthetic */ int x = 0;
    public final float p;
    public final Paint q;
    public final Path r;
    public boolean s;
    public float t;
    public ValueAnimator u;
    public final x51 v;
    public final y51 w;

    /* JADX WARN: Type inference failed for: r3v3, types: [x51] */
    /* JADX WARN: Type inference failed for: r3v4, types: [y51] */
    public ScrollHintArrow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.q = paint;
        this.r = new Path();
        this.v = new ViewTreeObserver.OnScrollChangedListener() { // from class: x51
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                int i = ScrollHintArrow.x;
                ScrollHintArrow.this.a();
            }
        };
        this.w = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: y51
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i = ScrollHintArrow.x;
                ScrollHintArrow.this.a();
            }
        };
        float f = getResources().getDisplayMetrics().density;
        this.p = f;
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f * 2.2f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(-854792);
        setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final void a() {
        ViewParent parent = getParent();
        boolean z = false;
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int i = 0;
            while (true) {
                if (i < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != this && childAt.getVisibility() == 0 && childAt.canScrollVertically(1)) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        if (z == this.s) {
            return;
        }
        this.s = z;
        animate().cancel();
        animate().alpha(z ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(160L).start();
        b();
    }

    public final void b() {
        if (!this.s || !isAttachedToWindow() || !isShown() || Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ValueAnimator valueAnimator = this.u;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.u = null;
            }
            if (this.t != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                invalidate();
                return;
            }
            return;
        }
        if (this.u != null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        this.u = ofFloat;
        ofFloat.setDuration(1600L);
        this.u.setRepeatCount(-1);
        this.u.setInterpolator(new LinearInterpolator());
        this.u.addUpdateListener(new wb(this, 4));
        this.u.start();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnScrollChangedListener(this.v);
        viewTreeObserver.addOnGlobalLayoutListener(this.w);
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.removeOnScrollChangedListener(this.v);
        viewTreeObserver.removeOnGlobalLayoutListener(this.w);
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u = null;
        }
        if (this.t != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            invalidate();
        }
        animate().cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.p;
        float f2 = 3.2f * f;
        float f3 = 5.6f * f;
        float width = getWidth() / 2.0f;
        float height = (getHeight() / 2.0f) - ((f * 3.0f) / 2.0f);
        float f4 = this.t;
        float cos = (f * 3.0f * ((float) (0.5d - (Math.cos((f4 < 0.28f ? f4 / 0.28f : f4 < 0.55f ? 1.0f - ((f4 - 0.28f) / 0.27f) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * 3.141592653589793d) * 0.5d)))) + height;
        Path path = this.r;
        path.reset();
        float f5 = cos - (0.7f * f2);
        path.moveTo(width - f3, f5);
        path.lineTo(width, cos + f2);
        path.lineTo(width + f3, f5);
        canvas.drawPath(path, this.q);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        b();
    }
}
