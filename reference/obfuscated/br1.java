package defpackage;

import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class br1 {
    public final he1 a;
    public final my0 b;
    public final vr1 c;

    static {
        cm0.i("WMFgUpdater");
    }

    public br1(WorkDatabase workDatabase, my0 my0Var, lr1 lr1Var) {
        this.b = my0Var;
        this.a = lr1Var;
        this.c = workDatabase.workSpecDao();
    }
}
