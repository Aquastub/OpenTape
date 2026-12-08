package defpackage;

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cm1 extends rn0 {
    public final /* synthetic */ int t;

    public cm1(int i, Class cls, int i2, int i3, int i4) {
        this.t = i4;
        this.p = i;
        this.s = cls;
        this.r = i2;
        this.q = i3;
    }

    @Override // defpackage.rn0
    public final Object c(View view) {
        switch (this.t) {
            case 0:
                return Boolean.valueOf(km1.c(view));
            case 1:
                return km1.a(view);
            case 2:
                return mm1.b(view);
            default:
                return Boolean.valueOf(km1.b(view));
        }
    }

    @Override // defpackage.rn0
    public final void d(View view, Object obj) {
        switch (this.t) {
            case 0:
                km1.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                km1.e(view, (CharSequence) obj);
                break;
            case 2:
                mm1.c(view, (CharSequence) obj);
                break;
            default:
                km1.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.rn0
    public final boolean g(Object obj, Object obj2) {
        boolean equals;
        switch (this.t) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                equals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
        return !equals;
    }
}
