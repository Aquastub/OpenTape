package com.owner.tapee.Controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import defpackage.us1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class PreviewBezel extends View {
    public final Paint p;
    public final RectF q;
    public LayerDrawable r;
    public float s;
    public float t;

    public PreviewBezel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = new RectF();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.r == null) {
            return;
        }
        float f = -this.s;
        int saveLayer = canvas.saveLayer(f, f, getWidth() + this.s, getHeight() + this.s, null);
        this.r.draw(canvas);
        float f2 = this.t;
        canvas.drawRoundRect(this.q, f2, f2, this.p);
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = getResources().getDisplayMetrics().density;
        this.s = Math.round(6.0f * f);
        this.t = f * 8.0f;
        LayerDrawable P = us1.P(getContext(), this.t + this.s);
        this.r = P;
        int i5 = (int) this.s;
        int i6 = -i5;
        P.setBounds(i6, i6, i + i5, i5 + i2);
        this.q.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2);
    }
}
