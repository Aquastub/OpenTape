package defpackage;

import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ne implements Runnable {
    public final /* synthetic */ int p;
    public final int q;
    public final Object r;

    public ne(List list, int i, Throwable th) {
        this.p = 1;
        kr1.j(list, "initCallbacks cannot be null");
        this.r = new ArrayList(list);
        this.q = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        int i2 = this.q;
        Object obj = this.r;
        switch (i) {
            case 0:
                zu0 zu0Var = (zu0) ((u70) obj).q;
                if (zu0Var != null) {
                    zu0Var.Z(i2);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                if (i2 == 1) {
                    while (i3 < size) {
                        ((yx) arrayList.get(i3)).b();
                        i3++;
                    }
                    break;
                } else {
                    while (i3 < size) {
                        ((yx) arrayList.get(i3)).a();
                        i3++;
                    }
                    break;
                }
            default:
                ((SystemForegroundService) obj).t.cancel(i2);
                break;
        }
    }

    public /* synthetic */ ne(int i, int i2, Object obj) {
        this.p = i2;
        this.r = obj;
        this.q = i;
    }
}
