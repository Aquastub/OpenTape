package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ba1 implements Comparable {
    public int A;
    public boolean p;
    public float t;
    public int q = -1;
    public int r = -1;
    public int s = 0;
    public boolean u = false;
    public final float[] v = new float[9];
    public final float[] w = new float[9];
    public la[] x = new la[16];
    public int y = 0;
    public int z = 0;

    public ba1(int i) {
        this.A = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.q - ((ba1) obj).q;
    }

    public final void d(la laVar) {
        int i = 0;
        while (true) {
            int i2 = this.y;
            la[] laVarArr = this.x;
            if (i >= i2) {
                if (i2 >= laVarArr.length) {
                    this.x = (la[]) Arrays.copyOf(laVarArr, laVarArr.length * 2);
                }
                la[] laVarArr2 = this.x;
                int i3 = this.y;
                laVarArr2[i3] = laVar;
                this.y = i3 + 1;
                return;
            }
            if (laVarArr[i] == laVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void e(la laVar) {
        int i = this.y;
        int i2 = 0;
        while (i2 < i) {
            if (this.x[i2] == laVar) {
                while (i2 < i - 1) {
                    la[] laVarArr = this.x;
                    int i3 = i2 + 1;
                    laVarArr[i2] = laVarArr[i3];
                    i2 = i3;
                }
                this.y--;
                return;
            }
            i2++;
        }
    }

    public final void g() {
        this.A = 5;
        this.s = 0;
        this.q = -1;
        this.r = -1;
        this.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.u = false;
        int i = this.y;
        for (int i2 = 0; i2 < i; i2++) {
            this.x[i2] = null;
        }
        this.y = 0;
        this.z = 0;
        this.p = false;
        Arrays.fill(this.w, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final void h(kk0 kk0Var, float f) {
        this.t = f;
        this.u = true;
        int i = this.y;
        this.r = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.x[i2].h(kk0Var, this, false);
        }
        this.y = 0;
    }

    public final void i(kk0 kk0Var, la laVar) {
        int i = this.y;
        for (int i2 = 0; i2 < i; i2++) {
            this.x[i2].i(kk0Var, laVar, false);
        }
        this.y = 0;
    }

    public final String toString() {
        return "" + this.q;
    }
}
