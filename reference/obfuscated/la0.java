package defpackage;

import android.animation.Animator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.superwall.sdk.billing.GetStoreProductsCallback;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.InWindowPaywallHost$attachBottomSheet$callback$1;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ la0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.u = obj5;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 productsOfTypes$lambda$18$lambda$15;
        ak1 attachBottomSheet$lambda$17;
        int i = this.p;
        Object obj2 = this.u;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        Object obj6 = this.q;
        switch (i) {
            case 0:
                productsOfTypes$lambda$18$lambda$15 = GoogleBillingWrapper.getProductsOfTypes$lambda$18$lambda$15((GoogleBillingWrapper) obj6, (ConcurrentLinkedQueue) obj5, (AtomicInteger) obj4, (GetStoreProductsCallback) obj3, (Set) obj2, (List) obj);
                return productsOfTypes$lambda$18$lambda$15;
            default:
                attachBottomSheet$lambda$17 = InWindowPaywallHost.attachBottomSheet$lambda$17((BottomSheetBehavior) obj6, (InWindowPaywallHost$attachBottomSheet$callback$1) obj5, (Animator) obj4, (InWindowPaywallHost) obj3, (CoordinatorLayout) obj2, (d80) obj);
                return attachBottomSheet$lambda$17;
        }
    }
}
