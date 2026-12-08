package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class li extends Drawable {
    public final boolean a;
    public final float b;
    public final Paint c = new Paint();
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final RectF g;
    public final RectF h;

    public li(float f, boolean z) {
        Paint paint = new Paint();
        this.d = paint;
        this.e = new Paint();
        Paint paint2 = new Paint();
        this.f = paint2;
        this.g = new RectF();
        this.h = new RectF();
        this.a = z;
        this.b = f;
        int max = Math.max(2, Math.round(4.0f * f));
        Bitmap createBitmap = Bitmap.createBitmap(max, max, Bitmap.Config.ARGB_8888);
        Paint paint3 = new Paint(1);
        paint3.setColor(167772159);
        float f2 = max / 2.0f;
        new Canvas(createBitmap).drawCircle(f2, f2, f * 0.6f, paint3);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        paint2.setColor(-16777216);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.drawRect(bounds, this.c);
        canvas.drawRect(bounds, this.d);
        canvas.drawRect(this.g, this.e);
        canvas.drawRect(this.h, this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRect(getBounds());
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float f = rect.top;
        float f2 = rect.bottom;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.c.setShader(new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, -14803423, -15461354, tileMode));
        float f3 = this.b;
        float max = Math.max(1.0f, f3);
        float f4 = f3 * 2.0f;
        Paint paint = this.e;
        RectF rectF = this.g;
        boolean z = this.a;
        RectF rectF2 = this.h;
        if (z) {
            float f5 = rect.right;
            rectF2.set(f5 - max, rect.top, f5, rect.bottom);
            float f6 = rectF2.left;
            rectF.set(f6 - f4, rect.top, f6, rect.bottom);
            paint.setShader(new LinearGradient(rectF.left, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rectF.right, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 16777215, 536870911, tileMode));
            return;
        }
        float f7 = rect.left;
        rectF2.set(f7, rect.top, max + f7, rect.bottom);
        float f8 = rectF2.right;
        rectF.set(f8, rect.top, f4 + f8, rect.bottom);
        paint.setShader(new LinearGradient(rectF.left, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rectF.right, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 536870911, 16777215, tileMode));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
