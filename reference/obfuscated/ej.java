package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ej extends j {
    public final vi0 a;

    public ej(vi0 vi0Var) {
        this.a = vi0Var;
    }

    @Override // defpackage.j
    public void f(xk xkVar, int i, Object obj) {
        i(i, obj, xkVar.y(getDescriptor(), i, this.a, null));
    }

    public abstract void i(int i, Object obj, Object obj2);

    @Override // defpackage.vi0
    public void serialize(bz bzVar, Object obj) {
        int d = d(obj);
        a71 descriptor = getDescriptor();
        descriptor.getClass();
        yk b = bzVar.b(descriptor);
        Iterator c = c(obj);
        for (int i = 0; i < d; i++) {
            b.k(getDescriptor(), i, this.a, c.next());
        }
        b.a(descriptor);
    }
}
