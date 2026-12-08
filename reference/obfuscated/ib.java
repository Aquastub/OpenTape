package defpackage;

import android.window.BackEvent;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ib {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public ib(BackEvent backEvent) {
        backEvent.getClass();
        float l = i1.l(backEvent);
        float m = i1.m(backEvent);
        float h = i1.h(backEvent);
        int k = i1.k(backEvent);
        this.a = l;
        this.b = m;
        this.c = h;
        this.d = k;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
