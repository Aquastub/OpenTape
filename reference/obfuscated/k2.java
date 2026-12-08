package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import androidx.work.Worker;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class k2 implements Runnable {
    public final /* synthetic */ int p;
    public Object q;
    public final Object r;

    public /* synthetic */ k2(int i, Object obj, Object obj2) {
        this.p = i;
        this.r = obj;
        this.q = obj2;
    }

    private final void a() {
        ur1 ur1Var;
        my0 my0Var = ((nd1) this.r).p.f;
        String str = (String) this.q;
        synchronized (my0Var.k) {
            try {
                es1 c = my0Var.c(str);
                ur1Var = c != null ? c.s : null;
            } finally {
            }
        }
        if (ur1Var == null || !ur1Var.b()) {
            return;
        }
        synchronized (((nd1) this.r).r) {
            ((nd1) this.r).u.put(qd.n(ur1Var), ur1Var);
            nd1 nd1Var = (nd1) this.r;
            ((nd1) this.r).v.put(qd.n(ur1Var), uq1.a(nd1Var.w, ur1Var, ((lr1) nd1Var.q).b, nd1Var));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        kp0 kp0Var;
        int i = 0;
        switch (this.p) {
            case 0:
                i2 i2Var = (i2) this.q;
                m2 m2Var = (m2) this.r;
                mp0 mp0Var = m2Var.r;
                if (mp0Var != null && (kp0Var = mp0Var.e) != null) {
                    kp0Var.i(mp0Var);
                }
                View view = (View) m2Var.w;
                if (view != null && view.getWindowToken() != null) {
                    if (!i2Var.b()) {
                        if (i2Var.e != null) {
                            i2Var.d(0, 0, false, false);
                        }
                    }
                    m2Var.H = i2Var;
                }
                m2Var.J = null;
                return;
            case 1:
                ((w2) this.q).p = this.r;
                return;
            case 2:
                ((Application) this.q).unregisterActivityLifecycleCallbacks((w2) this.r);
                return;
            case 3:
                Object obj = this.r;
                Object obj2 = this.q;
                try {
                    Method method = x2.d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        x2.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case 4:
                u70 u70Var = (u70) this.q;
                Typeface typeface = (Typeface) this.r;
                zu0 zu0Var = (zu0) u70Var.q;
                if (zu0Var != null) {
                    zu0Var.a0(typeface);
                    return;
                }
                return;
            case 5:
                ((zp) this.r).q.d((Bundle) this.q);
                return;
            case 6:
                ArrayList arrayList = (ArrayList) this.q;
                ja1 ja1Var = (ja1) this.r;
                if (arrayList.contains(ja1Var)) {
                    arrayList.remove(ja1Var);
                    ev.a(ja1Var.c.W, ja1Var.a);
                    return;
                }
                return;
            case 7:
                cm0 e2 = cm0.e();
                String str = qu.e;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                ur1 ur1Var = (ur1) this.q;
                sb.append(ur1Var.a);
                e2.a(str, sb.toString());
                ((qu) this.r).a.c(ur1Var);
                return;
            case 8:
                ((AdListener) this.q).onError((Ad) this.r, new AdError(-1, "Can't load Audience Network Dex. Please, check that audience_network folder is inside of assets folder."));
                return;
            case 9:
                break;
            case 10:
                ((r50) this.q).accept(this.r);
                return;
            case 11:
                ((tf) this.r).B((b00) this.q);
                return;
            case 12:
                try {
                    ((Runnable) this.r).run();
                    synchronized (((d71) this.q).t) {
                        ((d71) this.q).a();
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (((d71) this.q).t) {
                        ((d71) this.q).a();
                        throw th2;
                    }
                }
            case 13:
                a();
                return;
            case 14:
                if (((zq1) this.r).p.p instanceof n) {
                    return;
                }
                try {
                    a60 a60Var = (a60) ((f81) this.q).get();
                    if (a60Var == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((zq1) this.r).r.c + ") but did not provide ForegroundInfo");
                    }
                    cm0.e().a(zq1.v, "Updating notification for " + ((zq1) this.r).r.c);
                    zq1 zq1Var = (zq1) this.r;
                    f81 f81Var = zq1Var.p;
                    br1 br1Var = zq1Var.t;
                    Context context = zq1Var.q;
                    UUID id = zq1Var.s.getId();
                    br1Var.getClass();
                    f81 f81Var2 = new f81();
                    br1Var.a.a(new ar1(br1Var, f81Var2, id, a60Var, context));
                    f81Var.j(f81Var2);
                    return;
                } catch (Throwable th3) {
                    ((zq1) this.r).p.i(th3);
                    return;
                }
            case 15:
                f81 f81Var3 = (f81) this.q;
                try {
                    f81Var3.h(((Worker) this.r).getForegroundInfo());
                    return;
                } catch (Throwable th4) {
                    f81Var3.i(th4);
                    return;
                }
            case 16:
                if (((es1) this.r).F.p instanceof n) {
                    return;
                }
                try {
                    ((ListenableFuture) this.q).get();
                    cm0.e().a(es1.H, "Starting work for " + ((es1) this.r).s.c);
                    es1 es1Var = (es1) this.r;
                    es1Var.F.j(es1Var.t.startWork());
                    return;
                } catch (Throwable th5) {
                    ((es1) this.r).F.i(th5);
                    return;
                }
            case 17:
                String str2 = (String) this.q;
                es1 es1Var2 = (es1) this.r;
                ur1 ur1Var2 = es1Var2.s;
                try {
                    try {
                        kl0 kl0Var = (kl0) es1Var2.F.get();
                        if (kl0Var == null) {
                            cm0.e().b(es1.H, ur1Var2.c + " returned a null result. Treating it as a failure.");
                        } else {
                            cm0.e().a(es1.H, ur1Var2.c + " returned a " + kl0Var + ".");
                            es1Var2.v = kl0Var;
                        }
                    } catch (Throwable th6) {
                        es1Var2.b();
                        throw th6;
                    }
                } catch (InterruptedException e3) {
                    e = e3;
                    cm0.e().c(es1.H, str2 + " failed because it threw an exception/error", e);
                } catch (CancellationException e4) {
                    cm0 e5 = cm0.e();
                    String str3 = es1.H;
                    String str4 = str2 + " was cancelled";
                    if (e5.a <= 4) {
                        Log.i(str3, str4, e4);
                    }
                } catch (ExecutionException e6) {
                    e = e6;
                    cm0.e().c(es1.H, str2 + " failed because it threw an exception/error", e);
                }
                es1Var2.b();
                return;
            default:
                wa.i((WebView) this.q, (String) this.r);
                return;
        }
        while (true) {
            try {
                ((Runnable) this.q).run();
            } catch (Throwable th7) {
                vs.P(vy.p, th7);
            }
            Runnable Y = ((ck0) this.r).Y();
            if (Y == null) {
                return;
            }
            try {
                this.q = Y;
                i++;
                if (i >= 16) {
                    ck0 ck0Var = (ck0) this.r;
                    if (ef0.z0(ck0Var.r, ck0Var)) {
                        ck0 ck0Var2 = (ck0) this.r;
                        ef0.y0(ck0Var2.r, ck0Var2, this);
                        return;
                    }
                }
            } catch (Throwable th8) {
                ck0 ck0Var3 = (ck0) this.r;
                synchronized (ck0Var3.u) {
                    ck0.v.decrementAndGet(ck0Var3);
                    throw th8;
                }
            }
        }
    }

    public /* synthetic */ k2(int i, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.q = obj2;
        this.r = obj3;
    }

    public /* synthetic */ k2(int i, Object obj, Object obj2, boolean z) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }
}
