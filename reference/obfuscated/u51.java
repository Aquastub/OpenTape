package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class u51 implements v51 {
    public final ScrollFeedbackProvider p;

    public u51(NestedScrollView nestedScrollView) {
        this.p = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // defpackage.v51
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.p.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.v51
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.p.onScrollProgress(i, i2, i3, i4);
    }
}
