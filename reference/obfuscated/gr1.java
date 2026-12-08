package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class gr1 {
    public final void a(yu0 yu0Var) {
        List singletonList = Collections.singletonList(yu0Var);
        ir1 ir1Var = (ir1) this;
        if (singletonList.isEmpty()) {
            t0.k("enqueue needs at least one WorkRequest.");
            return;
        }
        vq1 vq1Var = new vq1(ir1Var, singletonList);
        if (!vq1Var.e) {
            ir1Var.d.a(new ez(vq1Var));
            return;
        }
        cm0.e().j(vq1.f, "Already enqueued work ids (" + TextUtils.join(", ", vq1Var.c) + ")");
    }
}
