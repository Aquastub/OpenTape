package defpackage;

import android.app.Dialog;
import android.os.Bundle;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class c8 extends ov {
    @Override // defpackage.ov
    public Dialog M(Bundle bundle) {
        return new b8(g(), this.q0);
    }

    @Override // defpackage.ov
    public final void N(Dialog dialog, int i) {
        if (!(dialog instanceof b8)) {
            super.N(dialog, i);
            return;
        }
        b8 b8Var = (b8) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        b8Var.c().g(1);
    }
}
