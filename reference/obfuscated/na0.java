package defpackage;

import com.superwall.sdk.billing.BillingError;
import com.superwall.sdk.billing.GetStoreProductsCallback;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.misc.primitives.SequentialActor;
import com.superwall.sdk.misc.primitives.StateActor;
import com.superwall.sdk.misc.primitives.TypedAction;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ na0(int i, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 productsOfTypes$lambda$18$lambda$17$lambda$16;
        ak1 effect$lambda$0;
        ak1 effect$lambda$3;
        ak1 runInterceptorChain$lambda$6;
        ak1 immediate$lambda$5;
        int i = this.p;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (i) {
            case 0:
                productsOfTypes$lambda$18$lambda$17$lambda$16 = GoogleBillingWrapper.getProductsOfTypes$lambda$18$lambda$17$lambda$16((AtomicBoolean) obj3, (GetStoreProductsCallback) obj2, (BillingError) obj);
                return productsOfTypes$lambda$18$lambda$17$lambda$16;
            case 1:
                effect$lambda$0 = SequentialActor.effect$lambda$0((SequentialActor) obj3, (TypedAction) obj2, obj);
                return effect$lambda$0;
            case 2:
                effect$lambda$3 = StateActor.effect$lambda$3((StateActor) obj3, obj2, (TypedAction) obj);
                return effect$lambda$3;
            case 3:
                runInterceptorChain$lambda$6 = StateActor.runInterceptorChain$lambda$6((s80) obj3, obj2, (d80) obj);
                return runInterceptorChain$lambda$6;
            default:
                immediate$lambda$5 = StateActor.immediate$lambda$5((s80) obj3, (TypedAction) obj2, (d80) obj);
                return immediate$lambda$5;
        }
    }
}
