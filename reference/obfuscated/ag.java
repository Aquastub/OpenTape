package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.UUID;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ag implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public ag(View view, mp1 mp1Var, n8 n8Var, ValueAnimator valueAnimator) {
        this.p = 1;
        this.q = view;
        this.r = mp1Var;
        this.s = n8Var;
        this.t = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ur1 k;
        int i = this.p;
        Object obj = this.t;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.s;
        switch (i) {
            case 0:
                cg cgVar = (cg) ((io1) obj).q;
                sp0 sp0Var = (sp0) obj2;
                bg bgVar = (bg) obj3;
                if (bgVar != null) {
                    cgVar.O = true;
                    bgVar.b.c(false);
                    cgVar.O = false;
                }
                if (sp0Var.isEnabled() && sp0Var.hasSubMenu()) {
                    ((mp0) obj4).q(sp0Var, null, 4);
                    return;
                }
                return;
            case 1:
                ip1.h((View) obj3, (mp1) obj2, (n8) obj4);
                ((ValueAnimator) obj).start();
                return;
            default:
                f81 f81Var = (f81) obj4;
                UUID uuid = (UUID) obj3;
                String uuid2 = uuid.toString();
                cm0 e = cm0.e();
                String str = qr1.c;
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                oq oqVar = (oq) obj2;
                sb.append(oqVar);
                sb.append(")");
                e.a(str, sb.toString());
                qr1 qr1Var = (qr1) obj;
                WorkDatabase workDatabase = qr1Var.a;
                WorkDatabase workDatabase2 = qr1Var.a;
                workDatabase.beginTransaction();
                try {
                    k = ((wr1) workDatabase2.workSpecDao()).k(uuid2);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                if (k == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (k.b == 2) {
                    or1 or1Var = new or1(uuid2, oqVar);
                    y4 y4Var = (y4) workDatabase2.workProgressDao();
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) y4Var.p;
                    workDatabase_Impl.assertNotSuspendingTransaction();
                    workDatabase_Impl.beginTransaction();
                    try {
                        ((av) y4Var.q).insert(or1Var);
                        workDatabase_Impl.setTransactionSuccessful();
                        workDatabase_Impl.endTransaction();
                    } catch (Throwable th) {
                        workDatabase_Impl.endTransaction();
                        throw th;
                    }
                } else {
                    cm0.e().j(str, "Ignoring setProgressAsync(...). WorkSpec (" + uuid2 + ") is not in a RUNNING state.");
                }
                f81Var.h(null);
                workDatabase2.setTransactionSuccessful();
                return;
        }
    }

    public /* synthetic */ ag(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.p = i;
        this.t = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }
}
