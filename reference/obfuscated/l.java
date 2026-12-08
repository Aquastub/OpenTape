package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class l implements ho {
    private final io key;

    public l(io ioVar) {
        ioVar.getClass();
        this.key = ioVar;
    }

    @Override // defpackage.jo
    public <R> R fold(R r, s80 s80Var) {
        return (R) sc.y(this, r, s80Var);
    }

    @Override // defpackage.jo
    public <E extends ho> E get(io ioVar) {
        return (E) sc.z(this, ioVar);
    }

    @Override // defpackage.ho
    public io getKey() {
        return this.key;
    }

    @Override // defpackage.jo
    public jo minusKey(io ioVar) {
        return sc.I(this, ioVar);
    }

    @Override // defpackage.jo
    public jo plus(jo joVar) {
        return sc.Q(this, joVar);
    }
}
