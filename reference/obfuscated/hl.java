package defpackage;

import android.util.Log;
import android.widget.TextView;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import com.owner.tapee.SettingsActivity;
import com.superwall.sdk.billing.QueryProductDetailsUseCase;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class hl implements Continuation, SynchronizationGuard.CriticalSection, sh, ProductDetailsResponseListener, OnSuccessListener, th {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ hl(int i, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
    }

    @Override // defpackage.th
    public void a(String str, String str2) {
        gl glVar;
        SettingsActivity settingsActivity = (SettingsActivity) this.q;
        TextView textView = (TextView) this.r;
        String str3 = (String) this.s;
        int i = SettingsActivity.s;
        settingsActivity.m(textView, str2);
        if (!"aspect_ratio".equals(str3) || (glVar = settingsActivity.q) == null) {
            return;
        }
        glVar.run();
    }

    @Override // defpackage.sh
    public void b(int i, String str) {
        a30 a30Var = (a30) this.q;
        String[] strArr = (String[]) this.r;
        String str2 = (String) this.s;
        fu1.H(a30Var.a, new v20(a30Var, str2, str, 0), fo.s(new StringBuilder(), strArr[i], " OSD"), "osd_layout");
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object f(Task task) {
        ConfigContainer configContainer;
        int i = this.p;
        URL url = null;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (i) {
            case 0:
                ConfigRealtimeHttpClient configRealtimeHttpClient = (ConfigRealtimeHttpClient) obj3;
                Task task2 = (Task) obj2;
                Task task3 = (Task) obj;
                int[] iArr = ConfigRealtimeHttpClient.s;
                if (!task2.o()) {
                    return Tasks.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", task2.k()));
                }
                try {
                    if (!task3.o()) {
                        return Tasks.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", task3.k()));
                    }
                    try {
                        url = new URL(configRealtimeHttpClient.c(configRealtimeHttpClient.n));
                    } catch (MalformedURLException unused) {
                        Log.e("FirebaseRemoteConfig", "URL is malformed");
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    configRealtimeHttpClient.i(httpURLConnection, (String) task3.l(), ((InstallationTokenResult) task2.l()).a());
                    return Tasks.e(httpURLConnection);
                } catch (IOException e) {
                    return Tasks.d(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e));
                }
            case 1:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                if (task.o()) {
                    taskCompletionSource.d(task.l());
                } else if (task.k() != null) {
                    taskCompletionSource.c(task.k());
                } else if (atomicBoolean.getAndSet(true)) {
                    cancellationTokenSource.a();
                }
                return Tasks.e(null);
            default:
                FirebaseRemoteConfig firebaseRemoteConfig = (FirebaseRemoteConfig) obj3;
                Task task4 = (Task) obj2;
                Task task5 = (Task) obj;
                firebaseRemoteConfig.getClass();
                if (!task4.o() || task4.l() == null) {
                    return Tasks.e(Boolean.FALSE);
                }
                ConfigContainer configContainer2 = (ConfigContainer) task4.l();
                if (task5.o() && (configContainer = (ConfigContainer) task5.l()) != null && configContainer2.c.equals(configContainer.c)) {
                    return Tasks.e(Boolean.FALSE);
                }
                ConfigCacheClient configCacheClient = firebaseRemoteConfig.d;
                Executor executor = configCacheClient.a;
                return Tasks.c(new z5(1, configCacheClient, configContainer2), executor).q(executor, new l4(2, configCacheClient, configContainer2)).h(firebaseRemoteConfig.b, new j30(firebaseRemoteConfig));
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object h() {
        int i = this.p;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (i) {
            case 2:
                DefaultScheduler defaultScheduler = (DefaultScheduler) obj3;
                TransportContext transportContext = (TransportContext) obj2;
                defaultScheduler.d.C0(transportContext, (EventInternal) obj);
                defaultScheduler.a.a(transportContext, 1);
                break;
            default:
                Uploader uploader = (Uploader) obj3;
                EventStore eventStore = uploader.c;
                eventStore.t0((ArrayList) obj2);
                eventStore.x0(uploader.g.a(), (TransportContext) obj);
                break;
        }
        return null;
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        QueryProductDetailsUseCase.queryProductDetailsAsyncEnsuringOneResponse$lambda$7((AtomicBoolean) this.q, (QueryProductDetailsUseCase) this.r, (ProductDetailsResponseListener) this.s, billingResult, queryProductDetailsResult);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        RolloutsStateSubscriptionsHandler rolloutsStateSubscriptionsHandler = (RolloutsStateSubscriptionsHandler) this.q;
        Task task = (Task) this.r;
        RolloutsStateSubscriber rolloutsStateSubscriber = (RolloutsStateSubscriber) this.s;
        try {
            ConfigContainer configContainer = (ConfigContainer) task.l();
            if (configContainer != null) {
                rolloutsStateSubscriptionsHandler.c.execute(new s31(rolloutsStateSubscriber, rolloutsStateSubscriptionsHandler.b.a(configContainer), 1));
            }
        } catch (FirebaseRemoteConfigException e) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e);
        }
    }
}
