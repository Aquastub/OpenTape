package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class sb extends am {
    public final /* synthetic */ int b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(sm smVar, int i) {
        super(smVar);
        this.b = i;
        smVar.getClass();
        switch (i) {
            case 2:
                super(smVar);
                this.c = 7;
                break;
            case 3:
                super(smVar);
                this.c = 7;
                break;
            case 4:
                super(smVar);
                this.c = 9;
                break;
            default:
                this.c = 6;
                break;
        }
    }

    @Override // defpackage.am
    public final int a() {
        switch (this.b) {
        }
        return this.c;
    }

    @Override // defpackage.am
    public final boolean b(ur1 ur1Var) {
        switch (this.b) {
            case 0:
                return ur1Var.j.b;
            case 1:
                return ur1Var.j.d;
            case 2:
                return ur1Var.j.a == 2;
            case 3:
                int i = ur1Var.j.a;
                if (i != 3) {
                    return Build.VERSION.SDK_INT >= 30 && i == 6;
                }
                return true;
            default:
                return ur1Var.j.e;
        }
    }

    @Override // defpackage.am
    public final boolean c(Object obj) {
        boolean booleanValue;
        switch (this.b) {
            case 0:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                os0 os0Var = (os0) obj;
                os0Var.getClass();
                int i = Build.VERSION.SDK_INT;
                boolean z = os0Var.a;
                if (i >= 26) {
                    if (z && os0Var.b) {
                        return false;
                    }
                } else if (z) {
                    return false;
                }
                return true;
            case 3:
                os0 os0Var2 = (os0) obj;
                os0Var2.getClass();
                return !os0Var2.a || os0Var2.c;
            default:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !booleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(tb tbVar) {
        super(tbVar);
        this.b = 1;
        tbVar.getClass();
        this.c = 5;
    }
}
