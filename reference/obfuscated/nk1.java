package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class nk1 extends pk1 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nk1(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.pk1
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!qk1.g) {
                    break;
                } else {
                    break;
                }
            default:
                if (!qk1.g) {
                    break;
                } else {
                    break;
                }
        }
        return qk1.c(j, obj);
    }

    @Override // defpackage.pk1
    public final double d(long j, Object obj) {
        switch (this.b) {
        }
        return Double.longBitsToDouble(g(j, obj));
    }

    @Override // defpackage.pk1
    public final float e(long j, Object obj) {
        switch (this.b) {
        }
        return Float.intBitsToFloat(f(j, obj));
    }

    @Override // defpackage.pk1
    public final void j(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!qk1.g) {
                    qk1.l(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    qk1.k(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
            default:
                if (!qk1.g) {
                    qk1.l(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                } else {
                    qk1.k(obj, j, z ? (byte) 1 : (byte) 0);
                    break;
                }
        }
    }

    @Override // defpackage.pk1
    public final void k(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!qk1.g) {
                    qk1.l(obj, j, b);
                    break;
                } else {
                    qk1.k(obj, j, b);
                    break;
                }
            default:
                if (!qk1.g) {
                    qk1.l(obj, j, b);
                    break;
                } else {
                    qk1.k(obj, j, b);
                    break;
                }
        }
    }

    @Override // defpackage.pk1
    public final void l(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.pk1
    public final void m(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                n(Float.floatToIntBits(f), j, obj);
                break;
            default:
                n(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // defpackage.pk1
    public final boolean r() {
        switch (this.b) {
        }
        return false;
    }
}
