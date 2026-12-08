package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vv0 extends jk0 {
    public final /* synthetic */ wv0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv0(wv0 wv0Var, Context context) {
        super(context);
        this.q = wv0Var;
    }

    @Override // defpackage.jk0
    public final float d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // defpackage.jk0
    public final int e(int i) {
        return Math.min(100, super.e(i));
    }

    @Override // defpackage.jk0
    public final void h(View view, k11 k11Var) {
        wv0 wv0Var = this.q;
        int[] a = wv0Var.a(wv0Var.a.getLayoutManager(), view);
        int i = a[0];
        int i2 = a[1];
        int ceil = (int) Math.ceil(e(Math.max(Math.abs(i), Math.abs(i2))) / 0.3356d);
        if (ceil > 0) {
            k11Var.a = i;
            k11Var.b = i2;
            k11Var.c = ceil;
            k11Var.e = this.j;
            k11Var.f = true;
        }
    }
}
