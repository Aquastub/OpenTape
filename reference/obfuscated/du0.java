package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class du0 extends aj0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ ju0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du0(ju0 ju0Var, int i) {
        super(1);
        this.p = i;
        this.q = ju0Var;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Object obj2 = null;
        ju0 ju0Var = this.q;
        switch (i) {
            case 0:
                ib ibVar = (ib) obj;
                ibVar.getClass();
                aa aaVar = ju0Var.b;
                ListIterator listIterator = aaVar.listIterator(aaVar.b());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((cu0) previous).isEnabled()) {
                            obj2 = previous;
                        }
                    }
                }
                cu0 cu0Var = (cu0) obj2;
                if (ju0Var.c != null) {
                    ju0Var.b();
                }
                ju0Var.c = cu0Var;
                if (cu0Var != null) {
                    cu0Var.handleOnBackStarted(ibVar);
                    break;
                }
                break;
            default:
                ib ibVar2 = (ib) obj;
                ibVar2.getClass();
                cu0 cu0Var2 = ju0Var.c;
                if (cu0Var2 == null) {
                    aa aaVar2 = ju0Var.b;
                    ListIterator listIterator2 = aaVar2.listIterator(aaVar2.b());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            Object previous2 = listIterator2.previous();
                            if (((cu0) previous2).isEnabled()) {
                                obj2 = previous2;
                            }
                        }
                    }
                    cu0Var2 = (cu0) obj2;
                }
                if (cu0Var2 != null) {
                    cu0Var2.handleOnBackProgressed(ibVar2);
                    break;
                }
                break;
        }
        return ak1Var;
    }
}
