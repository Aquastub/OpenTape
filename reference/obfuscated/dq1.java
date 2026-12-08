package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class dq1 extends cq1 {
    public dq1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var, windowInsets);
    }

    @Override // defpackage.wp1, defpackage.eq1
    public List<Rect> e(int i) {
        List<Rect> boundingRects;
        boundingRects = this.c.getBoundingRects(gq1.a(i));
        return boundingRects;
    }

    @Override // defpackage.wp1, defpackage.eq1
    public List<Rect> f(int i) {
        List<Rect> boundingRectsIgnoringVisibility;
        boundingRectsIgnoringVisibility = this.c.getBoundingRectsIgnoringVisibility(gq1.a(i));
        return boundingRectsIgnoringVisibility;
    }

    @Override // defpackage.wp1, defpackage.eq1
    public void o() {
    }
}
