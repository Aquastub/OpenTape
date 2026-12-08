package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hv0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ iv0 q;

    public /* synthetic */ hv0(iv0 iv0Var, int i) {
        this.p = i;
        this.q = iv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        int i = this.p;
        iv0 iv0Var = this.q;
        switch (i) {
            case 0:
                iv0Var.X();
                bf bfVar = iv0Var.b0;
                if (bfVar != null) {
                    bfVar.run();
                }
                iv0Var.c0.postDelayed(this, (iv0Var.X && iv0Var.V()) ? 500L : 1005 - (System.currentTimeMillis() % 1000));
                break;
            case 1:
                iv0Var.m0 = false;
                iv0Var.l0 = SystemClock.elapsedRealtime();
                if (!iv0Var.z() || !iv0Var.r0 || (bitmap = iv0Var.q0) == null || bitmap.getWidth() != ((int) iv0Var.c) || iv0Var.q0.getHeight() != ((int) iv0Var.d) || SystemClock.elapsedRealtime() - iv0Var.k0 >= 1500 || !((SharedPreferences) TapeeApp.v.q).getBoolean("osd_zoom", true)) {
                    iv0Var.X();
                    break;
                } else {
                    iv0Var.I();
                    break;
                }
                break;
            case 2:
                iv0Var.X();
                bf bfVar2 = iv0Var.b0;
                if (bfVar2 != null) {
                    bfVar2.run();
                    break;
                }
                break;
            default:
                long elapsedRealtime = 5000 - (SystemClock.elapsedRealtime() - iv0Var.Y);
                if (elapsedRealtime <= 0) {
                    iv0Var.X();
                    bf bfVar3 = iv0Var.b0;
                    if (bfVar3 != null) {
                        bfVar3.run();
                        break;
                    }
                } else {
                    iv0Var.c0.postDelayed(this, elapsedRealtime);
                    break;
                }
                break;
        }
    }
}
