package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class up0 extends FrameLayout implements dj {
    public final CollapsibleActionView p;

    /* JADX WARN: Multi-variable type inference failed */
    public up0(View view) {
        super(view.getContext());
        this.p = (CollapsibleActionView) view;
        addView(view);
    }
}
