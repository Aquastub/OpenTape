package com.owner.tapee.Controls;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import defpackage.fo;
import defpackage.fv0;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class OptionsTab extends View {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public float D;
    public float E;
    public ValueAnimator F;
    public ValueAnimator G;
    public final float p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Path x;
    public final RectF y;
    public final Drawable z;

    public OptionsTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.q = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        Paint paint3 = new Paint(1);
        this.s = paint3;
        Paint paint4 = new Paint(1);
        this.t = paint4;
        Paint paint5 = new Paint(1);
        this.u = paint5;
        Paint paint6 = new Paint(1);
        this.v = paint6;
        Paint paint7 = new Paint(1);
        this.w = paint7;
        this.x = new Path();
        this.y = new RectF();
        float f = getResources().getDisplayMetrics().density;
        this.p = f;
        setClickable(true);
        setFocusable(true);
        paint.setColor(-703590382);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(f * 1.0f);
        paint2.setColor(704643071);
        paint3.setColor(1493172224);
        paint4.setColor(872415231);
        paint4.setStrokeWidth(1.0f * f);
        paint5.setStyle(style);
        paint5.setStrokeWidth(f * 2.2f);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        paint5.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-854792);
        paint6.setColor(context.getColor(R.color.toggleOn));
        paint7.setColor(-436207616);
        Drawable mutate = context.getDrawable(R.drawable.ic_tune).mutate();
        this.z = mutate;
        mutate.setTint(-854792);
    }

    public final void a() {
        if (!isAttachedToWindow() || !isShown() || !isEnabled() || this.B || Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.G = null;
            }
            if (this.E != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.E = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                invalidate();
                return;
            }
            return;
        }
        if (this.G != null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(1600L);
        this.G.setRepeatCount(-1);
        this.G.setInterpolator(new LinearInterpolator());
        this.G.addUpdateListener(new fv0(this, 1));
        this.G.start();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (this.E != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.E = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            invalidate();
        }
        ValueAnimator valueAnimator2 = this.F;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f = this.p;
        float f2 = f * 1.5f;
        float f3 = f * 2.0f;
        float max = Math.max(f2, (width - (34.0f * f)) / 2.0f);
        RectF rectF = this.y;
        rectF.set(max, f2, width - max, (height - f2) - f3);
        float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
        rectF.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3);
        canvas.drawRoundRect(rectF, min, min, this.s);
        rectF.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -f3);
        canvas.drawRoundRect(rectF, min, min, this.q);
        canvas.drawRoundRect(rectF, min, min, this.r);
        float centerX = rectF.centerX();
        float f4 = rectF.top;
        float height2 = rectF.height();
        float f5 = (0.3f * height2) + f4;
        float f6 = (0.53f * height2) + f4;
        float f7 = (height2 * 0.73f) + f4;
        int round = Math.round(16.0f * f);
        canvas.save();
        if (this.A) {
            canvas.rotate(-90.0f, centerX, f5);
        }
        float f8 = round / 2.0f;
        int round2 = Math.round(centerX - f8);
        int round3 = Math.round(f5 - f8);
        int round4 = Math.round(centerX + f8);
        int round5 = Math.round(f5 + f8);
        Drawable drawable = this.z;
        drawable.setBounds(round2, round3, round4, round5);
        drawable.draw(canvas);
        canvas.restore();
        float f9 = 7.0f * f;
        canvas.drawLine(centerX - f9, f6, centerX + f9, f6, this.t);
        float f10 = 3.2f * f;
        float f11 = 5.6f * f;
        canvas.save();
        float f12 = this.E;
        canvas.translate(fo.c(1.0f, this.D, (-3.0f) * f * ((float) (0.5d - (Math.cos((f12 < 0.28f ? f12 / 0.28f : f12 < 0.55f ? 1.0f - ((f12 - 0.28f) / 0.27f) : 0.0f) * 3.141592653589793d) * 0.5d))), centerX), f7);
        canvas.rotate(this.D * 180.0f);
        Path path = this.x;
        path.reset();
        float f13 = 0.7f * f10;
        path.moveTo(f13, -f11);
        path.lineTo(-f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.lineTo(f13, f11);
        canvas.drawPath(path, this.u);
        canvas.restore();
        float f14 = 3.5f * f;
        float f15 = f * 1.5f;
        if (this.C) {
            float f16 = this.A ? rectF.left + f14 : rectF.right - f14;
            float f17 = rectF.top + f14;
            canvas.drawCircle(f16, f17, f15 + f14, this.w);
            canvas.drawCircle(f16, f17, f14, this.v);
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        a();
    }

    public void setModified(boolean z) {
        if (z == this.C) {
            return;
        }
        this.C = z;
        invalidate();
    }

    public void setOpen(boolean z) {
        if (z == this.B) {
            return;
        }
        this.B = z;
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D, z ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.F = ofFloat;
        ofFloat.setDuration(220L);
        this.F.setInterpolator(new DecelerateInterpolator(1.6f));
        this.F.addUpdateListener(new fv0(this, 0));
        this.F.start();
        a();
    }

    public void setPortrait(boolean z) {
        if (z == this.A) {
            return;
        }
        this.A = z;
        invalidate();
    }
}
