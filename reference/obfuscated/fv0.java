package defpackage;

import android.animation.ValueAnimator;
import com.owner.tapee.Controls.OptionsTab;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ OptionsTab b;

    public /* synthetic */ fv0(OptionsTab optionsTab, int i) {
        this.a = i;
        this.b = optionsTab;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        OptionsTab optionsTab = this.b;
        switch (i) {
            case 0:
                int i2 = OptionsTab.H;
                optionsTab.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                optionsTab.invalidate();
                break;
            default:
                int i3 = OptionsTab.H;
                optionsTab.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                optionsTab.invalidate();
                break;
        }
    }
}
