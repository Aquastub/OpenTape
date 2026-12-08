package defpackage;

import android.view.View;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l20 implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ a30 q;
    public final /* synthetic */ String r;
    public final /* synthetic */ View s;

    public /* synthetic */ l20(a30 a30Var, View view, String str) {
        this.p = 0;
        this.q = a30Var;
        this.s = view;
        this.r = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        View view2 = this.s;
        String str = this.r;
        a30 a30Var = this.q;
        switch (i) {
            case 0:
                boolean z = !view2.isActivated();
                a30.w(view2, z);
                String[] strArr = j20.a;
                TapeeApp.v.P(str, "zoom_audio", z);
                a30.v(view2, j20.i(str));
                a30Var.a.r();
                a30Var.x();
                break;
            case 1:
                boolean z2 = !view2.isActivated();
                String[] strArr2 = j20.a;
                TapeeApp.v.P(str, "rectime", z2);
                a30Var.j();
                break;
            default:
                boolean z3 = !view2.isActivated();
                String[] strArr3 = j20.a;
                TapeeApp.v.P(str, "vintage_audio", z3);
                a30Var.a.r();
                a30Var.x();
                a30Var.f.post(new p20(a30Var, 0));
                break;
        }
    }

    public /* synthetic */ l20(a30 a30Var, String str, View view, int i) {
        this.p = i;
        this.q = a30Var;
        this.r = str;
        this.s = view;
    }
}
