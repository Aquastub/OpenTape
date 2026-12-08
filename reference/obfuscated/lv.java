package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lv implements DialogInterface.OnCancelListener {
    public final /* synthetic */ ov p;

    public lv(ov ovVar) {
        this.p = ovVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ov ovVar = this.p;
        Dialog dialog = ovVar.w0;
        if (dialog != null) {
            ovVar.onCancel(dialog);
        }
    }
}
