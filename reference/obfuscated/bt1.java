package defpackage;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class bt1 extends it1 {
    public static final bt1 s = new bt1();

    @Override // defpackage.it1
    public final void a(boolean z) {
        Iterator it = Collections.unmodifiableCollection(gt1.c.a).iterator();
        while (it.hasNext()) {
            a4 a4Var = ((zs1) it.next()).e;
            if (a4Var.b.get() != 0) {
                wa.F.f(a4Var.e(), "setState", z ? "foregrounded" : "backgrounded", a4Var.a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.it1
    public final boolean b() {
        Iterator it = Collections.unmodifiableCollection(gt1.c.b).iterator();
        while (it.hasNext()) {
            View view = (View) ((zs1) it.next()).d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
