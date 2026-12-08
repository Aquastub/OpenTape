package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ey0 extends ReplacementSpan {
    public static final int[] t = uh.n;
    public static final float[] u = uh.o;
    public final int p;
    public final float q;
    public final Paint r;
    public final RectF s;

    public ey0(Context context) {
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new RectF();
        this.p = context.getColor(R.color.proInk);
        this.q = context.getResources().getDisplayMetrics().density;
        paint.setTypeface(e31.a(context, R.font.montserrat_w900));
        paint.setLetterSpacing(0.04f);
    }

    public static SpannableString a(Context context, String str) {
        SpannableString spannableString = new SpannableString(ev.o(str, "  PRO"));
        int length = str.length();
        spannableString.setSpan(new ey0(context), length + 2, length + 5, 33);
        return spannableString;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float textSize = paint.getTextSize() * 0.6f;
        Paint paint2 = this.r;
        paint2.setTextSize(textSize);
        float f2 = this.q;
        float f3 = 5.0f * f2;
        float f4 = f2 * 2.5f;
        float measureText = paint2.measureText("PRO");
        float f5 = (-paint2.getFontMetrics().ascent) * 0.72f;
        float f6 = (paint.getFontMetrics().ascent * 0.36f) + i4;
        float f7 = f5 / 2.0f;
        float f8 = f6 + f7;
        RectF rectF = this.s;
        rectF.set(f, (f6 - f7) - f4, (2.0f * f3) + measureText + f, f4 + f8);
        float height = rectF.height() * 0.33f;
        paint2.setShader(new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rectF.top, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rectF.bottom, t, u, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(rectF, height, height, paint2);
        paint2.setShader(null);
        paint2.setColor(this.p);
        canvas.drawText("PRO", f + f3, f8, paint2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float textSize = paint.getTextSize() * 0.6f;
        Paint paint2 = this.r;
        paint2.setTextSize(textSize);
        return Math.round((this.q * 10.0f) + paint2.measureText("PRO"));
    }
}
