package defpackage;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.sun.jna.Structure;
import java.nio.charset.Charset;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class np implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ np(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        List lambda$getFieldList$0;
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                CrashlyticsReport.Session.Event event = (CrashlyticsReport.Session.Event) obj2;
                Charset charset = CrashlyticsReportPersistence.e;
                CrashlyticsReport.Session.Event.Builder h = event.h();
                CrashlyticsReport.Session.Event.Application.Builder i2 = event.b().i();
                CrashlyticsReport.Session.Event.Application.Execution.Builder h2 = event.b().f().h();
                h2.e((CrashlyticsReport.ProfilingManagerInfo) obj);
                i2.f(h2.a());
                h.b(i2.a());
                return h.a();
            default:
                lambda$getFieldList$0 = Structure.lambda$getFieldList$0((Class) obj2, (Class) obj);
                return lambda$getFieldList$0;
        }
    }
}
