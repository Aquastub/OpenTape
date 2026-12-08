package defpackage;

import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ am1 b;

    public /* synthetic */ cn0(am1 am1Var, int i) {
        this.a = i;
        this.b = am1Var;
    }

    public long a() {
        int max;
        int i = this.a;
        am1 am1Var = this.b;
        switch (i) {
            case 0:
                byte[] bArr = MainActivity.U1;
                max = Math.max(0, am1Var.D());
                break;
            case 1:
                long max2 = Math.max(0, am1Var.D()) * 1000;
                long j = am1Var.r0;
                if (j <= 0) {
                    return max2;
                }
                long nanoTime = System.nanoTime() - j;
                return (nanoTime < 0 || nanoTime > 150000000) ? max2 : Math.max(0L, max2 - (nanoTime / 1000));
            default:
                byte[] bArr2 = MainActivity.U1;
                max = Math.max(0, am1Var.D());
                break;
        }
        return max * 1000;
    }
}
