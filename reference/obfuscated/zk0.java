package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zk0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ dl0 q;

    public /* synthetic */ zk0(dl0 dl0Var, int i) {
        this.p = i;
        this.q = dl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        dl0 dl0Var = this.q;
        switch (i) {
            case 0:
                ww wwVar = dl0Var.r;
                if (wwVar != null) {
                    wwVar.setListSelectionHidden(true);
                    wwVar.requestLayout();
                    break;
                }
                break;
            default:
                ww wwVar2 = dl0Var.r;
                if (wwVar2 != null && wwVar2.isAttachedToWindow() && dl0Var.r.getCount() > dl0Var.r.getChildCount() && dl0Var.r.getChildCount() <= dl0Var.B) {
                    dl0Var.O.setInputMethodMode(2);
                    dl0Var.show();
                    break;
                }
                break;
        }
    }
}
