package defpackage;

import java.util.Random;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class i0 extends uz0 {
    @Override // defpackage.uz0
    public final int a(int i) {
        return (g().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.uz0
    public final int b() {
        return g().nextInt();
    }

    @Override // defpackage.uz0
    public final int c(int i) {
        return g().nextInt(i);
    }

    @Override // defpackage.uz0
    public final long e() {
        return g().nextLong();
    }

    public abstract Random g();
}
