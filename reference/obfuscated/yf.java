package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.owner.tapee.Premium.ProCtaButton;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yf(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                    view.post(new o4(carouselLayoutManager, 6));
                    break;
                }
            case 1:
                y10 y10Var = (y10) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    view.post(new o4(y10Var, 14));
                    break;
                }
                break;
            case 2:
                xo0 xo0Var = (xo0) obj;
                if (xo0Var.c() && xo0Var.i != null) {
                    if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                        xo0Var.b.post(new to0(xo0Var, 1));
                        break;
                    }
                }
                break;
            case 3:
                TextView textView = (TextView) obj;
                int i10 = ProCtaButton.U;
                int i11 = i4 - i2;
                if (i11 > 0) {
                    if (i11 != i8 - i6 || textView.getPaint().getShader() == null) {
                        textView.getPaint().setShader(new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, textView.getPaddingTop(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i11 - textView.getPaddingBottom(), uh.n, uh.o, Shader.TileMode.CLAMP));
                        textView.invalidate();
                        break;
                    }
                }
                break;
            default:
                ((ii1) obj).requestLayout();
                break;
        }
    }
}
