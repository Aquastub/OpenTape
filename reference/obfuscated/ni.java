package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.sun.jna.Function;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ni extends Drawable {
    public final mi a;
    public final float b;
    public final float c;
    public final float d;
    public final Paint e = new Paint(1);
    public final Paint f = new Paint(1);
    public final Paint g;
    public final RectF h;
    public final RectF i;
    public final Path j;
    public final Path k;
    public final Path l;
    public float m;
    public int n;

    public ni(mi miVar, float f, float f2, float f3) {
        Paint paint = new Paint(1);
        this.g = paint;
        this.h = new RectF();
        this.i = new RectF();
        this.j = new Path();
        this.k = new Path();
        this.l = new Path();
        this.n = Function.USE_VARARGS;
        this.a = miVar;
        this.b = f;
        this.c = f2;
        this.d = f3;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f3);
    }

    public final void a(Path path, RectF rectF, float f) {
        path.reset();
        RectF rectF2 = this.i;
        rectF2.set(rectF);
        rectF2.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f);
        float f2 = this.m;
        path.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = this.h;
        if (rectF.isEmpty()) {
            return;
        }
        float f = this.m;
        float f2 = this.c;
        float f3 = f + f2;
        RectF rectF2 = this.i;
        rectF2.set(rectF);
        float f4 = -f2;
        rectF2.inset(f4, f4);
        mi miVar = this.a;
        int i = miVar.g;
        int i2 = miVar.d;
        int i3 = miVar.f;
        int i4 = miVar.e;
        Paint paint = this.e;
        paint.setColor(i);
        paint.setAlpha((Color.alpha(miVar.g) * this.n) / Function.USE_VARARGS);
        canvas.drawRoundRect(rectF2, f3, f3, paint);
        int i5 = this.n;
        Paint paint2 = this.f;
        paint2.setAlpha(i5);
        canvas.drawPath(this.j, paint2);
        if (i4 != 0) {
            paint.setColor(i4);
            paint.setAlpha((Color.alpha(i4) * this.n) / Function.USE_VARARGS);
            canvas.drawPath(this.k, paint);
        }
        if (i3 != 0) {
            paint.setColor(i3);
            paint.setAlpha((Color.alpha(i3) * this.n) / Function.USE_VARARGS);
            canvas.drawPath(this.l, paint);
        }
        if (i2 != 0) {
            Paint paint3 = this.g;
            paint3.setColor(i2);
            paint3.setAlpha((Color.alpha(i2) * this.n) / Function.USE_VARARGS);
            rectF2.set(rectF);
            float f5 = this.d / 2.0f;
            rectF2.inset(f5, f5);
            float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.m - f5);
            canvas.drawRoundRect(rectF2, max, max, paint3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(getBounds(), this.m + this.c);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float f = rect.left;
        float f2 = this.c;
        RectF rectF = this.h;
        rectF.set(f + f2, rect.top + f2, rect.right - f2, rect.bottom - f2);
        float max = Math.max(1.0f, rectF.width());
        float max2 = Math.max(1.0f, rectF.height());
        this.m = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b - f2);
        mi miVar = this.a;
        RadialGradient radialGradient = new RadialGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, new int[]{miVar.a, miVar.b, miVar.c}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setScale(max * 1.2f, 0.95f * max2);
        matrix.postTranslate(rectF.centerX(), (max2 * 0.18f) + rectF.top);
        radialGradient.setLocalMatrix(matrix);
        this.f.setShader(radialGradient);
        Path path = this.j;
        a(path, rectF, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path2 = new Path();
        float f3 = this.d;
        a(path2, rectF, f3);
        Path.Op op = Path.Op.DIFFERENCE;
        this.k.op(path, path2, op);
        a(path2, rectF, -f3);
        this.l.op(path, path2, op);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.n = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
