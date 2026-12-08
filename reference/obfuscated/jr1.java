package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jr1 extends e90 implements w80 {
    public static final jr1 p = new jr1(6, kr1.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // defpackage.w80
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        jl jlVar = (jl) obj2;
        he1 he1Var = (he1) obj3;
        WorkDatabase workDatabase = (WorkDatabase) obj4;
        eh1 eh1Var = (eh1) obj5;
        my0 my0Var = (my0) obj6;
        context.getClass();
        jlVar.getClass();
        he1Var.getClass();
        workDatabase.getClass();
        eh1Var.getClass();
        String str = q51.a;
        ud1 ud1Var = new ud1(context, workDatabase, jlVar);
        sv0.a(context, SystemJobService.class, true);
        cm0.e().a(q51.a, "Created SystemJobScheduler and enabled SystemJobService");
        return gj.r0(ud1Var, new qa0(context, jlVar, eh1Var, my0Var, new fr1(my0Var, he1Var), he1Var));
    }
}
