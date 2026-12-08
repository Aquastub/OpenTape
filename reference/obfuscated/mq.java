package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ d80 q;

    public /* synthetic */ mq(d80 d80Var, int i) {
        this.p = i;
        this.q = d80Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        d80 d80Var = this.q;
        switch (i) {
            case 0:
                d80Var.invoke();
                break;
            case 1:
                d80Var.invoke();
                break;
            case 2:
                d80Var.invoke();
                break;
            case 3:
                d80Var.invoke();
                break;
            default:
                d80Var.invoke();
                break;
        }
    }
}
