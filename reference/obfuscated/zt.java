package defpackage;

import androidx.work.impl.WorkDatabase;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zt implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ zt(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Object obj = this.t;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (i) {
            case 0:
                DefaultScheduler defaultScheduler = (DefaultScheduler) obj4;
                TransportContext transportContext = (TransportContext) obj3;
                TransportScheduleCallback transportScheduleCallback = (TransportScheduleCallback) obj2;
                EventInternal eventInternal = (EventInternal) obj;
                Logger logger = DefaultScheduler.f;
                try {
                    TransportBackend transportBackend = defaultScheduler.c.get(transportContext.b());
                    if (transportBackend == null) {
                        String str = "Transport backend '" + transportContext.b() + "' is not registered";
                        logger.warning(str);
                        transportScheduleCallback.b(new IllegalArgumentException(str));
                    } else {
                        defaultScheduler.e.i(new hl(2, defaultScheduler, transportContext, transportBackend.a(eventInternal)));
                        transportScheduleCallback.b(null);
                    }
                    break;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    transportScheduleCallback.b(e);
                    return;
                }
            default:
                List list = (List) obj4;
                cr1 cr1Var = (cr1) obj3;
                jl jlVar = (jl) obj2;
                WorkDatabase workDatabase = (WorkDatabase) obj;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((o51) it.next()).b(cr1Var.a);
                }
                q51.b(jlVar, workDatabase, list);
                break;
        }
    }
}
