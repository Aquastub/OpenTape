package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class v81 extends hd1 implements t80 {
    public /* synthetic */ y81 p;
    public /* synthetic */ qr0 q;

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        v81 v81Var = new v81(3, (rn) obj3);
        v81Var.p = (y81) obj;
        v81Var.q = (qr0) obj2;
        return v81Var.invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        kr1.K(obj);
        y81 y81Var = this.p;
        qr0 qr0Var = this.q;
        Set keySet = qr0Var.a().keySet();
        ArrayList arrayList = new ArrayList(hj.v0(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((fx0) it.next()).a);
        }
        Map<String, ?> all = y81Var.a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set set = y81Var.b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(zn0.M(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = fj.c1((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        qr0 qr0Var2 = new qr0(new LinkedHashMap(qr0Var.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                qr0Var2.d(new fx0(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                qr0Var2.d(new fx0(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                qr0Var2.d(new fx0(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                qr0Var2.d(new fx0(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                qr0Var2.d(new fx0(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                qr0Var2.d(new fx0(str), (Set) value2);
            }
        }
        return new qr0(new LinkedHashMap(qr0Var2.a()), true);
    }
}
