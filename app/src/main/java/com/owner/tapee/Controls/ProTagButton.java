package com.owner.tapee.Controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import defpackage.b91;
import defpackage.e31;
import defpackage.m9;
import defpackage.ni1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ProTagButton extends m9 {
    public final int A;
    public final float B;
    public final float C;
    public boolean D;
    public long E;
    public final ni1 x;
    public final Paint y;
    public final int z;

    public ProTagButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.y = paint;
        float f = getResources().getDisplayMetrics().density;
        this.C = f;
        this.x = new ni1(context);
        int ceil = (int) Math.ceil(r2.e * 1.9f);
        this.z = ceil;
        float f2 = getResources().getConfiguration().fontScale;
        if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            setTextSize(0, CamKey.d(context, getTextSize() / (f2 * f)));
        }
        paint.setTypeface(e31.a(context, R.font.montserrat_w700));
        paint.setTextSize(CamKey.d(context, 11.0f));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setLetterSpacing(0.02f);
        paint.setColor(-1381648);
        paint.setShadowLayer(0.5f * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, -16777216);
        int round = Math.round(66.0f * f);
        TextView c = CamKey.c(context);
        c.setText("SWITCH");
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        c.measure(makeMeasureSpec, makeMeasureSpec);
        float f3 = context.getResources().getDisplayMetrics().density;
        int measuredHeight = (round - ((c.getMeasuredHeight() + ((LinearLayout.LayoutParams) c.getLayoutParams()).bottomMargin) + Math.round(f3 * 46.0f))) / 2;
        float[] fArr = {c.getBaseline() + measuredHeight, c.getMeasuredHeight() + measuredHeight + r4};
        this.B = fArr[0];
        int max = Math.max(ceil, Math.round(fArr[1]));
        this.A = max;
        Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
        int i = fontMetricsInt.descent - fontMetricsInt.ascent;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int max2 = Math.max(ceil, (round - max) - ((i + paddingTop) + paddingBottom));
        Drawable background = getBackground();
        if (background != null) {
            setBackground(new InsetDrawable(background, ceil, max, ceil, max2));
        }
        setPadding(paddingLeft + ceil, paddingTop + max, paddingRight + ceil, paddingBottom + max2);
        setGravity(49);
        setMinWidth((int) Math.ceil((f * 2.0f) + paint.measureText("Tapee")));
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public int getTagInset() {
        return this.z;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.D) {
            int i = this.z;
            float f = this.C * 4.0f;
            float f2 = f + i;
            float width = (getWidth() - i) - f;
            float f3 = this.A;
            if (b91.a()) {
                canvas2 = canvas;
                long max = Math.max(4000L, 1480L);
                long uptimeMillis = ((SystemClock.uptimeMillis() - this.E) % max) - (max - 1480);
                if (uptimeMillis >= 0) {
                    this.x.a(canvas2, f2, width, f3, uptimeMillis);
                    postInvalidateOnAnimation();
                } else {
                    postInvalidateDelayed(-uptimeMillis);
                }
            } else {
                canvas2 = canvas;
                this.x.a(canvas2, f2, width, f3, 1100L);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.drawText("Tapee", getWidth() / 2.0f, this.B, this.y);
    }

    public void setTwinkle(boolean z) {
        if (z == this.D) {
            return;
        }
        this.D = z;
        if (z) {
            this.E = SystemClock.uptimeMillis();
        }
        invalidate();
    }
}
