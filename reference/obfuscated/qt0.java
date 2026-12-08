package defpackage;

import android.graphics.Canvas;
import android.graphics.Typeface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qt0 extends iv0 {
    @Override // defpackage.iv0
    public final Typeface D() {
        return Typeface.create("sans-serif-medium", 0);
    }

    @Override // defpackage.iv0
    public final void k(Canvas canvas, float f, float f2, float f3, String str, String str2) {
        float f4 = 15.0f * f3;
        this.s.setTextSize(f4);
        this.t.setTextSize(f4);
        this.t.setStrokeWidth(f3 * 1.1f);
        this.s.setAlpha(235);
        String str3 = str2 + "   " + str;
        s(canvas, str3, 0, str3.length(), f * 0.1f, f2 * 0.9f);
        M();
    }

    @Override // defpackage.iv0
    public final void t(Canvas canvas, float f) {
        u(canvas, f, (this.c * 0.9f) - a0(), this.d * 0.9f);
    }
}
