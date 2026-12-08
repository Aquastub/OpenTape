package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class qp0 {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public qp0(Runnable runnable) {
        this.a = runnable;
    }

    public final boolean a() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((v60) ((eq0) it.next())).a.o()) {
                return true;
            }
        }
        return false;
    }

    public final void b(eq0 eq0Var) {
        this.b.remove(eq0Var);
        pp0 pp0Var = (pp0) this.c.remove(eq0Var);
        if (pp0Var != null) {
            pp0Var.a.b(pp0Var.b);
            pp0Var.b = null;
        }
        this.a.run();
    }
}
