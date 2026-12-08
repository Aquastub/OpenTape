package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m00 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ o00 q;

    public /* synthetic */ m00(o00 o00Var, int i) {
        this.p = i;
        this.q = o00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        o00 o00Var = this.q;
        switch (i) {
            case 0:
                o00Var.c();
                break;
            default:
                o00Var.a(true);
                break;
        }
    }
}
