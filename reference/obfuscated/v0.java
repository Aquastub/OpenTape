package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class v0 extends ClickableSpan {
    public final int p;
    public final l1 q;
    public final int r;

    public v0(int i, l1 l1Var, int i2) {
        this.p = i;
        this.q = l1Var;
        this.r = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.p);
        this.q.a.performAction(this.r, bundle);
    }
}
