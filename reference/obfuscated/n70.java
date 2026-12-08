package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n70 extends xn1 {
    public final ViewGroup q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n70(h60 h60Var, ViewGroup viewGroup, int i) {
        super(h60Var, "Attempting to use <fragment> tag to add fragment " + h60Var + " to container " + viewGroup);
        switch (i) {
            case 1:
                h60Var.getClass();
                super(h60Var, "Attempting to add fragment " + h60Var + " to container " + viewGroup + " which is not a FragmentContainerView");
                this.q = viewGroup;
                break;
            default:
                this.q = viewGroup;
                break;
        }
    }
}
