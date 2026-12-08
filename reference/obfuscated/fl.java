package defpackage;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl implements Continuation, Deferred.DeferredHandler, SynchronizationGuard.CriticalSection {
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ fl(Uploader uploader, TransportContext transportContext, long j) {
        this.q = uploader;
        this.r = transportContext;
        this.p = j;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object f(Task task) {
        return ((ConfigFetchHandler) this.q).b(task, this.p, (HashMap) this.r);
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void g(Provider provider) {
        ((CrashlyticsNativeComponent) provider.get()).c((String) this.q, this.p, (StaticSessionData) this.r);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object h() {
        Uploader uploader = (Uploader) this.q;
        uploader.c.x0(uploader.g.a() + this.p, (TransportContext) this.r);
        return null;
    }

    public /* synthetic */ fl(Object obj, long j, Object obj2) {
        this.q = obj;
        this.p = j;
        this.r = obj2;
    }
}
