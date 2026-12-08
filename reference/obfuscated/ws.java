package defpackage;

import android.view.View;
import com.superwall.sdk.debug.DebugView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ DebugView q;

    public /* synthetic */ ws(DebugView debugView, int i) {
        this.p = i;
        this.q = debugView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        DebugView debugView = this.q;
        switch (i) {
            case 0:
                debugView.pressedPreview();
                break;
            case 1:
                debugView.pressedExitButton();
                break;
            case 2:
                debugView.pressedConsoleButton();
                break;
            case 3:
                debugView.pressedBottomButton();
                break;
            default:
                debugView.pressedPreview();
                break;
        }
    }
}
