package defpackage;

import android.os.Trace;
import android.widget.TextView;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.ump.ConsentInformation;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.owner.tapee.MainActivity;
import com.owner.tapee.SettingsActivity;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.permissions.PermissionRequestActivityKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4 implements ConsentInformation.OnConsentInfoUpdateSuccessListener, ComponentFactory, SuccessContinuation, Continuation, th, a3, Deferred.DeferredHandler, sh, SynchronizationGuard.CriticalSection {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ l4(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.th
    public void a(String str, String str2) {
        int i = this.p;
        Object obj = this.r;
        Object obj2 = this.q;
        switch (i) {
            case 6:
                ((s20) obj).accept(str);
                ((a30) obj2).j();
                break;
            default:
                int i2 = SettingsActivity.s;
                ((SettingsActivity) obj2).m((TextView) obj, str2);
                break;
        }
    }

    @Override // defpackage.sh
    public void b(int i, String str) {
        SettingsActivity settingsActivity = (SettingsActivity) this.q;
        ms msVar = (ms) this.r;
        int i2 = SettingsActivity.s;
        fu1.G(settingsActivity, msVar, new p4(24, settingsActivity, str));
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object c(ComponentContainer componentContainer) {
        String str = (String) this.q;
        Component component = (Component) this.r;
        try {
            Trace.beginSection(str);
            return component.f.c(componentContainer);
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void d() {
        ConsentInformation consentInformation = (ConsentInformation) this.q;
        MainActivity mainActivity = (MainActivity) this.r;
        if (consentInformation.a()) {
            z4.d(mainActivity.getApplicationContext());
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task e(Object obj) {
        ConfigCacheClient configCacheClient = (ConfigCacheClient) this.q;
        ConfigContainer configContainer = (ConfigContainer) this.r;
        HashMap hashMap = ConfigCacheClient.d;
        synchronized (configCacheClient) {
            configCacheClient.c = Tasks.e(configContainer);
        }
        return Tasks.e(configContainer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #10 {all -> 0x0056, blocks: (B:42:0x003f, B:45:0x0042, B:46:0x0043, B:50:0x005f, B:52:0x00d0, B:54:0x00d4, B:57:0x00d7, B:85:0x00db, B:86:0x00dc, B:56:0x00d5), top: B:4:0x001b, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00dc A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #10 {all -> 0x0056, blocks: (B:42:0x003f, B:45:0x0042, B:46:0x0043, B:50:0x005f, B:52:0x00d0, B:54:0x00d4, B:57:0x00d7, B:85:0x00db, B:86:0x00dc, B:56:0x00d5), top: B:4:0x001b, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [com.google.android.gms.tasks.Task] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v53, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v64 */
    @Override // com.google.android.gms.tasks.Continuation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(com.google.android.gms.tasks.Task r14) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4.f(com.google.android.gms.tasks.Task):java.lang.Object");
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void g(Provider provider) {
        Deferred.DeferredHandler deferredHandler = (Deferred.DeferredHandler) this.q;
        Deferred.DeferredHandler deferredHandler2 = (Deferred.DeferredHandler) this.r;
        deferredHandler.g(provider);
        deferredHandler2.g(provider);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object h() {
        int i = this.p;
        Object obj = this.r;
        Uploader uploader = (Uploader) this.q;
        switch (i) {
            case 12:
                uploader.c.U((ArrayList) obj);
                break;
            default:
                Iterator it = ((HashMap) obj).entrySet().iterator();
                while (it.hasNext()) {
                    uploader.i.k(((Integer) r2.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.a3
    public void onActivityResult(Object obj) {
        int i = this.p;
        Object obj2 = this.r;
        w11 w11Var = (w11) this.q;
        switch (i) {
            case 7:
                InWindowPaywallHost.launchCheckout$lambda$31(w11Var, (InWindowPaywallHost) obj2, ((Integer) obj).intValue());
                break;
            default:
                PermissionRequestActivityKt.requestPermissionFrom$lambda$0(w11Var, (o80) obj2, ((Boolean) obj).booleanValue());
                break;
        }
    }
}
