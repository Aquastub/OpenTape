package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class q51 {
    public static final String a = cm0.i("Schedulers");

    public static void a(wr1 wr1Var, hz0 hz0Var, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            hz0Var.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wr1Var.l(currentTimeMillis, ((ur1) obj).a);
            }
        }
    }

    public static void b(jl jlVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        vr1 workSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            wr1 wr1Var = (wr1) workSpecDao;
            ArrayList e = wr1Var.e();
            a(wr1Var, jlVar.c, e);
            ArrayList d = wr1Var.d(jlVar.j);
            a(wr1Var, jlVar.c, d);
            d.addAll(e);
            ArrayList c = wr1Var.c();
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (d.size() > 0) {
                ur1[] ur1VarArr = (ur1[]) d.toArray(new ur1[d.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    o51 o51Var = (o51) it.next();
                    if (o51Var.e()) {
                        o51Var.c(ur1VarArr);
                    }
                }
            }
            if (c.size() > 0) {
                ur1[] ur1VarArr2 = (ur1[]) c.toArray(new ur1[c.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    o51 o51Var2 = (o51) it2.next();
                    if (!o51Var2.e()) {
                        o51Var2.c(ur1VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }
}
