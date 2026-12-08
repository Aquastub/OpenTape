package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ba0 implements Iterator, mi0 {
    public final /* synthetic */ int p;
    public int q;
    public Object r;
    public final /* synthetic */ u61 s;

    public ba0(zb1 zb1Var) {
        this.p = 1;
        this.s = zb1Var;
        this.r = zb1Var.a.iterator();
    }

    public void a() {
        Object invoke;
        int i = this.q;
        nj njVar = (nj) this.s;
        if (i == -2) {
            invoke = Integer.valueOf(uz0.q.c(2147418112) + 65536);
        } else {
            fw0 fw0Var = (fw0) njVar.b;
            Object obj = this.r;
            obj.getClass();
            invoke = fw0Var.invoke(obj);
        }
        this.r = invoke;
        this.q = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.p) {
            case 0:
                if (this.q < 0) {
                    a();
                }
                if (this.q == 1) {
                    break;
                }
                break;
            default:
                zb1 zb1Var = (zb1) this.s;
                Iterator it = (Iterator) this.r;
                while (this.q < zb1Var.b && it.hasNext()) {
                    it.next();
                    this.q++;
                }
                if (this.q < zb1Var.c && it.hasNext()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.p) {
            case 0:
                if (this.q < 0) {
                    a();
                }
                if (this.q == 0) {
                    te0.p();
                    break;
                } else {
                    Object obj = this.r;
                    obj.getClass();
                    this.q = -1;
                    break;
                }
            default:
                zb1 zb1Var = (zb1) this.s;
                Iterator it = (Iterator) this.r;
                while (this.q < zb1Var.b && it.hasNext()) {
                    it.next();
                    this.q++;
                }
                int i = this.q;
                if (i >= zb1Var.c) {
                    te0.p();
                    break;
                } else {
                    this.q = i + 1;
                    break;
                }
        }
        return null;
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

    public ba0(nj njVar) {
        this.p = 0;
        this.s = njVar;
        this.q = -2;
    }
}
