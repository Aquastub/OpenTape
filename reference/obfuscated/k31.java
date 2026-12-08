package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class k31 extends j31 implements c90 {
    public final int p;

    public k31(int i, rn rnVar) {
        super(rnVar);
        this.p = i;
    }

    @Override // defpackage.c90
    public final int getArity() {
        return this.p;
    }

    @Override // defpackage.nb
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x11.a.getClass();
        return y11.a(this);
    }
}
