package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jj1 implements vi0 {
    public static final jj1 a = new jj1();
    public static final ce0 b = vs.w(ye0.a, "kotlin.UInt");

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        return new fj1(zsVar.k(b).j());
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        bzVar.i(b).C(((fj1) obj).p);
    }
}
