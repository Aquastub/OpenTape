package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public interface zs {
    int A(a71 a71Var);

    boolean B();

    byte D();

    xk b(a71 a71Var);

    int j();

    zs k(a71 a71Var);

    long m();

    short o();

    float p();

    double r();

    default Object s(vi0 vi0Var) {
        vi0Var.getClass();
        return vi0Var.deserialize(this);
    }

    boolean t();

    char u();

    String z();
}
