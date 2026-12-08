package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class of extends pf {
    public final /* synthetic */ ir1 q;

    public of(ir1 ir1Var) {
        this.q = ir1Var;
    }

    @Override // defpackage.pf
    public final void b() {
        ir1 ir1Var = this.q;
        WorkDatabase workDatabase = ir1Var.c;
        workDatabase.beginTransaction();
        try {
            ArrayList i = ((wr1) workDatabase.workSpecDao()).i();
            int size = i.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                pf.a(ir1Var, (String) obj);
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }
}
