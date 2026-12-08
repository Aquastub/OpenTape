package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class r50 implements en {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r50(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.en
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                s50 s50Var = (s50) obj;
                if (s50Var == null) {
                    s50Var = new s50(-3);
                }
                ((n8) this.b).P(s50Var);
                return;
            default:
                s50 s50Var2 = (s50) obj;
                synchronized (t50.c) {
                    try {
                        j91 j91Var = t50.d;
                        ArrayList arrayList = (ArrayList) j91Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        j91Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((en) arrayList.get(i)).accept(s50Var2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
