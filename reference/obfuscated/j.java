package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class j implements vi0 {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // defpackage.vi0
    public Object deserialize(zs zsVar) {
        return e(zsVar);
    }

    public final Object e(zs zsVar) {
        Object a = a();
        int b = b(a);
        xk b2 = zsVar.b(getDescriptor());
        while (true) {
            int w = b2.w(getDescriptor());
            if (w == -1) {
                b2.a(getDescriptor());
                return h(a);
            }
            f(b2, w + b, a);
        }
    }

    public abstract void f(xk xkVar, int i, Object obj);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
