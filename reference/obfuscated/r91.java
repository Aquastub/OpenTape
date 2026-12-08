package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class r91 extends AbstractMap {
    public static final /* synthetic */ int u = 0;
    public List p;
    public Map q;
    public boolean r;
    public volatile ea s;
    public Map t;

    public static r91 f() {
        r91 r91Var = new r91();
        r91Var.p = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        r91Var.q = map;
        r91Var.t = map;
        return r91Var;
    }

    public final int a(Comparable comparable) {
        int i;
        int size = this.p.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((s91) this.p.get(i2)).p);
            if (compareTo > 0) {
                i = size + 1;
                return -i;
            }
            if (compareTo == 0) {
                return i2;
            }
        }
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo(((s91) this.p.get(i4)).p);
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        i = i3 + 1;
        return -i;
    }

    public final void b() {
        if (this.r) {
            te0.u();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.p.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.p.isEmpty()) {
            this.p.clear();
        }
        if (this.q.isEmpty()) {
            return;
        }
        this.q.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.q.containsKey(comparable);
    }

    public final Set d() {
        return this.q.isEmpty() ? Collections.EMPTY_SET : this.q.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.q.isEmpty() && !(this.q instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.q = treeMap;
            this.t = treeMap.descendingMap();
        }
        return (SortedMap) this.q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.s == null) {
            this.s = new ea(1, this);
        }
        return this.s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r91)) {
            return super.equals(obj);
        }
        r91 r91Var = (r91) obj;
        int size = size();
        if (size == r91Var.size()) {
            int size2 = this.p.size();
            if (size2 != r91Var.p.size()) {
                return ((AbstractSet) entrySet()).equals(r91Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(r91Var.c(i))) {
                }
            }
            if (size2 != size) {
                return this.q.equals(r91Var.q);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a = a(comparable);
        if (a >= 0) {
            return ((s91) this.p.get(a)).setValue(obj);
        }
        b();
        if (this.p.isEmpty() && !(this.p instanceof ArrayList)) {
            this.p = new ArrayList(16);
        }
        int i = -(a + 1);
        if (i >= 16) {
            return e().put(comparable, obj);
        }
        if (this.p.size() == 16) {
            s91 s91Var = (s91) this.p.remove(15);
            e().put(s91Var.p, s91Var.q);
        }
        this.p.add(i, new s91(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a = a(comparable);
        return a >= 0 ? ((s91) this.p.get(a)).q : this.q.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object obj = ((s91) this.p.remove(i)).q;
        if (!this.q.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.p;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new s91(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.p.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((s91) this.p.get(i2)).hashCode();
        }
        return this.q.size() > 0 ? this.q.hashCode() + i : i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a = a(comparable);
        if (a >= 0) {
            return h(a);
        }
        if (this.q.isEmpty()) {
            return null;
        }
        return this.q.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.q.size() + this.p.size();
    }
}
