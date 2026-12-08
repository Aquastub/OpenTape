package defpackage;

import android.text.Editable;
import android.util.Log;
import android.view.View;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.datatransport.TransportRegistrar;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.SplashActivity;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class w31 implements Continuation, rh, bu0, OnSuccessListener, TextInputLayout.LengthCounter, TransportScheduleCallback, ComponentFactory {
    public static final w31 q = new w31(16);
    public static final w31 r = new w31(17);
    public static final w31 s = new w31(18);
    public static final w31 t = new w31(19);
    public static final w31 u = new w31(20);
    public final /* synthetic */ int p;

    public /* synthetic */ w31(int i) {
        this.p = i;
    }

    public static /* synthetic */ void d() {
        throw new IllegalStateException();
    }

    public static void e(int i) {
        throw new lh0(ev.m(i, "An unknown field for index "));
    }

    public static /* synthetic */ void g(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void h(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void k(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3, Throwable th) {
        throw new Error(str + obj + obj2 + obj3, th);
    }

    public static /* synthetic */ void n(Throwable th) {
        throw new IllegalStateException(th);
    }

    public static /* synthetic */ void o() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void r(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // com.google.android.material.textfield.TextInputLayout.LengthCounter
    public int a(Editable editable) {
        int[][] iArr = TextInputLayout.R0;
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object c(ComponentContainer componentContainer) {
        TransportFactory lambda$getComponents$0;
        TransportFactory lambda$getComponents$1;
        TransportFactory lambda$getComponents$2;
        switch (this.p) {
            case 22:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(componentContainer);
                return lambda$getComponents$0;
            case 23:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(componentContainer);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(componentContainer);
                return lambda$getComponents$2;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object f(Task task) {
        boolean z;
        boolean o = task.o();
        Logger logger = Logger.a;
        if (o) {
            CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = (CrashlyticsReportWithSessionId) task.l();
            logger.b("Crashlytics report successfully enqueued to DataTransport: " + crashlyticsReportWithSessionId.c(), null);
            File b = crashlyticsReportWithSessionId.b();
            if (b.delete()) {
                logger.b("Deleted report file: " + b.getPath(), null);
            } else {
                logger.f("Crashlytics could not delete report file: " + b.getPath(), null);
            }
            z = true;
        } else {
            logger.f("Crashlytics report could not be enqueued to DataTransport", task.k());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.rh
    public boolean j(String str) {
        int i = SettingsActivity.s;
        return ("sd".equals(str) || dy0.h("high_resolution")) ? false : true;
    }
    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        // No external paywall identity synchronization.
    }
    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        le0 insets = hq1Var.a.h(192);
        view.setPadding(0, 0, insets.c, insets.d);
        return hq1Var;
    }

    public /* synthetic */ w31(Object obj, int i) {
        this.p = i;
    }

    @Override // com.google.android.datatransport.TransportScheduleCallback
    public void b(Exception exc) {
    }
}
