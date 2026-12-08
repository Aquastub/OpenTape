package defpackage;

import com.sun.jna.Function;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class uc0 {
    public final uc0[] a;
    public final int b;
    public final int c;

    public uc0(int i, int i2) {
        this.a = null;
        this.b = i;
        int i3 = i2 & 7;
        this.c = i3 == 0 ? 8 : i3;
    }

    public uc0() {
        this.a = new uc0[Function.MAX_NARGS];
        this.b = 0;
        this.c = 0;
    }
}
