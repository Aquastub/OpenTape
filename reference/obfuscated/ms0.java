package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ms0 extends am {
    public static final String c = cm0.i("NetworkMeteredCtrlr");
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(sm smVar) {
        super(smVar);
        smVar.getClass();
        this.b = 7;
    }

    @Override // defpackage.am
    public final int a() {
        return this.b;
    }

    @Override // defpackage.am
    public final boolean b(ur1 ur1Var) {
        return ur1Var.j.a == 5;
    }

    @Override // defpackage.am
    public final boolean c(Object obj) {
        os0 os0Var = (os0) obj;
        os0Var.getClass();
        boolean z = os0Var.a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z && os0Var.c) ? false : true;
        }
        cm0.e().a(c, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !z;
    }
}
