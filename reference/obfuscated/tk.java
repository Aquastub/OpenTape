package defpackage;

import com.google.firebase.inject.Provider;
import com.google.firebase.perf.session.gauges.CpuGaugeCollector;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.session.gauges.MemoryGaugeCollector;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk implements Provider {
    public final /* synthetic */ int a;

    public /* synthetic */ tk(int i) {
        this.a = i;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        CpuGaugeCollector lambda$new$0;
        MemoryGaugeCollector lambda$new$1;
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return Executors.newSingleThreadScheduledExecutor();
            case 2:
                lambda$new$0 = GaugeManager.lambda$new$0();
                return lambda$new$0;
            case 3:
                lambda$new$1 = GaugeManager.lambda$new$1();
                return lambda$new$1;
            default:
                Random random = RemoteConfigComponent.j;
            case 4:
                return null;
        }
    }
}
