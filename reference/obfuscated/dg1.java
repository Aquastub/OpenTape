package defpackage;

import android.R;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dg1 extends View {
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public final Paint D;
    public final Paint E;
    public final RectF F;
    public final Rect G;
    public float H;
    public final zf1 p;
    public int q;
    public final String r;
    public final String s;
    public boolean t;
    public final boolean u;
    public final float v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    public dg1(ContextThemeWrapper contextThemeWrapper, zf1 zf1Var, int i, Typeface typeface, String str, boolean z, boolean z2, String str2) {
        super(contextThemeWrapper);
        Paint paint = new Paint(1);
        this.w = paint;
        Paint paint2 = new Paint(1);
        this.x = paint2;
        Paint paint3 = new Paint(1);
        this.y = paint3;
        Paint paint4 = new Paint(1);
        this.z = paint4;
        Paint paint5 = new Paint(1);
        this.A = paint5;
        this.B = new Paint(1);
        this.C = new Paint(1);
        this.D = new Paint(1);
        this.E = new Paint(1);
        this.F = new RectF();
        this.G = new Rect();
        this.p = zf1Var;
        this.q = i;
        this.r = str;
        this.t = z;
        this.u = z2;
        this.s = str2;
        this.v = contextThemeWrapper.getResources().getDisplayMetrics().density;
        setClickable(true);
        setFocusable(true);
        TypedValue typedValue = new TypedValue();
        contextThemeWrapper.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        setForeground(contextThemeWrapper.getDrawable(typedValue.resourceId));
        paint.setColor(-12961216);
        Paint[] paintArr = {paint2, paint3, paint4, paint5};
        for (int i2 = 0; i2 < 4; i2++) {
            Paint paint6 = paintArr[i2];
            paint6.setTypeface(typeface);
            paint6.setTextAlign(Paint.Align.CENTER);
        }
        Paint paint7 = this.y;
        Paint.Style style = Paint.Style.STROKE;
        paint7.setStyle(style);
        Paint paint8 = this.y;
        Paint.Join join = Paint.Join.ROUND;
        paint8.setStrokeJoin(join);
        this.y.setColor(-15592942);
        this.z.setStyle(style);
        this.z.setStrokeJoin(join);
        this.z.setColor(-15592942);
        this.z.setAlpha(100);
        this.B.setStyle(style);
        this.B.setColor(contextThemeWrapper.getColor(com.owner.tapee.R.color.toggleOn));
        this.C.setColor(contextThemeWrapper.getColor(com.owner.tapee.R.color.proChrome));
        this.D.setColor(contextThemeWrapper.getColor(com.owner.tapee.R.color.proInk));
        this.D.setTypeface(e31.a(contextThemeWrapper, com.owner.tapee.R.font.montserrat_w900));
        Paint paint9 = this.D;
        Paint.Align align = Paint.Align.CENTER;
        paint9.setTextAlign(align);
        this.E.setColor(contextThemeWrapper.getColor(com.owner.tapee.R.color.colorTextSecondary));
        this.E.setTypeface(e31.a(contextThemeWrapper, com.owner.tapee.R.font.figtree_w600));
        this.E.setTextAlign(align);
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f = this.v;
        float f2 = 10.0f * f;
        RectF rectF = this.F;
        rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, height);
        canvas.drawRoundRect(rectF, f2, f2, this.w);
        String str = this.s;
        float f3 = str != null ? 0.42f * height : height / 2.0f;
        Paint paint = this.x;
        float descent = f3 - ((paint.descent() + paint.ascent()) / 2.0f);
        String str2 = this.r;
        paint.getTextBounds(str2, 0, str2.length(), this.G);
        this.p.a(paint, r12.top + descent, r12.bottom + descent);
        if (this.q == 2) {
            float f4 = this.H;
            canvas.drawText(str2, (width / 2.0f) + f4, f4 + descent, this.A);
        } else {
            float f5 = width / 2.0f;
            canvas.drawText(str2, f5, descent, this.z);
            canvas.drawText(str2, f5, descent, this.y);
        }
        float f6 = width / 2.0f;
        canvas.drawText(str2, f6, descent, paint);
        if (str != null) {
            canvas.drawText(str, f6, height - (8.0f * f), this.E);
        }
        if (this.t) {
            Paint paint2 = this.B;
            float strokeWidth = paint2.getStrokeWidth() / 2.0f;
            rectF.set(strokeWidth, strokeWidth, width - strokeWidth, height - strokeWidth);
            float f7 = f2 - strokeWidth;
            canvas.drawRoundRect(rectF, f7, f7, paint2);
        }
        if (this.u) {
            Paint paint3 = this.D;
            float f8 = 4.0f * f;
            float f9 = width - f8;
            rectF.set(f9 - ((6.0f * f) + paint3.measureText("PRO")), f8, f9, (11.0f * f) + f8);
            float f10 = f * 3.0f;
            canvas.drawRoundRect(rectF, f10, f10, this.C);
            Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
            canvas.drawText("PRO", rectF.centerX(), rectF.centerY() - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, size);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f = i2 * (this.s != null ? 0.36f : 0.42f);
        this.x.setTextSize(f);
        Paint paint = this.y;
        paint.setTextSize(f);
        Paint paint2 = this.z;
        paint2.setTextSize(f);
        Paint paint3 = this.A;
        paint3.setTextSize(f);
        paint.setStrokeWidth(Math.max(1.0f, 0.07f * f));
        paint2.setStrokeWidth(0.16f * f);
        paint2.setMaskFilter(new BlurMaskFilter(Math.max(1.0f, 0.12f * f), BlurMaskFilter.Blur.NORMAL));
        yf1[] yf1VarArr = ag1.a;
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setColor(-16250872);
        paint3.setStrokeWidth(0.03f * f);
        this.H = f * 0.05f;
        float f2 = this.v;
        this.B.setStrokeWidth(2.0f * f2);
        this.D.setTextSize(7.5f * f2);
        this.E.setTextSize(f2 * 10.0f);
    }
}
