package defpackage;

import android.content.DialogInterface;
import com.superwall.sdk.debug.DebugView;
import java.util.List;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe implements DialogInterface.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ qe(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.p;
        Object obj = this.q;
        switch (i2) {
            case 0:
                ((p4) obj).run();
                break;
            case 1:
                dialogInterface.dismiss();
                ((IntConsumer) obj).accept(i);
                break;
            default:
                DebugView.presentAlert$lambda$46((List) obj, dialogInterface, i);
                break;
        }
    }
}
