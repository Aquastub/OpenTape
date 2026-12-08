package defpackage;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.session.gauges.MemoryGaugeCollector;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.AndroidMemoryReading;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ip0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ MemoryGaugeCollector q;
    public final /* synthetic */ Timer r;

    public /* synthetic */ ip0(MemoryGaugeCollector memoryGaugeCollector, Timer timer, int i) {
        this.p = i;
        this.q = memoryGaugeCollector;
        this.r = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Timer timer = this.r;
        MemoryGaugeCollector memoryGaugeCollector = this.q;
        switch (i) {
            case 0:
                AndroidLogger androidLogger = MemoryGaugeCollector.f;
                AndroidMemoryReading b = memoryGaugeCollector.b(timer);
                if (b != null) {
                    memoryGaugeCollector.b.add(b);
                    break;
                }
                break;
            default:
                AndroidLogger androidLogger2 = MemoryGaugeCollector.f;
                AndroidMemoryReading b2 = memoryGaugeCollector.b(timer);
                if (b2 != null) {
                    memoryGaugeCollector.b.add(b2);
                    break;
                }
                break;
        }
    }
}
