package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public interface an1 {
    default xm1 create(ji0 ji0Var, qp qpVar) {
        ji0Var.getClass();
        qpVar.getClass();
        return create(vs.K(ji0Var), qpVar);
    }

    default xm1 create(Class cls, qp qpVar) {
        cls.getClass();
        qpVar.getClass();
        return create(cls);
    }

    default xm1 create(Class cls) {
        cls.getClass();
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
