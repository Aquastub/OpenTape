package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class zn0 extends qd {
    public static Object K(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap L(xv0... xv0VarArr) {
        HashMap hashMap = new HashMap(M(xv0VarArr.length));
        S(hashMap, xv0VarArr);
        return hashMap;
    }

    public static int M(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : DescriptorProtos.Edition.EDITION_MAX_VALUE;
    }

    public static Map N(xv0... xv0VarArr) {
        xv0VarArr.getClass();
        if (xv0VarArr.length <= 0) {
            return yy.p;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(M(xv0VarArr.length));
        S(linkedHashMap, xv0VarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap O(xv0... xv0VarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(M(xv0VarArr.length));
        S(linkedHashMap, xv0VarArr);
        return linkedHashMap;
    }

    public static final Map P(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return yy.p;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }

    public static LinkedHashMap Q(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map R(Map map, xv0 xv0Var) {
        Object obj = xv0Var.q;
        Object obj2 = xv0Var.p;
        map.getClass();
        if (map.isEmpty()) {
            Map singletonMap = Collections.singletonMap(obj2, obj);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(obj2, obj);
        return linkedHashMap;
    }

    public static final void S(HashMap hashMap, xv0[] xv0VarArr) {
        xv0VarArr.getClass();
        for (xv0 xv0Var : xv0VarArr) {
            hashMap.put(xv0Var.p, xv0Var.q);
        }
    }

    public static Map T(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return yy.p;
        }
        int i = 0;
        if (size == 1) {
            xv0 xv0Var = (xv0) arrayList.get(0);
            xv0Var.getClass();
            Map singletonMap = Collections.singletonMap(xv0Var.p, xv0Var.q);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(M(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            xv0 xv0Var2 = (xv0) obj;
            linkedHashMap.put(xv0Var2.p, xv0Var2.q);
        }
        return linkedHashMap;
    }

    public static Map U(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return yy.p;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }

    public static LinkedHashMap V(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
