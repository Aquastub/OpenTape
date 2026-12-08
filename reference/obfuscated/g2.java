package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class g2 extends c60 {
    public final /* synthetic */ int y = 0;
    public final /* synthetic */ View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.z = actionMenuItemView;
    }

    @Override // defpackage.c60
    public final h91 b() {
        i2 i2Var;
        int i = this.y;
        View view = this.z;
        switch (i) {
            case 0:
                h2 h2Var = ((ActionMenuItemView) view).C;
                if (h2Var == null || (i2Var = ((j2) h2Var).a.I) == null) {
                    return null;
                }
                return i2Var.a();
            default:
                i2 i2Var2 = ((l2) view).s.H;
                if (i2Var2 == null) {
                    return null;
                }
                return i2Var2.a();
        }
    }

    @Override // defpackage.c60
    public final boolean c() {
        h91 b;
        int i = this.y;
        View view = this.z;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                lp0 lp0Var = actionMenuItemView.A;
                if (lp0Var == null || !lp0Var.c(actionMenuItemView.x) || (b = b()) == null || !b.a()) {
                }
                break;
            default:
                ((l2) view).s.l();
                break;
        }
        return true;
    }

    @Override // defpackage.c60
    public boolean f() {
        switch (this.y) {
            case 1:
                m2 m2Var = ((l2) this.z).s;
                if (m2Var.J != null) {
                    return false;
                }
                m2Var.j();
                return true;
            default:
                return super.f();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var, l2 l2Var2) {
        super(l2Var2);
        this.z = l2Var;
    }
}
