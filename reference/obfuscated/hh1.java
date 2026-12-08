package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hh1 implements Iterator, mi0 {
    public final /* synthetic */ int p = 0;
    public Iterator q;
    public final Object r;

    public hh1(Iterator it) {
        it.getClass();
        this.r = new ArrayList();
        this.q = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.p) {
        }
        return this.q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        Object obj = this.r;
        switch (i) {
            case 0:
                return ((e30) obj).c.invoke(this.q.next());
            default:
                Object next = this.q.next();
                ArrayList arrayList = (ArrayList) obj;
                View view = (View) next;
                view.getClass();
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                b0 b0Var = viewGroup != null ? new b0(viewGroup, 7) : null;
                if (b0Var == null || !b0Var.hasNext()) {
                    while (!this.q.hasNext() && !arrayList.isEmpty()) {
                        this.q = (Iterator) fj.O0(arrayList);
                        lj.A0(arrayList);
                    }
                } else {
                    arrayList.add(this.q);
                    this.q = b0Var;
                }
                return next;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.p) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public hh1(e30 e30Var) {
        this.r = e30Var;
        this.q = e30Var.b.iterator();
    }
}
