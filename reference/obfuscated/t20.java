package defpackage;

import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t20 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a30 b;
    public final /* synthetic */ o4 c;

    public /* synthetic */ t20(a30 a30Var, o4 o4Var, int i) {
        this.a = i;
        this.b = a30Var;
        this.c = o4Var;
    }

    public final void a(String str) {
        int i = this.a;
        o4 o4Var = this.c;
        a30 a30Var = this.b;
        switch (i) {
            case 0:
                ((SharedPreferences) TapeeApp.v.q).edit().putString("camcorder_title_edge", str).apply();
                o4Var.run();
                a30Var.j();
                break;
            default:
                ((SharedPreferences) TapeeApp.v.q).edit().putString("camcorder_title_color", str).apply();
                o4Var.run();
                a30Var.j();
                break;
        }
    }
}
