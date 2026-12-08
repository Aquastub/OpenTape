package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mj1 extends px0 {
    public long[] a;
    public int b;

    @Override // defpackage.px0
    public final Object a() {
        return new lj1(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.px0
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.px0
    public final int d() {
        return this.b;
    }
}
