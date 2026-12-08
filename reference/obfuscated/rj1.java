package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rj1 extends px0 {
    public short[] a;
    public int b;

    @Override // defpackage.px0
    public final Object a() {
        return new qj1(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.px0
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // defpackage.px0
    public final int d() {
        return this.b;
    }
}
