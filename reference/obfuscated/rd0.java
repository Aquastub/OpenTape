package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.superwall.sdk.paywall.view.InWindowPaywallHost$attachBottomSheet$callback$1;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity$initBottomSheetBehavior$4;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ BottomSheetBehavior q;

    public /* synthetic */ rd0(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.p = i;
        this.q = bottomSheetBehavior;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 onSlide$lambda$0;
        ak1 onSlide$lambda$02;
        int i = this.p;
        BottomSheetBehavior bottomSheetBehavior = this.q;
        View view = (View) obj;
        switch (i) {
            case 0:
                onSlide$lambda$0 = InWindowPaywallHost$attachBottomSheet$callback$1.onSlide$lambda$0(bottomSheetBehavior, view);
                return onSlide$lambda$0;
            default:
                onSlide$lambda$02 = SuperwallPaywallActivity$initBottomSheetBehavior$4.onSlide$lambda$0(bottomSheetBehavior, view);
                return onSlide$lambda$02;
        }
    }
}
