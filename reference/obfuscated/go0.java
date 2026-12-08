package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.TopicsManager;
import android.content.Context;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class go0 extends aj0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Context q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go0(Context context, int i) {
        super(1);
        this.p = i;
        this.q = context;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        MeasurementManager measurementManager;
        TopicsManager topicsManager;
        TopicsManager topicsManager2;
        int i = this.p;
        Context context = this.q;
        switch (i) {
            case 0:
                ((Context) obj).getClass();
                measurementManager = MeasurementManager.get(context);
                measurementManager.getClass();
                return new ho0(measurementManager);
            case 1:
                ((Context) obj).getClass();
                topicsManager = TopicsManager.get(context);
                topicsManager.getClass();
                return new vg1(topicsManager, 0);
            default:
                ((Context) obj).getClass();
                topicsManager2 = TopicsManager.get(context);
                topicsManager2.getClass();
                return new vg1(topicsManager2, 1);
        }
    }
}
