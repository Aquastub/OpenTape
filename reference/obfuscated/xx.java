package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.e;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class xx {
    public int a;
    public final Object b;
    public final Object c;

    public xx(e eVar) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = eVar;
    }

    public static xx a(e eVar, int i) {
        if (i == 0) {
            return new gv0(eVar, 0);
        }
        int i2 = 1;
        if (i == 1) {
            return new gv0(eVar, i2);
        }
        t0.k("invalid orientation");
        return null;
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i);

    public xx(zx zxVar) {
        this.a = 0;
        this.c = new ht();
        this.b = zxVar;
    }
}
