package defpackage;

import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ MainActivity q;
    public final /* synthetic */ String r;

    public /* synthetic */ in0(MainActivity mainActivity, String str, int i) {
        this.p = i;
        this.q = mainActivity;
        this.r = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.p) {
            case 0:
                MainActivity mainActivity = this.q;
                String str = this.r;
                mainActivity.y1 = false;
                mainActivity.s0(2, str);
                break;
            default:
                MainActivity mainActivity2 = this.q;
                String str2 = this.r;
                byte[] bArr = MainActivity.U1;
                mc1.b(mainActivity2, "export_used_tool", str2);
                break;
        }
    }
}
