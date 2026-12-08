package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class oi {
    public final qi a;

    public oi(qi qiVar) {
        qiVar.getClass();
        this.a = qiVar;
    }

    public final void a(uc1 uc1Var) {
        uc1Var.getClass();
        uc1Var.r();
        try {
            StringBuilder sb = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
            ((hz0) this.a).getClass();
            sb.append(System.currentTimeMillis() - 86400000);
            sb.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            uc1Var.u(sb.toString());
            uc1Var.D();
        } finally {
            uc1Var.H();
        }
    }
}
