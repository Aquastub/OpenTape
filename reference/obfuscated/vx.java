package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vx extends qd {
    public final /* synthetic */ wx p;

    public vx(wx wxVar) {
        this.p = wxVar;
    }

    @Override // defpackage.qd
    public final void x(Throwable th) {
        this.p.a.d(th);
    }

    @Override // defpackage.qd
    public final void y(y4 y4Var) {
        wx wxVar = this.p;
        wxVar.c = y4Var;
        y4 y4Var2 = wxVar.c;
        ay ayVar = wxVar.a;
        po poVar = ayVar.g;
        ht htVar = ayVar.i;
        Set<int[]> a = Build.VERSION.SDK_INT >= 34 ? gy.a() : vs.I();
        t9 t9Var = new t9();
        t9Var.a = poVar;
        t9Var.b = y4Var2;
        t9Var.c = htVar;
        if (!a.isEmpty()) {
            for (int[] iArr : a) {
                String str = new String(iArr, 0, iArr.length);
                t9Var.s(str, 0, str.length(), 1, true, new my(str, 0));
            }
        }
        wxVar.b = t9Var;
        ay ayVar2 = wxVar.a;
        ArrayList arrayList = new ArrayList();
        ayVar2.a.writeLock().lock();
        try {
            ayVar2.c = 1;
            arrayList.addAll(ayVar2.b);
            ayVar2.b.clear();
            ayVar2.a.writeLock().unlock();
            ayVar2.d.post(new ne(arrayList, ayVar2.c, (Throwable) null));
        } catch (Throwable th) {
            ayVar2.a.writeLock().unlock();
            throw th;
        }
    }
}
