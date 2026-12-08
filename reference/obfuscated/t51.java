package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class t51 extends k implements wo {
    public final rn s;

    public t51(rn rnVar, jo joVar) {
        super(joVar, true);
        this.s = rnVar;
    }

    @Override // defpackage.pg0
    public final boolean N() {
        return true;
    }

    @Override // defpackage.wo
    public final wo getCallerFrame() {
        rn rnVar = this.s;
        if (rnVar instanceof wo) {
            return (wo) rnVar;
        }
        return null;
    }

    @Override // defpackage.pg0
    public void n(Object obj) {
        ef0.x0(oi1.D(this.s), ef0.w0(obj));
    }

    @Override // defpackage.pg0
    public void o(Object obj) {
        this.s.resumeWith(ef0.w0(obj));
    }

    public void e0() {
    }
}
