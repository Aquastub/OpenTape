package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ok0 extends j {
    public final vi0 a;
    public final vi0 b;
    public final nk0 c;

    public ok0(vi0 vi0Var, vi0 vi0Var2) {
        vi0Var.getClass();
        vi0Var2.getClass();
        this.a = vi0Var;
        this.b = vi0Var2;
        a71 descriptor = vi0Var.getDescriptor();
        a71 descriptor2 = vi0Var2.getDescriptor();
        descriptor.getClass();
        descriptor2.getClass();
        this.c = new nk0("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // defpackage.j
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // defpackage.j
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.j
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.j
    public final int d(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.size();
    }

    @Override // defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object y = xkVar.y(getDescriptor(), i, this.a, null);
        int w = xkVar.w(getDescriptor());
        if (w != i + 1) {
            t0.h(fo.j("Value must follow key in a map, index for key: ", i, w, ", returned index for value: "));
            return;
        }
        boolean containsKey = map.containsKey(y);
        vi0 vi0Var = this.b;
        map.put(y, (!containsKey || (vi0Var.getDescriptor().getKind() instanceof sx0)) ? xkVar.y(getDescriptor(), w, vi0Var, null) : xkVar.y(getDescriptor(), w, vi0Var, zn0.K(y, map)));
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        throw null;
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return this.c;
    }

    @Override // defpackage.j
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        d(obj);
        a71 descriptor = getDescriptor();
        descriptor.getClass();
        yk b = bzVar.b(descriptor);
        Iterator c = c(obj);
        int i = 0;
        while (c.hasNext()) {
            Map.Entry entry = (Map.Entry) c.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            b.k(getDescriptor(), i, this.a, key);
            i += 2;
            b.k(getDescriptor(), i2, this.b, value);
        }
        b.a(descriptor);
    }
}
