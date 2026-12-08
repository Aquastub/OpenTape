package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rx0 extends ej {
    public final qx0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx0(vi0 vi0Var) {
        super(vi0Var);
        vi0Var.getClass();
        this.b = new qx0(vi0Var.getDescriptor());
    }

    @Override // defpackage.j
    public final Object a() {
        return (px0) g(j());
    }

    @Override // defpackage.j
    public final int b(Object obj) {
        px0 px0Var = (px0) obj;
        px0Var.getClass();
        return px0Var.d();
    }

    @Override // defpackage.j
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.j, defpackage.vi0
    public final Object deserialize(zs zsVar) {
        return e(zsVar);
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return this.b;
    }

    @Override // defpackage.j
    public final Object h(Object obj) {
        px0 px0Var = (px0) obj;
        px0Var.getClass();
        return px0Var.a();
    }

    @Override // defpackage.ej
    public final void i(int i, Object obj, Object obj2) {
        ((px0) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(yk ykVar, Object obj, int i);

    @Override // defpackage.ej, defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        int d = d(obj);
        qx0 qx0Var = this.b;
        qx0Var.getClass();
        yk b = bzVar.b(qx0Var);
        k(b, obj, d);
        b.a(qx0Var);
    }
}
