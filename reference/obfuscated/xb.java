package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.owner.tapee.Onboarding.BeforeAfterView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xb extends ViewOutlineProvider {
    public final /* synthetic */ BeforeAfterView a;

    public xb(BeforeAfterView beforeAfterView) {
        this.a = beforeAfterView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width = view.getWidth();
        int height = view.getHeight();
        BeforeAfterView beforeAfterView = this.a;
        outline.setRoundRect(0, 0, width, height, beforeAfterView.C * beforeAfterView.B);
    }
}
