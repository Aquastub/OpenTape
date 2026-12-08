package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.UUID;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class nf extends pf {
    public final /* synthetic */ int q;
    public final /* synthetic */ ir1 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ nf(ir1 ir1Var, Object obj, int i) {
        this.q = i;
        this.r = ir1Var;
        this.s = obj;
    }

    @Override // defpackage.pf
    public final void b() {
        WorkDatabase workDatabase;
        int i = this.q;
        Object obj = this.s;
        ir1 ir1Var = this.r;
        switch (i) {
            case 0:
                workDatabase = ir1Var.c;
                workDatabase.beginTransaction();
                try {
                    pf.a(ir1Var, ((UUID) obj).toString());
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    q51.b(ir1Var.b, ir1Var.c, ir1Var.e);
                    return;
                } finally {
                    workDatabase.endTransaction();
                }
            default:
                workDatabase = ir1Var.c;
                workDatabase.beginTransaction();
                try {
                    ArrayList j = ((wr1) workDatabase.workSpecDao()).j((String) obj);
                    int size = j.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = j.get(i2);
                        i2++;
                        pf.a(ir1Var, (String) obj2);
                    }
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    q51.b(ir1Var.b, workDatabase, ir1Var.e);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
        }
    }
}
