package defpackage;

import android.app.Activity;
import android.widget.TextView;
import com.google.android.gms.internal.consent_sdk.zza;
import com.google.android.gms.internal.consent_sdk.zzay;
import com.google.android.gms.internal.consent_sdk.zzbe;
import com.google.android.gms.internal.consent_sdk.zzbq;
import com.google.android.gms.internal.consent_sdk.zzbs;
import com.google.android.gms.internal.consent_sdk.zzcz;
import com.google.android.gms.internal.consent_sdk.zzg;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import defpackage.k4;
import java.util.Date;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i4 implements ConsentInformation.OnConsentInfoUpdateSuccessListener, Continuation, th {
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ i4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
        this.t = obj5;
    }

    @Override // defpackage.th
    public void a(String str, String str2) {
        a30 a30Var = (a30) this.p;
        String str3 = (String) this.q;
        TextView textView = (TextView) this.r;
        String[] strArr = (String[]) this.s;
        String[] strArr2 = (String[]) this.t;
        j20.n(str3, str);
        textView.setText(kr1.r(str, strArr, strArr2));
        a30Var.j();
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void d() {
        o4 o4Var = (o4) this.p;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.q;
        final Activity activity = (Activity) this.r;
        p4 p4Var = (p4) this.s;
        zzj zzjVar = (zzj) this.t;
        z4.h.removeCallbacks(o4Var);
        if (atomicBoolean.get()) {
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            p4Var.run();
            return;
        }
        if (zzjVar.d()) {
            zzjVar.a.b.getInt("consent_status", 0);
        }
        final k4 k4Var = new k4(zzjVar, activity, p4Var);
        zza a = zza.a(activity);
        if (a.b().a()) {
            k4Var.a(null);
            return;
        }
        ((Queue) a.d().i.get()).add(Long.valueOf(System.currentTimeMillis()));
        zzbq c = a.c();
        zzcz.a();
        UserMessagingPlatform.OnConsentFormLoadSuccessListener onConsentFormLoadSuccessListener = new UserMessagingPlatform.OnConsentFormLoadSuccessListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbo
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public final void b(ConsentForm consentForm) {
                consentForm.a(activity, k4Var);
            }
        };
        UserMessagingPlatform.OnConsentFormLoadFailureListener onConsentFormLoadFailureListener = new UserMessagingPlatform.OnConsentFormLoadFailureListener() { // from class: com.google.android.gms.internal.consent_sdk.zzbp
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public final void a(FormError formError) {
                k4.this.a(formError);
            }
        };
        c.getClass();
        zzcz.a();
        zzbs zzbsVar = (zzbs) c.c.get();
        if (zzbsVar == null) {
            onConsentFormLoadFailureListener.a(new zzg(3, "No available form can be built.").a());
            return;
        }
        zzbe zza = ((zzay) c.a.a()).b(zzbsVar).a().zza();
        zza.n = true;
        zza.b(onConsentFormLoadSuccessListener, onConsentFormLoadFailureListener);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object f(Task task) {
        ConfigFetchHandler configFetchHandler = (ConfigFetchHandler) this.p;
        Task task2 = (Task) this.q;
        Task task3 = (Task) this.r;
        Date date = (Date) this.s;
        HashMap hashMap = (HashMap) this.t;
        if (!task2.o()) {
            return Tasks.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task2.k()));
        }
        if (!task3.o()) {
            return Tasks.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task3.k()));
        }
        try {
            ConfigFetchHandler.FetchResponse a = configFetchHandler.a((String) task2.l(), ((InstallationTokenResult) task3.l()).a(), date, hashMap);
            if (a.a != 0) {
                return Tasks.e(a);
            }
            ConfigCacheClient configCacheClient = configFetchHandler.e;
            ConfigContainer configContainer = a.b;
            Executor executor = configCacheClient.a;
            return Tasks.c(new z5(1, configCacheClient, configContainer), executor).q(executor, new l4(2, configCacheClient, configContainer)).q(configFetchHandler.c, new n4(a, 5));
        } catch (FirebaseRemoteConfigException e) {
            return Tasks.d(e);
        }
    }
}
