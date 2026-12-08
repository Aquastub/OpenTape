package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ia1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ ja1 q;
    public final /* synthetic */ fu r;

    public /* synthetic */ ia1(fu fuVar, ja1 ja1Var, int i) {
        this.p = i;
        this.r = fuVar;
        this.q = ja1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        ja1 ja1Var = this.q;
        fu fuVar = this.r;
        switch (i) {
            case 0:
                if (fuVar.b.contains(ja1Var)) {
                    ev.a(ja1Var.c.W, ja1Var.a);
                    break;
                }
                break;
            default:
                fuVar.b.remove(ja1Var);
                fuVar.c.remove(ja1Var);
                break;
        }
    }
}
