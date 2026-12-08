package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jg0 extends tf {
    public final pg0 x;

    public jg0(rn rnVar, pg0 pg0Var) {
        super(1, rnVar);
        this.x = pg0Var;
    }

    @Override // defpackage.tf
    public final Throwable p(pg0 pg0Var) {
        Throwable c;
        pg0 pg0Var2 = this.x;
        pg0Var2.getClass();
        Object obj = pg0.p.get(pg0Var2);
        return (!(obj instanceof lg0) || (c = ((lg0) obj).c()) == null) ? obj instanceof bk ? ((bk) obj).a : pg0Var.k() : c;
    }

    @Override // defpackage.tf
    public final String x() {
        return "AwaitContinuation";
    }
}
