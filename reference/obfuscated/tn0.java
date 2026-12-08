package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tn0 extends h0 {
    public final /* synthetic */ int p;
    public final sn0 q;

    public /* synthetic */ tn0(sn0 sn0Var, int i) {
        this.p = i;
        this.q = sn0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.p) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int i = this.p;
        collection.getClass();
        switch (i) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.h0
    public final int b() {
        switch (this.p) {
        }
        return this.q.x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.p) {
            case 0:
                this.q.clear();
                break;
            default:
                this.q.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.p;
        sn0 sn0Var = this.q;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                sn0Var.getClass();
                int g = sn0Var.g(entry.getKey());
                if (g < 0) {
                    return false;
                }
                Object[] objArr = sn0Var.q;
                objArr.getClass();
                return ef0.J(objArr[g], entry.getValue());
            default:
                return sn0Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.p) {
            case 0:
                collection.getClass();
                return this.q.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.p) {
        }
        return this.q.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.p;
        sn0 sn0Var = this.q;
        switch (i) {
            case 0:
                sn0Var.getClass();
                return new pn0(sn0Var, 0);
            default:
                sn0Var.getClass();
                return new pn0(sn0Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.p;
        sn0 sn0Var = this.q;
        switch (i) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    sn0Var.getClass();
                    sn0Var.c();
                    int g = sn0Var.g(entry.getKey());
                    if (g >= 0) {
                        Object[] objArr = sn0Var.q;
                        objArr.getClass();
                        if (ef0.J(objArr[g], entry.getValue())) {
                            sn0Var.k(g);
                            break;
                        }
                    }
                }
                break;
            default:
                sn0Var.c();
                int g2 = sn0Var.g(obj);
                if (g2 >= 0) {
                    sn0Var.k(g2);
                    break;
                } else {
                    break;
                }
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.p;
        sn0 sn0Var = this.q;
        collection.getClass();
        switch (i) {
            case 0:
                sn0Var.c();
                break;
            default:
                sn0Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.p;
        sn0 sn0Var = this.q;
        collection.getClass();
        switch (i) {
            case 0:
                sn0Var.c();
                break;
            default:
                sn0Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
