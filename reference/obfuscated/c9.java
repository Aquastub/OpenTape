package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class c9 extends zu0 {
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ WeakReference u;
    public final /* synthetic */ i9 v;

    public c9(i9 i9Var, int i, int i2, WeakReference weakReference) {
        super(20);
        this.v = i9Var;
        this.s = i;
        this.t = i2;
        this.u = weakReference;
    }

    @Override // defpackage.zu0
    public final void a0(Typeface typeface) {
        int i;
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.s) != -1) {
            typeface = g9.a(typeface, i, (this.t & 2) != 0);
        }
        i9 i9Var = this.v;
        if (i9Var.n) {
            i9Var.l = typeface;
            TextView textView = (TextView) this.u.get();
            if (textView != null) {
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i3 = i9Var.j;
                if (isAttachedToWindow) {
                    textView.post(new d9(textView, typeface, i3, i2));
                } else {
                    i9.d(textView, typeface, i3);
                }
            }
        }
    }

    @Override // defpackage.zu0
    public final void Z(int i) {
    }
}
