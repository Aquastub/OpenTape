package com.owner.tapee.Controls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import defpackage.n5;
import defpackage.o5;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class AmountHintView extends View {
    public static final float[] F = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.25f, 0.6f, 1.0f};
    public static final float[] G = {1.0f, 0.7f, 0.28f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
    public long A;
    public int B;
    public o5 C;
    public n5 D;
    public boolean E;
    public final float p;
    public final Bitmap q;
    public final RectF r;
    public final RectF s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final LinearGradient w;
    public final Matrix x;
    public final Paint y;
    public int z;

    public AmountHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new RectF();
        this.s = new RectF();
        this.t = new Paint(3);
        Paint paint = new Paint(1);
        this.u = paint;
        this.v = new Paint(1);
        this.x = new Matrix();
        this.y = new Paint(1);
        this.B = 0;
        this.p = getResources().getDisplayMetrics().density;
        this.q = BitmapFactory.decodeResource(getResources(), R.drawable.amount_hand);
        int color = context.getColor(R.color.toggleOn);
        paint.setColor(color);
        int[] iArr = new int[4];
        for (int i = 0; i < 4; i++) {
            iArr[i] = (16777215 & color) | (Math.round(G[i] * 255.0f) << 24);
        }
        LinearGradient linearGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, iArr, F, Shader.TileMode.CLAMP);
        this.w = linearGradient;
        this.v.setShader(linearGradient);
        this.y.setStyle(Paint.Style.STROKE);
        this.y.setColor(-1);
        this.y.setStrokeWidth(this.p * 1.5f);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static float a(float f) {
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static float c(float f) {
        float pow;
        if (f < 0.5f) {
            pow = (float) (Math.pow(f * 2.0f, 2.0d) * ((3.83f * f) - 0.915f));
        } else {
            pow = (float) ((Math.pow((f * 2.0f) - 2.0f, 2.0d) * ((1.915f * r9) + 0.915f)) + 2.0d);
        }
        return pow / 2.0f;
    }

    public static float d(float f) {
        return f < 0.5f ? 4.0f * f * f * f : 1.0f - (((float) Math.pow((f * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
    }

    public static float e(float f) {
        float f2 = 1.0f - f;
        return 1.0f - ((f2 * f2) * f2);
    }

    public static float f(long j, long j2, long j3) {
        return a((j - j2) / (j3 - j2));
    }

    public static float g(long j) {
        return c(f(j, 520L, 1200L)) - c(f(j, 1420L, 2060L));
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= 0.01f) {
            return;
        }
        float a = 1.0f - a(f3);
        float f7 = ((f4 * 0.15f) + 0.85f) * ((0.120000064f * a) + 0.95f);
        float f8 = this.p;
        float f9 = 92.0f * f8;
        Bitmap bitmap = this.q;
        float width = (bitmap.getWidth() * f9) / bitmap.getHeight();
        canvas.save();
        canvas.translate((10.0f * f8 * a) + f, (f8 * 12.0f * a) + f2);
        canvas.rotate(f5);
        canvas.scale(f7, f7);
        RectF rectF = this.r;
        rectF.set((-0.2f) * width, (-0.18f) * f9, width * 0.8f, f9 * 0.82f);
        int round = Math.round(f6 * 255.0f);
        Paint paint = this.t;
        paint.setAlpha(round);
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
        canvas.restore();
    }

    public int getMode() {
        return this.B;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r34) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.Controls.AmountHintView.onDraw(android.graphics.Canvas):void");
    }

    public void setMode(int i) {
        this.B = i;
    }

    public void setPressListener(n5 n5Var) {
        this.D = n5Var;
    }

    public void setScrimColor(int i) {
        this.z = i;
        invalidate();
    }

    public void setTravelListener(o5 o5Var) {
        this.C = o5Var;
    }
}
