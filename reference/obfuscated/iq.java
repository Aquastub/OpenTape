package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.owner.tapee.Utils.TweakSlider;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;
import com.superwall.sdk.review.MockReviewManager;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ iq(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                ((BottomSheetDialog) obj).dismiss();
                break;
            case 1:
                TweakSlider tweakSlider = (TweakSlider) obj;
                if (tweakSlider.D >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    tweakSlider.a();
                    float f = tweakSlider.C;
                    float f2 = tweakSlider.D;
                    if (Math.abs(f - f2) >= 0.005f) {
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                        tweakSlider.L = ofFloat;
                        ofFloat.setDuration(220L);
                        tweakSlider.L.addUpdateListener(new wb(tweakSlider, 7));
                        tweakSlider.L.addListener(new ji1(tweakSlider, f2));
                        tweakSlider.L.start();
                        break;
                    }
                }
                break;
            case 2:
                ((InWindowPaywallHost) obj).dismissByUser();
                break;
            case 3:
                MaterialDatePicker materialDatePicker = (MaterialDatePicker) obj;
                materialDatePicker.b1.setEnabled(materialDatePicker.O().z0());
                materialDatePicker.Z0.toggle();
                materialDatePicker.O0 = materialDatePicker.O0 == 1 ? 0 : 1;
                materialDatePicker.S(materialDatePicker.Z0);
                materialDatePicker.R();
                break;
            case 4:
                MockReviewManager.createMockReviewView$lambda$4((o80) obj, view);
                break;
            case 5:
                ((nv0) obj).a();
                break;
            case 6:
                ((Runnable[]) obj)[0].run();
                break;
            case 7:
                SuperwallPaywallActivity.setupBottomSheetLayout$lambda$8((SuperwallPaywallActivity) obj, view);
                break;
            default:
                ((Dialog) obj).dismiss();
                break;
        }
    }
}
