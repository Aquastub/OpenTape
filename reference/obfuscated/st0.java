package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class st0 extends iv0 {
    @Override // defpackage.iv0
    public final void k(Canvas canvas, float f, float f2, float f3, String str, String str2) {
        float f4 = 0.1f * f;
        float f5 = f * 0.9f;
        float q = q(canvas, null, 0.46f);
        J();
        float F = F(Integer.toString(this.C0));
        float textSize = this.s.getTextSize();
        lw0 lw0Var = lw0.h;
        float b = f5 - (lw0Var.b(textSize) + F);
        float f6 = q + (f3 * 20.0f);
        J();
        l(canvas, lw0Var, j(canvas, Integer.toString(this.C0), b, f6) + b, f6);
        v(canvas, f4, f6);
        p(canvas);
        Paint paint = this.s;
        Paint.Align align = Paint.Align.RIGHT;
        paint.setTextAlign(align);
        this.t.setTextAlign(align);
        s(canvas, "16BIT", 0, 5, f5, f2 * 0.9f);
        Paint paint2 = this.s;
        Paint.Align align2 = Paint.Align.LEFT;
        paint2.setTextAlign(align2);
        this.t.setTextAlign(align2);
        M();
    }

    @Override // defpackage.iv0
    public final void t(Canvas canvas, float f) {
        u(canvas, f, (this.c * 0.9f) - a0(), (this.d * 0.9f) - (40.0f * f));
    }
}
