package defpackage;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gg1 implements p2, kp0 {
    public final /* synthetic */ Toolbar p;

    public /* synthetic */ gg1(Toolbar toolbar) {
        this.p = toolbar;
    }

    @Override // defpackage.kp0
    public void i(mp0 mp0Var) {
        Toolbar toolbar = this.p;
        m2 m2Var = toolbar.p.I;
        if (m2Var == null || !m2Var.k()) {
            Iterator it = toolbar.V.b.iterator();
            while (it.hasNext()) {
                ((v60) ((eq0) it.next())).a.s();
            }
        }
        lg1 lg1Var = toolbar.g0;
        if (lg1Var != null) {
            lg1Var.i(mp0Var);
        }
    }

    @Override // defpackage.kp0
    public boolean m(mp0 mp0Var, MenuItem menuItem) {
        return false;
    }
}
