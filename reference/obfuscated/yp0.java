package defpackage;

import android.widget.PopupWindow;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yp0 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ zp0 p;

    public yp0(zp0 zp0Var) {
        this.p = zp0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.p.c();
    }
}
