package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class j3 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ArrayList d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();
    public final LinkedHashMap f = new LinkedHashMap();
    public final Bundle g = new Bundle();

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        g3 g3Var = (g3) this.e.get(str);
        if ((g3Var != null ? g3Var.a : null) != null) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(str)) {
                g3Var.a.onActivityResult(g3Var.b.parseResult(i2, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new z2(i2, intent));
        return true;
    }

    public abstract void b(int i, c3 c3Var, Object obj, io1 io1Var);

    public final i3 c(String str, c3 c3Var, a3 a3Var) {
        c3Var.getClass();
        e(str);
        this.e.put(str, new g3(c3Var, a3Var));
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            a3Var.onActivityResult(obj);
        }
        Bundle bundle = this.g;
        z2 z2Var = (z2) vs.M(bundle, str, z2.class);
        if (z2Var != null) {
            bundle.remove(str);
            a3Var.onActivityResult(c3Var.parseResult(z2Var.p, z2Var.q));
        }
        return new i3(this, str, c3Var, 1);
    }

    public final i3 d(final String str, uj0 uj0Var, final c3 c3Var, final a3 a3Var) {
        c3Var.getClass();
        nj0 lifecycle = uj0Var.getLifecycle();
        if (((xj0) lifecycle).i.compareTo(mj0.s) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(uj0Var);
            mj0 mj0Var = ((xj0) lifecycle).i;
            sb.append(" is attempting to register while current state is ");
            sb.append(mj0Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        e(str);
        LinkedHashMap linkedHashMap = this.c;
        h3 h3Var = (h3) linkedHashMap.get(str);
        if (h3Var == null) {
            h3Var = new h3(lifecycle);
        }
        rj0 rj0Var = new rj0() { // from class: f3
            @Override // defpackage.rj0
            public final void onStateChanged(uj0 uj0Var2, lj0 lj0Var) {
                j3 j3Var = j3.this;
                LinkedHashMap linkedHashMap2 = j3Var.e;
                lj0 lj0Var2 = lj0.ON_START;
                String str2 = str;
                if (lj0Var2 != lj0Var) {
                    if (lj0.ON_STOP == lj0Var) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (lj0.ON_DESTROY == lj0Var) {
                            j3Var.f(str2);
                            return;
                        }
                        return;
                    }
                }
                Bundle bundle = j3Var.g;
                LinkedHashMap linkedHashMap3 = j3Var.f;
                c3 c3Var2 = c3Var;
                a3 a3Var2 = a3Var;
                linkedHashMap2.put(str2, new g3(c3Var2, a3Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    a3Var2.onActivityResult(obj);
                }
                z2 z2Var = (z2) vs.M(bundle, str2, z2.class);
                if (z2Var != null) {
                    bundle.remove(str2);
                    a3Var2.onActivityResult(c3Var2.parseResult(z2Var.p, z2Var.q));
                }
            }
        };
        h3Var.a.a(rj0Var);
        h3Var.b.add(rj0Var);
        linkedHashMap.put(str, h3Var);
        return new i3(this, str, c3Var, 0);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = new vl(new nj(new fw0(20), 1)).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            Integer valueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.a;
            if (!linkedHashMap2.containsKey(valueOf)) {
                int intValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue), str);
                linkedHashMap.put(str, Integer.valueOf(intValue));
                return;
            }
        }
        w31.k("Sequence contains no element matching the predicate.");
    }

    public final void f(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder v = fo.v("Dropping pending result for request ", str, ": ");
            v.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", v.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((z2) vs.M(bundle, str, z2.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.c;
        h3 h3Var = (h3) linkedHashMap2.get(str);
        if (h3Var != null) {
            ArrayList arrayList = h3Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h3Var.a.b((rj0) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
