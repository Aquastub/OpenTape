package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class cl {
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(cl.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(cl.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public cl(g61 g61Var) {
        this._prev$volatile = g61Var;
    }

    public final void b() {
        q.set(this, null);
    }

    public final cl c() {
        Object obj = p.get(this);
        if (obj == sc.b) {
            return null;
        }
        return (cl) obj;
    }

    public abstract boolean d();

    public final void e() {
        cl c;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
            cl clVar = (cl) atomicReferenceFieldUpdater.get(this);
            while (clVar != null && clVar.d()) {
                clVar = (cl) atomicReferenceFieldUpdater.get(clVar);
            }
            cl c2 = c();
            c2.getClass();
            while (c2.d() && (c = c2.c()) != null) {
                c2 = c;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c2);
                cl clVar2 = ((cl) obj) == null ? null : clVar;
                while (!atomicReferenceFieldUpdater.compareAndSet(c2, obj, clVar2)) {
                    if (atomicReferenceFieldUpdater.get(c2) != obj) {
                        break;
                    }
                }
            }
            if (clVar != null) {
                p.set(clVar, c2);
            }
            if (!c2.d() || c2.c() == null) {
                if (clVar == null || !clVar.d()) {
                    return;
                }
            }
        }
    }
}
