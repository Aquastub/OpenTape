package defpackage;

import android.view.View;
import com.owner.tapee.SettingsActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv0 implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Runnable q;

    public /* synthetic */ kv0(int i, Runnable runnable) {
        this.p = i;
        this.q = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        Runnable runnable = this.q;
        switch (i) {
            case 0:
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                int i2 = SettingsActivity.s;
                runnable.run();
                break;
        }
    }
}
