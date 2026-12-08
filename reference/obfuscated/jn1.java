package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class jn1 {
    public static final pn1 a;
    public static final gg b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new qn1();
        } else {
            a = new pn1();
        }
        b = new gg(6, Float.class, "translationAlpha");
        new gg(7, Rect.class, "clipBounds");
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.Q0(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) {
        a.R0(view, i);
    }
}
