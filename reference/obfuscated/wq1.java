package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wq1 {
    public static WorkDatabase a(Context context, Executor executor, qi qiVar, boolean z) {
        t31 p;
        context.getClass();
        executor.getClass();
        qiVar.getClass();
        if (z) {
            p = new t31(context, WorkDatabase.class, null);
            p.j = true;
        } else {
            p = us1.p(context, WorkDatabase.class, "androidx.work.workdb");
            p.i = new n4(context, 25);
        }
        p.g = executor;
        p.d.add(new oi(qiVar));
        p.a(sq0.h);
        p.a(new w21(context, 2, 3));
        p.a(sq0.i);
        p.a(sq0.j);
        p.a(new w21(context, 5, 6));
        p.a(sq0.k);
        p.a(sq0.l);
        p.a(sq0.m);
        p.a(new w21(context));
        p.a(new w21(context, 10, 11));
        p.a(sq0.d);
        p.a(sq0.e);
        p.a(sq0.f);
        p.a(sq0.g);
        p.l = false;
        p.m = true;
        return (WorkDatabase) p.b();
    }
}
