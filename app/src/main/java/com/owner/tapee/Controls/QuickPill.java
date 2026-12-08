package com.owner.tapee.Controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import defpackage.b91;
import defpackage.e31;
import defpackage.ni1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class QuickPill extends View {
    public String A;
    public boolean B;
    public boolean C;
    public boolean D;
    public long E;
    public ni1 F;
    public final float p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final RectF w;
    public boolean x;
    public float y;
    public String z;

    public QuickPill(Context context, AttributeSet attributeSet) {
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
        this.w = new RectF();
        this.z = "";
        this.A = "";
        float f = getResources().getDisplayMetrics().density;
        this.p = f;
        setClickable(true);
        setFocusable(true);
        paint.setColor(-703590382);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(1.0f * f);
        paint2.setColor(704643071);
        paint3.setColor(1493172224);
        paint4.setStyle(style);
        paint4.setStrokeWidth(f * 1.6f);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint4.setColor(-854792);
        Typeface a = e31.a(context, R.font.figtree_w700);
        paint5.setTypeface(a);
        Paint.Align align = Paint.Align.CENTER;
        paint5.setTextAlign(align);
        paint5.setTextSize(CamKey.d(context, 15.0f));
        paint5.setColor(-854792);
        paint6.setTypeface(a);
        paint6.setTextAlign(align);
        paint6.setTextSize(CamKey.d(context, 11.0f));
        paint6.setColor(-1275923208);
    }

    public final void a(RectF rectF) {
        float width = getWidth();
        float height = getHeight();
        float f = this.p;
        float f2 = height - (f * 2.0f);
        float min = Math.min(f * 36.0f, Math.min(width, f2));
        float f3 = (width - min) / 2.0f;
        float f4 = (f2 - min) / 2.0f;
        rectF.set(f3, f4, f3 + min, min + f4);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            RectF rectF = this.w;
            a(rectF);
            float f = this.p * 4.0f;
            if (motionEvent.getX() < rectF.left - f || motionEvent.getX() > rectF.right + f || motionEvent.getY() < rectF.top - f || motionEvent.getY() > rectF.bottom + f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.p;
        float f2 = f * 2.0f;
        RectF rectF = this.w;
        a(rectF);
        float width = rectF.width();
        float f3 = f * 12.0f;
        rectF.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2);
        canvas.drawRoundRect(rectF, f3, f3, this.s);
        rectF.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -f2);
        canvas.drawRoundRect(rectF, f3, f3, this.q);
        canvas.drawRoundRect(rectF, f3, f3, this.r);
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        canvas.save();
        if (this.x) {
            canvas.rotate(-90.0f, centerX, centerY);
        }
        float f4 = centerY - (0.16f * width);
        float f5 = (0.32f * width) + centerY;
        boolean z = this.B;
        Paint paint = this.u;
        if (z) {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float max = (0.74f * width) / Math.max(1.0f, paint.measureText(this.z));
            canvas.save();
            if (max < 1.0f) {
                canvas.scale(max, max, centerX, centerY);
            }
            canvas.drawText(this.z, centerX, centerY - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint);
            canvas.restore();
        } else {
            float f6 = this.y;
            if (f6 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f7 = f * 18.0f;
                float f8 = f7 / f6;
                if (f8 > f3) {
                    f7 = f3 * f6;
                    f8 = f3;
                }
                float f9 = f7 / 2.0f;
                float f10 = f8 / 2.0f;
                canvas.drawRoundRect(centerX - f9, f4 - f10, f9 + centerX, f10 + f4, f2, f2, this.t);
            } else {
                Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
                canvas.drawText(this.z, centerX, f4 - ((fontMetrics2.ascent + fontMetrics2.descent) / 2.0f), paint);
            }
        }
        if (!this.B) {
            canvas.drawText(this.A, centerX, f5, this.v);
        }
        if (this.D && this.F != null) {
            float f11 = width / 2.0f;
            float f12 = f3 * 0.6f;
            float f13 = (centerX - f11) + f12;
            float f14 = (centerX + f11) - f12;
            float f15 = centerY - f11;
            if (b91.a()) {
                long max2 = Math.max(4000L, 1480L);
                long uptimeMillis = ((SystemClock.uptimeMillis() - this.E) % max2) - (max2 - 1480);
                if (uptimeMillis >= 0) {
                    this.F.a(canvas, f13, f14, f15, uptimeMillis);
                    postInvalidateOnAnimation();
                } else {
                    postInvalidateDelayed(-uptimeMillis);
                }
            } else {
                this.F.a(canvas, f13, f14, f15, 1100L);
            }
        }
        canvas.restore();
    }

    public void setOn(boolean z) {
        if (z == this.C) {
            return;
        }
        this.C = z;
        this.q.setColor(z ? -854792 : -703590382);
        this.r.setColor(z ? 855638016 : 704643071);
        this.t.setColor(z ? -15856112 : -854792);
        this.u.setColor(z ? -15856112 : -854792);
        this.v.setColor(z ? -15856112 : -1275923208);
        invalidate();
    }

    public void setPortrait(boolean z) {
        if (z == this.x) {
            return;
        }
        this.x = z;
        invalidate();
    }

    public void setTwinkle(boolean z) {
        if (z == this.D) {
            return;
        }
        this.D = z;
        if (z) {
            if (this.F == null) {
                this.F = new ni1(getContext());
            }
            this.E = SystemClock.uptimeMillis();
        }
        invalidate();
    }
}
