package defpackage;

import com.superwall.sdk.Superwall;
import com.superwall.sdk.debug.localizations.SWLocalizationActivity;
import com.superwall.sdk.misc.primitives.Reducer;
import com.superwall.sdk.misc.primitives.StateActor;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.paywall.presentation.PublicPresentationKt;
import com.superwall.sdk.store.testmode.FreeTrialOverride;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.TestModeReason;
import com.superwall.sdk.store.testmode.TestModeState;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.di.UnityAdsModule;
import java.util.List;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ rw0(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 internallyRegister$lambda$6;
        ak1 ak1Var;
        ak1 updateChain$lambda$1;
        TestModeState.TestModeSessionData overriddenSubscriptionStatus$lambda$13;
        TestModeState.TestModeSessionData products$lambda$3;
        TestModeState.TestModeSessionData freeTrialOverride$lambda$12;
        TestModeState _init_$lambda$0;
        TestModeState _init_$lambda$02;
        ak1 publicApiJob$lambda$1$lambda$0;
        int i = this.p;
        ak1 ak1Var2 = ak1.a;
        Object obj2 = this.q;
        switch (i) {
            case 0:
                a71 a71Var = (a71) obj2;
                int intValue = ((Integer) obj).intValue();
                return a71Var.e(intValue) + ": " + a71Var.g(intValue).h();
            case 1:
                tw0 tw0Var = (tw0) obj2;
                gi giVar = (gi) obj;
                giVar.getClass();
                giVar.a(HandleInvocationsFromAdViewer.KEY_AD_TYPE, mb1.b, false);
                giVar.a("value", ef0.N("kotlinx.serialization.Polymorphic<" + ((fi) tw0Var.a).c() + '>', e71.s, new a71[0]), false);
                List list = tw0Var.b;
                list.getClass();
                giVar.b = list;
                return ak1Var2;
            case 2:
                internallyRegister$lambda$6 = PublicPresentationKt.internallyRegister$lambda$6((Superwall) obj2, (String) obj);
                return internallyRegister$lambda$6;
            case 3:
                ak1Var = SWLocalizationActivity.setupRecyclerView$lambda$1((SWLocalizationActivity) obj2, (String) obj);
                return ak1Var;
            case 4:
                updateChain$lambda$1 = StateActor.updateChain$lambda$1((StateActor) obj2, (Reducer) obj);
                return updateChain$lambda$1;
            case 5:
                overriddenSubscriptionStatus$lambda$13 = TestMode.setOverriddenSubscriptionStatus$lambda$13((SubscriptionStatus) obj2, (TestModeState.TestModeSessionData) obj);
                return overriddenSubscriptionStatus$lambda$13;
            case 6:
                products$lambda$3 = TestMode.setProducts$lambda$3((List) obj2, (TestModeState.TestModeSessionData) obj);
                return products$lambda$3;
            case 7:
                freeTrialOverride$lambda$12 = TestMode.setFreeTrialOverride$lambda$12((FreeTrialOverride) obj2, (TestModeState.TestModeSessionData) obj);
                return freeTrialOverride$lambda$12;
            case 8:
                _init_$lambda$0 = TestModeState.Updates.SetActive._init_$lambda$0((TestModeReason) obj2, (TestModeState) obj);
                return _init_$lambda$0;
            case 9:
                _init_$lambda$02 = TestModeState.Updates.UpdateSession._init_$lambda$0((o80) obj2, (TestModeState) obj);
                return _init_$lambda$02;
            case 10:
                JsonElement jsonElement = (JsonElement) obj;
                jsonElement.getClass();
                ((w11) obj2).p = jsonElement;
                return ak1Var2;
            default:
                publicApiJob$lambda$1$lambda$0 = UnityAdsModule.publicApiJob$lambda$1$lambda$0((DiagnosticEventRepository) obj2, (Throwable) obj);
                return publicApiJob$lambda$1$lambda$0;
        }
    }
}
