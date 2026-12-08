package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ja extends j91 implements Map {
    public ea s;
    public ga t;
    public ia u;

    public ja() {
        super(0);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ea eaVar = this.s;
        if (eaVar != null) {
            return eaVar;
        }
        ea eaVar2 = new ea(0, this);
        this.s = eaVar2;
        return eaVar2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.r;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.r;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ga gaVar = this.t;
        if (gaVar != null) {
            return gaVar;
        }
        ga gaVar2 = new ga(this);
        this.t = gaVar2;
        return gaVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.r);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        ia iaVar = this.u;
        if (iaVar != null) {
            return iaVar;
        }
        ia iaVar2 = new ia(this);
        this.u = iaVar2;
        return iaVar2;
    }
}
