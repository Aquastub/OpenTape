package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ez implements Runnable {
    public static final String r = cm0.i("EnqueueRunnable");
    public final vq1 p;
    public final n8 q;

    public ez(vq1 vq1Var) {
        n8 n8Var = new n8(2);
        this.p = vq1Var;
        this.q = n8Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0312 A[LOOP:4: B:78:0x017b->B:131:0x0312, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x031a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(defpackage.vq1 r60) {
        /*
            Method dump skipped, instructions count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez.a(vq1):boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        n8 n8Var = this.q;
        vq1 vq1Var = this.p;
        try {
            vq1Var.getClass();
            ir1 ir1Var = vq1Var.a;
            HashSet hashSet = new HashSet();
            hashSet.addAll(vq1Var.c);
            HashSet a = vq1.a(vq1Var);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(vq1Var.c);
                    z = false;
                    break;
                } else if (a.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + vq1Var + ")");
            }
            WorkDatabase workDatabase = ir1Var.c;
            workDatabase.beginTransaction();
            try {
                oi1.n(workDatabase, ir1Var.b, vq1Var);
                boolean a2 = a(vq1Var);
                workDatabase.setTransactionSuccessful();
                if (a2) {
                    sv0.a(ir1Var.a, RescheduleReceiver.class, true);
                    q51.b(ir1Var.b, ir1Var.c, ir1Var.e);
                }
                n8Var.L(n8.v);
            } finally {
                workDatabase.endTransaction();
            }
        } catch (Throwable th) {
            n8Var.L(new bv0(th));
        }
    }
}
