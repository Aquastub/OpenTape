package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class qn1 extends pn1 {
    @Override // defpackage.ef0
    public final void D0(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.pn1
    public final void Q0(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.pn1
    public final void R0(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.pn1
    public final void S0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.pn1
    public final void T0(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }

    @Override // defpackage.ef0
    public final float m0(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }
}
