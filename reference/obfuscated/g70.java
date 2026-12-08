package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class g70 extends xm1 {
    public static final f70 g = new f70(0);
    public final boolean d;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public boolean e = false;
    public boolean f = false;

    public g70(boolean z) {
        this.d = z;
    }

    public final void a(h60 h60Var) {
        if (this.f) {
            if (c70.G(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = h60Var.u;
        HashMap hashMap = this.a;
        if (hashMap.containsKey(str)) {
            return;
        }
        hashMap.put(h60Var.u, h60Var);
        if (c70.G(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + h60Var);
        }
    }

    public final void b(h60 h60Var) {
        if (c70.G(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + h60Var);
        }
        c(h60Var.u);
    }

    public final void c(String str) {
        HashMap hashMap = this.b;
        g70 g70Var = (g70) hashMap.get(str);
        if (g70Var != null) {
            g70Var.onCleared();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.c;
        dn1 dn1Var = (dn1) hashMap2.get(str);
        if (dn1Var != null) {
            dn1Var.a();
            hashMap2.remove(str);
        }
    }

    public final void d(h60 h60Var) {
        if (this.f) {
            if (c70.G(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.a.remove(h60Var.u) == null || !c70.G(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + h60Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g70.class == obj.getClass()) {
            g70 g70Var = (g70) obj;
            if (this.a.equals(g70Var.a) && this.b.equals(g70Var.b) && this.c.equals(g70Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.xm1
    public final void onCleared() {
        if (c70.G(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.e = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
