package defpackage;

import android.os.Looper;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.a;
import com.android.billingclient.api.q;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzp;
import defpackage.st1;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class st1 implements BillingClientStateListener {
    public final /* synthetic */ zzp p;
    public final /* synthetic */ a q;

    public st1(a aVar, zzp zzpVar) {
        this.p = zzpVar;
        Objects.requireNonNull(aVar);
        this.q = aVar;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
        zzc.i("BillingClient", "Reconnection attempt failed.");
        try {
            this.p.a(q.j);
        } catch (Throwable th) {
            zzc.k("BillingClient", "Exception setting completer.", th);
        }
        a aVar = this.q;
        if (aVar.K != null) {
            Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.zzbt
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        st1.this.q.K.onBillingServiceDisconnected();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.k("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                aVar.e.post(runnable);
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(final BillingResult billingResult) {
        zzc.i("BillingClient", "Reconnection finished with result: " + billingResult.getResponseCode());
        try {
            this.p.a(billingResult);
        } catch (Throwable th) {
            zzc.k("BillingClient", "Exception setting completer.", th);
        }
        a aVar = this.q;
        if (aVar.K != null) {
            Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.zzbu
                @Override // java.lang.Runnable
                public final void run() {
                    st1 st1Var = st1.this;
                    try {
                        st1Var.q.K.onBillingSetupFinished(billingResult);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.k("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                aVar.e.post(runnable);
            }
        }
    }
}
