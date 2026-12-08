package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import com.android.billingclient.api.p;
import com.android.billingclient.api.q;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzdd;
import com.google.android.gms.internal.play_billing.zzjs;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yt1 implements zzdd {
    public static HandlerThread e;
    public static Handler f;
    public final int a;
    public Object b;
    public final Object c;
    public final Object d;

    public yt1() {
        this.b = new SparseIntArray[9];
        this.c = new ArrayList();
        this.d = new q70(this);
        this.a = 1;
    }

    public void a(Throwable th) {
        boolean z = th instanceof TimeoutException;
        p pVar = (p) this.d;
        if (z) {
            pVar.Z(28, q.F, zzjs.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            zzc.k("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            pVar.Z(28, q.F, zzjs.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            zzc.k("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public yt1(p pVar, int i, en enVar, Runnable runnable) {
        this.a = i;
        this.b = enVar;
        this.c = runnable;
        this.d = pVar;
    }

    public yt1(int i, cd cdVar, jo joVar, t30 t30Var) {
        this.b = t30Var;
        this.a = i;
        this.c = cdVar;
        this.d = joVar;
    }

    public yt1(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = i;
        this.d = str;
        this.b = arrayList;
        this.c = arrayList2;
    }
}
