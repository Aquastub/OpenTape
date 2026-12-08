package defpackage;

import android.content.Context;
import android.view.View;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i2 extends zp0 {
    public final /* synthetic */ int l = 1;
    public final /* synthetic */ m2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(m2 m2Var, Context context, yb1 yb1Var, View view) {
        super(context, yb1Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = m2Var;
        if ((yb1Var.A.x & 32) != 32) {
            View view2 = m2Var.x;
            this.e = view2 == null ? (View) m2Var.w : view2;
        }
        io1 io1Var = m2Var.L;
        this.h = io1Var;
        xp0 xp0Var = this.i;
        if (xp0Var != null) {
            xp0Var.e(io1Var);
        }
    }

    @Override // defpackage.zp0
    public final void c() {
        int i = this.l;
        m2 m2Var = this.m;
        switch (i) {
            case 0:
                m2Var.I = null;
                super.c();
                break;
            default:
                mp0 mp0Var = m2Var.r;
                if (mp0Var != null) {
                    mp0Var.c(true);
                }
                m2Var.H = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(m2 m2Var, Context context, mp0 mp0Var, View view) {
        super(context, mp0Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = m2Var;
        this.f = 8388613;
        io1 io1Var = m2Var.L;
        this.h = io1Var;
        xp0 xp0Var = this.i;
        if (xp0Var != null) {
            xp0Var.e(io1Var);
        }
    }
}
