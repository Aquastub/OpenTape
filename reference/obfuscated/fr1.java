package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.impl.WorkDatabase_Impl;
import com.android.billingclient.api.BillingResult;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjj;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzka;
import com.google.android.gms.internal.play_billing.zzkd;
import com.google.android.gms.internal.play_billing.zzke;
import com.google.android.gms.internal.play_billing.zzkg;
import com.google.android.gms.internal.play_billing.zzko;
import com.google.android.gms.internal.play_billing.zzkt;
import com.google.android.gms.internal.play_billing.zzku;
import com.google.android.gms.internal.play_billing.zzkw;
import com.google.android.gms.internal.play_billing.zzld;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzlk;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fr1 implements yr1, bu1 {
    public Object b;
    public final Object c;

    public fr1(Context context, zzkg zzkgVar) {
        uk ukVar = new uk();
        try {
            TransportRuntime.b(context);
            ukVar.q = TransportRuntime.a().c(CCTDestination.e).a("PLAY_BILLING_LIBRARY", new Encoding("proto"), new Transformer() { // from class: com.android.billingclient.api.zzds
                @Override // com.google.android.datatransport.Transformer
                public final Object apply(Object obj) {
                    return ((zzkw) obj).b();
                }
            });
        } catch (Throwable unused) {
            ukVar.p = true;
        }
        this.c = ukVar;
        this.b = zzkgVar;
    }

    public ArrayList a(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        z31 j = z31.j(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            j.y0(1);
        } else {
            j.a0(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.isNull(0) ? null : query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            j.k();
        }
    }

    public void b(xa1 xa1Var, t9 t9Var) {
        ((he1) this.c).a(new km((my0) this.b, xa1Var, t9Var));
    }

    public void c(xa1 xa1Var, int i) {
        xa1Var.getClass();
        ((he1) this.c).a(new fb1((my0) this.b, xa1Var, false, i));
    }

    public void d(zzjl zzjlVar) {
        try {
            o(zzjlVar, (zzkg) this.b);
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void e(zzjl zzjlVar, int i) {
        try {
            zzke zzkeVar = (zzke) ((zzkg) this.b).l();
            zzkeVar.d();
            zzkg.E((zzkg) zzkeVar.q, i);
            this.b = (zzkg) zzkeVar.c();
            d(zzjlVar);
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void f(zzjl zzjlVar, int i, long j) {
        try {
            zzke zzkeVar = (zzke) ((zzkg) this.b).l();
            zzkeVar.d();
            zzkg.E((zzkg) zzkeVar.q, i);
            zzkg zzkgVar = (zzkg) zzkeVar.c();
            this.b = zzkgVar;
            if (j != 0) {
                zzke zzkeVar2 = (zzke) zzkgVar.l();
                zzkeVar2.j(j);
                zzkgVar = (zzkg) zzkeVar2.c();
            }
            o(zzjlVar, zzkgVar);
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void g(zzjl zzjlVar, long j, boolean z) {
        try {
            zzjj zzjjVar = (zzjj) zzjlVar.l();
            zzko zzkoVar = (zzko) zzjlVar.w().l();
            zzkoVar.d();
            zzkt.s((zzkt) zzkoVar.q, z);
            zzjjVar.d();
            zzjl.r((zzjl) zzjjVar.q, (zzkt) zzkoVar.c());
            zzjl zzjlVar2 = (zzjl) zzjjVar.c();
            zzkg zzkgVar = (zzkg) this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.l();
                zzkeVar.j(j);
                zzkgVar = (zzkg) zzkeVar.c();
            }
            o(zzjlVar2, zzkgVar);
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void h(zzjl zzjlVar, int i, long j, boolean z) {
        try {
            zzke zzkeVar = (zzke) ((zzkg) this.b).l();
            zzkeVar.d();
            zzkg.E((zzkg) zzkeVar.q, i);
            this.b = (zzkg) zzkeVar.c();
            zzjj zzjjVar = (zzjj) zzjlVar.l();
            zzko zzkoVar = (zzko) zzjlVar.w().l();
            zzkoVar.d();
            zzkt.s((zzkt) zzkoVar.q, z);
            zzjjVar.d();
            zzjl.r((zzjl) zzjjVar.q, (zzkt) zzkoVar.c());
            zzjl zzjlVar2 = (zzjl) zzjjVar.c();
            zzkg zzkgVar = (zzkg) this.b;
            if (j != 0) {
                zzke zzkeVar2 = (zzke) zzkgVar.l();
                zzkeVar2.j(j);
                zzkgVar = (zzkg) zzkeVar2.c();
            }
            o(zzjlVar2, zzkgVar);
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void i(zzjp zzjpVar, long j, boolean z) {
        try {
            zzjn zzjnVar = (zzjn) zzjpVar.l();
            zzko zzkoVar = (zzko) zzjpVar.t().l();
            zzkoVar.d();
            zzkt.s((zzkt) zzkoVar.q, z);
            zzjnVar.d();
            zzjp.w((zzjp) zzjnVar.q, (zzkt) zzkoVar.c());
            zzjp zzjpVar2 = (zzjp) zzjnVar.c();
            zzkg zzkgVar = (zzkg) this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.l();
                zzkeVar.j(j);
                zzkgVar = (zzkg) zzkeVar.c();
            }
            p(zzjpVar2, zzkgVar);
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void j(zzjx zzjxVar) {
        try {
            zzku t = zzkw.t();
            t.f((zzkg) this.b);
            t.d();
            zzkw.w((zzkw) t.q, zzjxVar);
            ((uk) this.c).n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void k(BillingResult billingResult, long j) {
        try {
            zzka r = zzkd.r();
            r.d();
            zzkd.w((zzkd) r.q, 4);
            zzjz zzjzVar = zzjz.IN_APP_BILLING_RESULT_UPDATE_ACTION;
            r.d();
            zzkd.s((zzkd) r.q, zzjzVar);
            if (billingResult != null) {
                zzjq s = zzju.s();
                s.i(billingResult.getResponseCode());
                String debugMessage = billingResult.getDebugMessage();
                s.d();
                zzju.u((zzju) s.q, debugMessage);
                r.d();
                zzkd.t((zzkd) r.q, (zzju) s.c());
            }
            zzku t = zzkw.t();
            zzkg zzkgVar = (zzkg) this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.l();
                zzkeVar.j(j);
                zzkgVar = (zzkg) zzkeVar.c();
            }
            t.f(zzkgVar);
            t.d();
            zzkw.x((zzkw) t.q, (zzkd) r.c());
            ((uk) this.c).n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void l(zzld zzldVar) {
        try {
            zzku t = zzkw.t();
            t.f((zzkg) this.b);
            zzka r = zzkd.r();
            r.d();
            zzkd.u((zzkd) r.q);
            r.d();
            zzkd.w((zzkd) r.q, 2);
            r.d();
            zzkd.v((zzkd) r.q, zzldVar);
            t.d();
            zzkw.x((zzkw) t.q, (zzkd) r.c());
            ((uk) this.c).n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void m(zzlg zzlgVar) {
        try {
            uk ukVar = (uk) this.c;
            zzku t = zzkw.t();
            t.f((zzkg) this.b);
            t.d();
            zzkw.r((zzkw) t.q, zzlgVar);
            ukVar.n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void n(zzlk zzlkVar) {
        if (zzlkVar == null) {
            return;
        }
        try {
            zzku t = zzkw.t();
            t.f((zzkg) this.b);
            t.d();
            zzkw.s((zzkw) t.q, zzlkVar);
            ((uk) this.c).n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void o(zzjl zzjlVar, zzkg zzkgVar) {
        if (zzjlVar == null) {
            return;
        }
        try {
            zzku t = zzkw.t();
            t.f(zzkgVar);
            t.d();
            zzkw.u((zzkw) t.q, zzjlVar);
            ((uk) this.c).n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public void p(zzjp zzjpVar, zzkg zzkgVar) {
        if (zzjpVar == null) {
            return;
        }
        try {
            zzku t = zzkw.t();
            t.f(zzkgVar);
            t.d();
            zzkw.v((zzkw) t.q, zzjpVar);
            ((uk) this.c).n((zzkw) t.c());
        } catch (Throwable th) {
            zzc.k("BillingLogger", "Unable to log.", th);
        }
    }

    public fr1(t9 t9Var) {
        this.c = t9Var;
    }

    public fr1() {
        dp1 dp1Var = new dp1();
        this.b = dp1Var;
        this.c = new dp1(dp1Var, 3);
    }

    public fr1(WorkDatabase_Impl workDatabase_Impl) {
        this.b = workDatabase_Impl;
        this.c = new av(workDatabase_Impl, 6);
        new sd1(workDatabase_Impl, 20);
    }

    public fr1(my0 my0Var, he1 he1Var) {
        my0Var.getClass();
        he1Var.getClass();
        this.b = my0Var;
        this.c = he1Var;
    }
}
