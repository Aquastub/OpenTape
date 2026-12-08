package defpackage;

import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v20 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ a30 q;
    public final /* synthetic */ String r;
    public final /* synthetic */ String s;

    public /* synthetic */ v20(a30 a30Var, String str, String str2, int i) {
        this.p = i;
        this.q = a30Var;
        this.r = str;
        this.s = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        String str = this.s;
        String str2 = this.r;
        a30 a30Var = this.q;
        switch (i) {
            case 0:
                j20.n(str2, str);
                a30Var.j();
                a30Var.x();
                break;
            default:
                ((SharedPreferences) TapeeApp.v.q).edit().putString(str2, str).apply();
                a30Var.j();
                a30Var.x();
                break;
        }
    }
}
