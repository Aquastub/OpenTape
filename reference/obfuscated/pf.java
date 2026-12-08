package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class pf implements Runnable {
    public final n8 p = new n8(2);

    public static void a(ir1 ir1Var, String str) {
        es1 b;
        WorkDatabase workDatabase = ir1Var.c;
        vr1 workSpecDao = workDatabase.workSpecDao();
        zu dependencyDao = workDatabase.dependencyDao();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            wr1 wr1Var = (wr1) workSpecDao;
            int h = wr1Var.h(str2);
            if (h != 3 && h != 4) {
                WorkDatabase_Impl workDatabase_Impl = wr1Var.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                sd1 sd1Var = wr1Var.e;
                zc1 acquire = sd1Var.acquire();
                if (str2 == null) {
                    acquire.y0(1);
                } else {
                    acquire.a0(1, str2);
                }
                workDatabase_Impl.beginTransaction();
                try {
                    acquire.v();
                    workDatabase_Impl.setTransactionSuccessful();
                } finally {
                    workDatabase_Impl.endTransaction();
                    sd1Var.release(acquire);
                }
            }
            linkedList.addAll(((n8) dependencyDao).C(str2));
        }
        my0 my0Var = ir1Var.f;
        synchronized (my0Var.k) {
            cm0.e().a(my0.l, "Processor cancelling " + str);
            my0Var.i.add(str);
            b = my0Var.b(str);
        }
        my0.d(str, b, 1);
        Iterator it = ir1Var.e.iterator();
        while (it.hasNext()) {
            ((o51) it.next()).b(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        n8 n8Var = this.p;
        try {
            b();
            n8Var.L(n8.v);
        } catch (Throwable th) {
            n8Var.L(new bv0(th));
        }
    }
}
