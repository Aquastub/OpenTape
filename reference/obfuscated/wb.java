package defpackage;

import android.animation.ValueAnimator;
import com.owner.tapee.Controls.ScrollHintArrow;
import com.owner.tapee.Controls.ShutterButton;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.BeforeAfterView;
import com.owner.tapee.Premium.ProCtaButton;
import com.owner.tapee.Premium.TwinkleStar;
import com.owner.tapee.Utils.TweakSlider;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wb(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((BeforeAfterView) obj).setPos(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ((yb) obj).d.setPos(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                MainActivity mainActivity = (MainActivity) obj;
                byte[] bArr = MainActivity.U1;
                mainActivity.f1 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mainActivity.k();
                mainActivity.b0();
                break;
            case 3:
                ProCtaButton proCtaButton = (ProCtaButton) obj;
                int i2 = ProCtaButton.U;
                long currentTimeMillis = System.currentTimeMillis();
                long max = Math.max(0L, currentTimeMillis - proCtaButton.K);
                if (max < 8610) {
                    proCtaButton.N = max / 2870;
                    proCtaButton.O = max % 2870;
                } else {
                    long j = max - 8610;
                    proCtaButton.N = (j / 5870) + 3;
                    proCtaButton.O = j % 5870;
                }
                if (proCtaButton.Q) {
                    long j2 = proCtaButton.O;
                    float f = 1.0f;
                    if (j2 < 300) {
                        f = ProCtaButton.k(j2 / 300.0f, 1.0f);
                    } else if (j2 >= 420 && j2 < 720) {
                        f = ProCtaButton.k((j2 - 420) / 300.0f, 0.85f);
                    }
                    proCtaButton.setScaleX(f);
                    proCtaButton.setScaleY(f);
                }
                if (proCtaButton.S) {
                    if (proCtaButton.b(1770L)) {
                        proCtaButton.l(currentTimeMillis, 0.35f);
                    }
                    if (proCtaButton.b(2120L)) {
                        proCtaButton.l(currentTimeMillis, 0.7f);
                    }
                    proCtaButton.L = proCtaButton.N;
                    proCtaButton.M = proCtaButton.O;
                }
                if (proCtaButton.R) {
                    long j3 = proCtaButton.O;
                    if (j3 >= 1420 && j3 < 2420) {
                        z = true;
                        if (!proCtaButton.S || z || proCtaButton.T) {
                            proCtaButton.invalidate();
                        }
                        proCtaButton.T = z;
                        break;
                    }
                }
                z = false;
                if (!proCtaButton.S) {
                }
                proCtaButton.invalidate();
                proCtaButton.T = z;
                break;
            case 4:
                ScrollHintArrow scrollHintArrow = (ScrollHintArrow) obj;
                int i3 = ScrollHintArrow.x;
                scrollHintArrow.t = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollHintArrow.invalidate();
                break;
            case 5:
                ShutterButton shutterButton = (ShutterButton) obj;
                int[] iArr = ShutterButton.D;
                shutterButton.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                shutterButton.invalidate();
                break;
            case 6:
                SuperwallPaywallActivity.setTransparentBackground$lambda$18$lambda$17((SuperwallPaywallActivity) obj, valueAnimator);
                break;
            case 7:
                TweakSlider tweakSlider = (TweakSlider) obj;
                int i4 = TweakSlider.N;
                tweakSlider.C = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tweakSlider.invalidate();
                ki1 ki1Var = tweakSlider.M;
                if (ki1Var != null) {
                    ((x20) ki1Var).a(tweakSlider.C);
                    break;
                }
                break;
            default:
                TwinkleStar twinkleStar = (TwinkleStar) obj;
                int i5 = TwinkleStar.v;
                twinkleStar.getClass();
                twinkleStar.a((long) (valueAnimator.getAnimatedFraction() * 1480.0f));
                break;
        }
    }
}
