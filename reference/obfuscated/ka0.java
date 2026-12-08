package defpackage;

import com.superwall.sdk.billing.GetStoreProductsCallback;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Loggable;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Serializable s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ka0(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, int i) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = serializable;
        this.t = obj3;
        this.u = obj4;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 productsOfTypes$lambda$18$lambda$15$lambda$14;
        ExposedFunction invoke$lambda$0;
        ak1 emit$lambda$0;
        int i = this.p;
        Object obj = this.u;
        Object obj2 = this.t;
        Serializable serializable = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (i) {
            case 0:
                productsOfTypes$lambda$18$lambda$15$lambda$14 = GoogleBillingWrapper.getProductsOfTypes$lambda$18$lambda$15$lambda$14((ConcurrentLinkedQueue) obj4, (List) obj3, (AtomicInteger) serializable, (GetStoreProductsCallback) obj2, (Set) obj);
                return productsOfTypes$lambda$18$lambda$15$lambda$14;
            case 1:
                invoke$lambda$0 = HandleInvocationsFromAdViewer.invoke$lambda$0((HandleInvocationsFromAdViewer) obj4, (String) obj3, (String) serializable, (String) obj2, (AdObject) obj);
                return invoke$lambda$0;
            default:
                emit$lambda$0 = Loggable.Companion.emit$lambda$0((LogLevel) obj4, (LogScope) obj3, (String) serializable, (Map) obj2, (Throwable) obj);
                return emit$lambda$0;
        }
    }
}
