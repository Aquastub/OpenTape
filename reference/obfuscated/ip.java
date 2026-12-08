package defpackage;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ip implements Callable {
    public final /* synthetic */ CrashlyticsCore a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;

    public /* synthetic */ ip(CrashlyticsCore crashlyticsCore, long j, String str) {
        this.a = crashlyticsCore;
        this.b = j;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        final CrashlyticsCore crashlyticsCore = this.a;
        CrashlyticsWorker crashlyticsWorker = crashlyticsCore.o.b;
        final long j = this.b;
        final String str = this.c;
        return crashlyticsWorker.a(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.e
            @Override // java.lang.Runnable
            public final void run() {
                CrashlyticsController crashlyticsController = CrashlyticsCore.this.g;
                CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = crashlyticsController.n;
                if (crashlyticsUncaughtExceptionHandler == null || !crashlyticsUncaughtExceptionHandler.e.get()) {
                    crashlyticsController.i.c(j, str);
                }
            }
        });
    }
}
