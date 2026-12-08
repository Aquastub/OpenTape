package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t60 implements a3 {
    public final /* synthetic */ int p;
    public final /* synthetic */ c70 q;

    public /* synthetic */ t60(c70 c70Var, int i) {
        this.p = i;
        this.q = c70Var;
    }

    @Override // defpackage.a3
    public final void onActivityResult(Object obj) {
        int i = this.p;
        c70 c70Var = this.q;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                }
                z60 z60Var = (z60) c70Var.D.pollFirst();
                if (z60Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = z60Var.p;
                    if (c70Var.c.l(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    }
                }
                break;
            case 1:
                z2 z2Var = (z2) obj;
                z60 z60Var2 = (z60) c70Var.D.pollFirst();
                if (z60Var2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = z60Var2.p;
                    int i3 = z60Var2.q;
                    h60 l = c70Var.c.l(str2);
                    if (l == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        l.r(i3, z2Var.p, z2Var.q);
                        break;
                    }
                }
            default:
                z2 z2Var2 = (z2) obj;
                z60 z60Var3 = (z60) c70Var.D.pollFirst();
                if (z60Var3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = z60Var3.p;
                    int i4 = z60Var3.q;
                    h60 l2 = c70Var.c.l(str3);
                    if (l2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        l2.r(i4, z2Var2.p, z2Var2.q);
                        break;
                    }
                }
        }
    }
}
