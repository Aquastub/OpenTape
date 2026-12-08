package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class a11 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ a11(e eVar, int i) {
        this.a = i;
        this.b = eVar;
    }

    public final int a(View view) {
        int right;
        int i;
        switch (this.a) {
            case 0:
                c11 c11Var = (c11) view.getLayoutParams();
                right = view.getRight() + ((c11) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) c11Var).rightMargin;
                break;
            default:
                c11 c11Var2 = (c11) view.getLayoutParams();
                right = view.getBottom() + ((c11) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) c11Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    public final int b(View view) {
        int left;
        int i;
        switch (this.a) {
            case 0:
                c11 c11Var = (c11) view.getLayoutParams();
                left = view.getLeft() - ((c11) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) c11Var).leftMargin;
                break;
            default:
                c11 c11Var2 = (c11) view.getLayoutParams();
                left = view.getTop() - ((c11) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) c11Var2).topMargin;
                break;
        }
        return left - i;
    }

    public final int c() {
        int i;
        int E;
        int i2 = this.a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                i = eVar.n;
                E = eVar.E();
                break;
            default:
                i = eVar.o;
                E = eVar.C();
                break;
        }
        return i - E;
    }

    public final int d() {
        int i = this.a;
        e eVar = this.b;
        switch (i) {
            case 0:
                return eVar.D();
            default:
                return eVar.F();
        }
    }
}
