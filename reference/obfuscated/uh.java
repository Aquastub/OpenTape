package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class uh extends Drawable {
    public static final int[] l = {-1, -6643285, -854793, -8551281, -1644051};
    public static final float[] m = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f, 0.5f, 0.7f, 1.0f};
    public static final int[] n = {-1, -1775380, -4998461, -1644052};
    public static final float[] o = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 0.5f, 1.0f};
    public static final int[] p = {-686807, -2282885, -7718215, -11445292};
    public static final float[] q = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.45f, 0.7f, 1.0f};
    public final float a;
    public final int[] b;
    public final float[] c;
    public float d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final RectF i;
    public final Path j;
    public float k;

    public uh(Context context, int[] iArr, float[] fArr, int i) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Paint(1);
        this.g = new Paint(1);
        this.h = new Paint(1);
        this.i = new RectF();
        this.j = new Path();
        float f = context.getResources().getDisplayMetrics().density;
        this.a = f;
        this.d = f;
        this.b = iArr;
        this.c = fArr;
        paint.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        float f = this.d;
        float f2 = 1.0f * f;
        float f3 = f * 3.0f;
        RectF rectF = this.i;
        rectF.set(bounds);
        float f4 = this.k;
        Paint paint = this.e;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        rectF.inset(f2, f2);
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.k - f2);
        canvas.drawRoundRect(rectF, max, max, this.f);
        rectF.inset(f3, f3);
        float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, max - f3);
        float f5 = (0.5f * f2) + max2;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        float f6 = f2 * 0.8f;
        rectF.inset(f6, f6);
        float max3 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, max2 - f6);
        canvas.drawRoundRect(rectF, max3, max3, this.g);
        canvas.drawPath(this.j, this.h);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(getBounds(), this.k);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(0, 0, 0, 0);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float height = rect.height();
        this.k = Math.min(this.d * 16.0f, height / 2.0f);
        float f = rect.left;
        float f2 = rect.top;
        float f3 = rect.right;
        float f4 = rect.bottom;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f.setShader(new LinearGradient(f, f2, f3, f4, this.b, this.c, tileMode));
        this.g.setShader(new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.top, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.bottom, -15329766, -16448250, tileMode));
        float f5 = 0.3f * height;
        float f6 = f5 / 20.0f;
        Path k = fu1.k("M6.23,20.23l1.77,1.77l10,-10l-10,-10l-1.77,1.77l8.23,8.23z");
        Matrix matrix = new Matrix();
        matrix.setScale(f6, f6);
        float f7 = (height - f5) / 2.0f;
        matrix.postTranslate((rect.right - (this.d * 14.0f)) - (18.0f * f6), (rect.top + f7) - (f6 * 2.0f));
        Path path = this.j;
        path.reset();
        k.transform(matrix, path);
        float f8 = rect.top + f7;
        this.h.setShader(new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f8 + f5, n, o, tileMode));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.e.setAlpha(i);
        this.f.setAlpha(i);
        this.g.setAlpha(i);
        this.h.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
