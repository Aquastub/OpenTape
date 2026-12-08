package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.owner.tapee.Premium.TwinkleStar;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ni1 {
    public final Paint a;
    public final Paint b;
    public final Path c;
    public final float[] d;
    public final float e;

    public ni1(Context context) {
        int i = TwinkleStar.v;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.a = paint;
        this.b = TwinkleStar.d();
        Path path = new Path();
        this.c = path;
        this.d = new float[4];
        this.e = 6.5f * context.getResources().getDisplayMetrics().density;
        TwinkleStar.b(path);
    }

    public final void a(Canvas canvas, float f, float f2, float f3, long j) {
        float[] fArr = this.d;
        TwinkleStar.e(j, fArr);
        if (fArr[1] > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f4 = fArr[2];
            if (f4 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return;
            }
            int round = Math.round(f4 * 255.0f);
            Paint paint = this.a;
            paint.setAlpha(round);
            Paint paint2 = this.b;
            paint2.setAlpha(round);
            canvas.save();
            canvas.translate(((f2 - f) * fArr[0]) + f, f3);
            canvas.rotate(fArr[3]);
            float f5 = fArr[1];
            canvas.scale(f5, f5);
            TwinkleStar.c(canvas, this.e, paint2, paint, this.c);
            canvas.restore();
        }
    }
}
