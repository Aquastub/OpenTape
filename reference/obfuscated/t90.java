package defpackage;

import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.v1.ApplicationProcessState;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class t90 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ GaugeManager q;
    public final /* synthetic */ String r;
    public final /* synthetic */ ApplicationProcessState s;

    public /* synthetic */ t90(GaugeManager gaugeManager, String str, ApplicationProcessState applicationProcessState, int i) {
        this.p = i;
        this.q = gaugeManager;
        this.r = str;
        this.s = applicationProcessState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        ApplicationProcessState applicationProcessState = this.s;
        String str = this.r;
        GaugeManager gaugeManager = this.q;
        switch (i) {
            case 0:
                gaugeManager.lambda$stopCollectingGauges$3(str, applicationProcessState);
                break;
            default:
                gaugeManager.lambda$startCollectingGauges$2(str, applicationProcessState);
                break;
        }
    }
}
