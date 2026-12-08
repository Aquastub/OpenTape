package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class hd1 extends sn implements c90 {
    private final int arity;

    public hd1(int i, rn rnVar) {
        super(rnVar);
        this.arity = i;
    }

    @Override // defpackage.c90
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.nb
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x11.a.getClass();
        return y11.a(this);
    }
}
