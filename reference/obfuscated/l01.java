package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class l01 {
    public final h01 a;
    public final ArrayList b;
    public final int c;
    public final wz d;
    public final q21 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public l01(h01 h01Var, ArrayList arrayList, int i, wz wzVar, q21 q21Var, int i2, int i3, int i4) {
        this.a = h01Var;
        this.b = arrayList;
        this.c = i;
        this.d = wzVar;
        this.e = q21Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static l01 a(l01 l01Var, int i, wz wzVar, q21 q21Var, int i2) {
        if ((i2 & 1) != 0) {
            i = l01Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            wzVar = l01Var.d;
        }
        wz wzVar2 = wzVar;
        if ((i2 & 4) != 0) {
            q21Var = l01Var.e;
        }
        q21 q21Var2 = q21Var;
        int i4 = l01Var.f;
        int i5 = l01Var.g;
        int i6 = l01Var.h;
        q21Var2.getClass();
        return new l01(l01Var.a, l01Var.b, i3, wzVar2, q21Var2, i4, i5, i6);
    }

    public final g31 b(q21 q21Var) {
        q21Var.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            t0.o("Check failed.");
            return null;
        }
        this.i++;
        wz wzVar = this.d;
        if (wzVar != null) {
            yz yzVar = (yz) wzVar.c;
            tc0 tc0Var = q21Var.a;
            yzVar.getClass();
            tc0Var.getClass();
            tc0 tc0Var2 = yzVar.b.h;
            if (tc0Var.e != tc0Var2.e || !ef0.J(tc0Var.d, tc0Var2.d)) {
                te0.v(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.i != 1) {
                te0.v(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        l01 a = a(this, i2, null, q21Var, 58);
        bf0 bf0Var = (bf0) arrayList.get(i);
        g31 a2 = bf0Var.a(a);
        if (a2 == null) {
            throw new NullPointerException("interceptor " + bf0Var + " returned null");
        }
        if (wzVar != null && i2 < arrayList.size() && a.i != 1) {
            te0.v(bf0Var, " must call proceed() exactly once", "network interceptor ");
            return null;
        }
        if (a2.v != null) {
            return a2;
        }
        te0.v(bf0Var, " returned a response with no body", "interceptor ");
        return null;
    }
}
