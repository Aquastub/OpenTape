package defpackage;

import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ MainActivity q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ String s;
    public final /* synthetic */ int t;

    public /* synthetic */ bn0(MainActivity mainActivity, boolean z, String str, int i, int i2) {
        this.p = i2;
        this.q = mainActivity;
        this.r = z;
        this.s = str;
        this.t = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.p) {
            case 0:
                MainActivity mainActivity = this.q;
                boolean z = this.r;
                String str = this.s;
                if (z) {
                    mainActivity.v1.add(str);
                }
                mainActivity.r1.postDelayed(new bn0(mainActivity, z, str, this.t, 1), 1000L);
                break;
            default:
                MainActivity mainActivity2 = this.q;
                boolean z2 = this.r;
                String str2 = this.s;
                if (z2) {
                    mainActivity2.v1.remove(str2);
                } else {
                    byte[] bArr = MainActivity.U1;
                }
                if (!mainActivity2.isFinishing() && !mainActivity2.isDestroyed()) {
                    int i = this.t;
                    if (i != 1 && i != 2) {
                        o00 o00Var = mainActivity2.C0;
                        if (!o00Var.D) {
                            o00Var.c.setVisibility(8);
                        }
                        mainActivity2.z(i, false);
                        break;
                    } else if (!mainActivity2.f0(new mk(mainActivity2, str2, i, 5)) && str2 != null) {
                        String str3 = bp0.a;
                        bp0.c.execute(new p4(14, mainActivity2.getApplicationContext(), str2));
                        break;
                    }
                } else if (z2) {
                    String str4 = bp0.a;
                    if (str2 != null) {
                        bp0.c.execute(new p4(14, mainActivity2.getApplicationContext(), str2));
                        break;
                    }
                }
                break;
        }
    }
}
