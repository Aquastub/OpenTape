package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za0 implements gw {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ za0(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.gw
    public final void e() {
        switch (this.p) {
            case 0:
                ab0 ab0Var = (ab0) this.q;
                ab0Var.q.removeCallbacks((Runnable) this.r);
                return;
            default:
                String str = (String) this.q;
                go goVar = (go) this.r;
                synchronized (mr0.b) {
                    LinkedHashMap linkedHashMap = mr0.c;
                    mr0 mr0Var = (mr0) linkedHashMap.get(str);
                    if (mr0Var != null) {
                        mr0Var.a.remove(goVar);
                        if (mr0Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            mr0Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
