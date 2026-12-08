package defpackage;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.session.gauges.CpuGaugeCollector;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.CpuMetricReading;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ep implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ CpuGaugeCollector q;
    public final /* synthetic */ Timer r;

    public /* synthetic */ ep(CpuGaugeCollector cpuGaugeCollector, Timer timer, int i) {
        this.p = i;
        this.q = cpuGaugeCollector;
        this.r = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Timer timer = this.r;
        CpuGaugeCollector cpuGaugeCollector = this.q;
        switch (i) {
            case 0:
                AndroidLogger androidLogger = CpuGaugeCollector.g;
                CpuMetricReading b = cpuGaugeCollector.b(timer);
                if (b != null) {
                    cpuGaugeCollector.a.add(b);
                    break;
                }
                break;
            default:
                AndroidLogger androidLogger2 = CpuGaugeCollector.g;
                CpuMetricReading b2 = cpuGaugeCollector.b(timer);
                if (b2 != null) {
                    cpuGaugeCollector.a.add(b2);
                    break;
                }
                break;
        }
    }
}
