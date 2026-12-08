package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TextView;
import com.google.android.gms.common.util.BiConsumer;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.GaugeMetric;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import com.google.firebase.perf.v1.PerfMetric;
import com.google.firebase.perf.v1.TraceMetric;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.BeforeAfterView;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gl implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ gl(IUnityAdsInitializationListener iUnityAdsInitializationListener, UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        this.p = 9;
        this.q = iUnityAdsInitializationListener;
        this.s = unityAdsInitializationError;
        this.r = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr;
        String[] strArr2;
        boolean z = true;
        int i = 0;
        switch (this.p) {
            case 0:
                BiConsumer biConsumer = (BiConsumer) this.q;
                String str = (String) this.r;
                ConfigContainer configContainer = (ConfigContainer) this.s;
                Pattern pattern = ConfigGetParameterHandler.e;
                biConsumer.accept(str, configContainer);
                return;
            case 1:
                nv0 nv0Var = (nv0) this.q;
                DatePicker datePicker = (DatePicker) this.r;
                Runnable runnable = (Runnable) this.s;
                nv0Var.a();
                us1.a0(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth(), runnable);
                return;
            case 2:
                nt1 nt1Var = (nt1) this.q;
                qd qdVar = (qd) this.r;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.s;
                try {
                    p50 g = qd.g(nt1Var.a);
                    if (g == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    o50 o50Var = (o50) ((zx) g.b);
                    synchronized (o50Var.d) {
                        o50Var.f = threadPoolExecutor;
                    }
                    ((zx) g.b).a(new dy(qdVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    qdVar.x(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 3:
                InWindowPaywallHost.requestNotificationPermission$lambda$35((InWindowPaywallHost) this.q, (o80) this.r, (Activity) this.s);
                return;
            case 4:
                MainActivity mainActivity = (MainActivity) this.q;
                String str2 = (String) this.r;
                Bitmap bitmap = (Bitmap) this.s;
                byte[] bArr = MainActivity.U1;
                String str3 = bp0.a;
                if (str2 != null && bitmap != null) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(str2);
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            fileOutputStream.close();
                        } finally {
                        }
                    } catch (IOException e) {
                        oi1.L("MediaStorage", "Scrittura del PNG fallita: ".concat(str2), e);
                    }
                }
                mainActivity.runOnUiThread(new in0(mainActivity, str2, i));
                return;
            case 5:
                xo0 xo0Var = (xo0) this.q;
                String str4 = (String) this.r;
                Bitmap bitmap2 = (Bitmap) this.s;
                MainActivity mainActivity2 = xo0Var.a;
                if (mainActivity2.isFinishing() || mainActivity2.isDestroyed() || !xo0Var.c() || !str4.equals(xo0Var.h)) {
                    return;
                }
                xo0Var.d.setImageBitmap(bitmap2);
                return;
            case 6:
                OnboardingActivity onboardingActivity = (OnboardingActivity) this.q;
                Bitmap bitmap3 = (Bitmap) this.r;
                Bitmap bitmap4 = (Bitmap) this.s;
                int i2 = OnboardingActivity.L;
                if (onboardingActivity.isFinishing() || onboardingActivity.isDestroyed()) {
                    return;
                }
                BeforeAfterView beforeAfterView = onboardingActivity.v;
                beforeAfterView.p = bitmap3;
                beforeAfterView.q = bitmap4;
                beforeAfterView.c(bitmap3, beforeAfterView.r);
                beforeAfterView.c(beforeAfterView.q, beforeAfterView.s);
                beforeAfterView.invalidate();
                return;
            case 7:
                View view = (View) this.q;
                ay0 ay0Var = (ay0) this.r;
                Runnable[] runnableArr = (Runnable[]) this.s;
                if (view.isAttachedToWindow()) {
                    ay0Var.run();
                    view.postDelayed(runnableArr[0], 1000L);
                    return;
                }
                return;
            case 8:
                my0 my0Var = (my0) this.q;
                ListenableFuture listenableFuture = (ListenableFuture) this.r;
                es1 es1Var = (es1) this.s;
                try {
                    z = ((Boolean) listenableFuture.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (my0Var.k) {
                    try {
                        cr1 n = qd.n(es1Var.s);
                        String str5 = n.a;
                        if (my0Var.c(str5) == es1Var) {
                            my0Var.b(str5);
                        }
                        cm0.e().a(my0.l, my0.class.getSimpleName() + " " + str5 + " executed; reschedule = " + z);
                        ArrayList arrayList = my0Var.j;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((zz) obj).a(n, z);
                        }
                    } finally {
                    }
                }
                return;
            case 9:
                ((IUnityAdsInitializationListener) this.q).onInitializationFailed((UnityAds.UnityAdsInitializationError) this.s, (String) this.r);
                return;
            case 10:
                ((SessionManager) this.q).lambda$setApplicationContext$0((Context) this.r, (PerfSession) this.s);
                return;
            case 11:
                SettingsActivity settingsActivity = (SettingsActivity) this.q;
                View view2 = (View) this.r;
                TextView textView = (TextView) this.s;
                int i3 = SettingsActivity.s;
                String str6 = "";
                try {
                    String h = hf.h(settingsActivity);
                    Size a = TapeeApp.a(TapeeApp.v.D());
                    ArrayList j = hf.j(settingsActivity, h, a);
                    if (j.isEmpty()) {
                        strArr = new String[]{"Auto"};
                        strArr2 = new String[]{""};
                    } else {
                        int size2 = j.size();
                        strArr = new String[size2];
                        for (int i4 = 0; i4 < size2; i4++) {
                            strArr[i4] = j.get(i4) + " FPS";
                        }
                        strArr2 = hf.i(j);
                        Range k = hf.k(settingsActivity, h, a, true);
                        str6 = k.getLower() + "," + k.getUpper();
                    }
                } catch (Exception e2) {
                    Log.e("SettingsActivity", "Error populating framerates", e2);
                    strArr = new String[]{"Auto"};
                    strArr2 = new String[]{""};
                }
                String[] strArr3 = strArr;
                String r = kr1.r(str6, strArr3, strArr2);
                settingsActivity.m(textView, r.isEmpty() ? "Auto" : r);
                view2.setOnClickListener(new jq(settingsActivity, strArr3, strArr2, textView, 1));
                return;
            case 12:
                SettingsActivity settingsActivity2 = (SettingsActivity) this.q;
                TextView textView2 = (TextView) this.r;
                TextView textView3 = (TextView) this.s;
                int i5 = SettingsActivity.s;
                String D = TapeeApp.v.D();
                settingsActivity2.m(textView2, TapeeApp.b(D));
                textView3.setText(SettingsActivity.l(D));
                return;
            case 13:
                TransportManager transportManager = (TransportManager) this.q;
                GaugeMetric gaugeMetric = (GaugeMetric) this.r;
                ApplicationProcessState applicationProcessState = (ApplicationProcessState) this.s;
                AndroidLogger androidLogger = TransportManager.G;
                PerfMetric.Builder n2 = PerfMetric.n();
                n2.i(gaugeMetric);
                transportManager.d(n2, applicationProcessState);
                return;
            case 14:
                TransportManager transportManager2 = (TransportManager) this.q;
                TraceMetric traceMetric = (TraceMetric) this.r;
                ApplicationProcessState applicationProcessState2 = (ApplicationProcessState) this.s;
                AndroidLogger androidLogger2 = TransportManager.G;
                PerfMetric.Builder n3 = PerfMetric.n();
                n3.k(traceMetric);
                transportManager2.d(n3, applicationProcessState2);
                return;
            case 15:
                TransportManager transportManager3 = (TransportManager) this.q;
                NetworkRequestMetric networkRequestMetric = (NetworkRequestMetric) this.r;
                ApplicationProcessState applicationProcessState3 = (ApplicationProcessState) this.s;
                AndroidLogger androidLogger3 = TransportManager.G;
                transportManager3.getClass();
                PerfMetric.Builder n4 = PerfMetric.n();
                n4.j(networkRequestMetric);
                transportManager3.d(n4, applicationProcessState3);
                return;
            case 16:
                UnityAds.show$lambda$16$lambda$15$lambda$14((IUnityAdsShowListener) this.q, (String) this.r, (Throwable) this.s);
                return;
            default:
                UnityAds.load$lambda$22$lambda$21$lambda$20((IUnityAdsLoadListener) this.q, (String) this.r, (Throwable) this.s);
                return;
        }
    }

    public /* synthetic */ gl(int i, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
    }
}
