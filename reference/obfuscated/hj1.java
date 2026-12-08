package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hj1 extends px0 {
    public int[] a;
    public int b;

    @Override // defpackage.px0
    public final Object a() {
        return new gj1(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.px0
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // defpackage.px0
    public final int d() {
        return this.b;
    }
}
