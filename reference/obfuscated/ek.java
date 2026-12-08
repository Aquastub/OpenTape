package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ek implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ qk q;

    public /* synthetic */ ek(qk qkVar, int i) {
        this.p = i;
        this.q = qkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        qk qkVar = this.q;
        switch (i) {
            case 0:
                qkVar.invalidateMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!ef0.J(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!ef0.J(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
        }
    }
}
