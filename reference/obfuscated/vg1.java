package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import com.google.android.gms.ads.MobileAds;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vg1 extends zg1 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vg1(TopicsManager topicsManager, int i) {
        super(topicsManager);
        this.b = i;
    }

    @Override // defpackage.zg1
    public GetTopicsRequest a(fa0 fa0Var) {
        GetTopicsRequest.Builder adsSdkName;
        GetTopicsRequest.Builder shouldRecordObservation;
        GetTopicsRequest build;
        GetTopicsRequest.Builder adsSdkName2;
        GetTopicsRequest.Builder shouldRecordObservation2;
        GetTopicsRequest build2;
        GetTopicsRequest.Builder adsSdkName3;
        GetTopicsRequest.Builder shouldRecordObservation3;
        GetTopicsRequest build3;
        GetTopicsRequest.Builder adsSdkName4;
        GetTopicsRequest.Builder shouldRecordObservation4;
        GetTopicsRequest build4;
        switch (this.b) {
            case 0:
                fa0Var.getClass();
                adsSdkName = v2.e().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation = adsSdkName.setShouldRecordObservation(fa0Var.a);
                build = shouldRecordObservation.build();
                build.getClass();
                return build;
            case 1:
                fa0Var.getClass();
                adsSdkName2 = v2.e().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation2 = adsSdkName2.setShouldRecordObservation(fa0Var.a);
                build2 = shouldRecordObservation2.build();
                build2.getClass();
                return build2;
            case 2:
                fa0Var.getClass();
                adsSdkName3 = v2.e().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation3 = adsSdkName3.setShouldRecordObservation(fa0Var.a);
                build3 = shouldRecordObservation3.build();
                build3.getClass();
                return build3;
            case 3:
            default:
                return super.a(fa0Var);
            case 4:
                fa0Var.getClass();
                adsSdkName4 = v2.e().setAdsSdkName(MobileAds.ERROR_DOMAIN);
                shouldRecordObservation4 = adsSdkName4.setShouldRecordObservation(fa0Var.a);
                build4 = shouldRecordObservation4.build();
                build4.getClass();
                return build4;
        }
    }

    @Override // defpackage.zg1
    public ga0 b(GetTopicsResponse getTopicsResponse) {
        switch (this.b) {
            case 0:
                getTopicsResponse.getClass();
                return ef0.Y(getTopicsResponse);
            case 1:
            default:
                return super.b(getTopicsResponse);
            case 2:
                getTopicsResponse.getClass();
                return ef0.Y(getTopicsResponse);
        }
    }
}
