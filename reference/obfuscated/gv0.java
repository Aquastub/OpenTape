package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gv0 extends xx {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv0(e eVar, int i) {
        super(eVar);
        this.d = i;
    }

    @Override // defpackage.xx
    public final int b(View view) {
        int right;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c11 c11Var = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                right = view.getRight() + ((c11) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) c11Var).rightMargin;
                break;
            default:
                c11 c11Var2 = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                right = view.getBottom() + ((c11) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) c11Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    @Override // defpackage.xx
    public final int c(View view) {
        int A;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c11 c11Var = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                A = e.A(view) + ((ViewGroup.MarginLayoutParams) c11Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) c11Var).rightMargin;
                break;
            default:
                c11 c11Var2 = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                A = e.z(view) + ((ViewGroup.MarginLayoutParams) c11Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) c11Var2).bottomMargin;
                break;
        }
        return A + i;
    }

    @Override // defpackage.xx
    public final int d(View view) {
        int z;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c11 c11Var = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                z = e.z(view) + ((ViewGroup.MarginLayoutParams) c11Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) c11Var).bottomMargin;
                break;
            default:
                c11 c11Var2 = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                z = e.A(view) + ((ViewGroup.MarginLayoutParams) c11Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) c11Var2).rightMargin;
                break;
        }
        return z + i;
    }

    @Override // defpackage.xx
    public final int e(View view) {
        int left;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c11 c11Var = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                left = view.getLeft() - ((c11) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) c11Var).leftMargin;
                break;
            default:
                c11 c11Var2 = (c11) view.getLayoutParams();
                ((e) obj).getClass();
                left = view.getTop() - ((c11) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) c11Var2).topMargin;
                break;
        }
        return left - i;
    }

    @Override // defpackage.xx
    public final int f() {
        switch (this.d) {
            case 0:
                return ((e) this.b).n;
            default:
                return ((e) this.b).o;
        }
    }

    @Override // defpackage.xx
    public final int g() {
        int i;
        int E;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                i = eVar.n;
                E = eVar.E();
                break;
            default:
                e eVar2 = (e) obj;
                i = eVar2.o;
                E = eVar2.C();
                break;
        }
        return i - E;
    }

    @Override // defpackage.xx
    public final int h() {
        switch (this.d) {
            case 0:
                return ((e) this.b).E();
            default:
                return ((e) this.b).C();
        }
    }

    @Override // defpackage.xx
    public final int i() {
        switch (this.d) {
            case 0:
                return ((e) this.b).l;
            default:
                return ((e) this.b).m;
        }
    }

    @Override // defpackage.xx
    public final int j() {
        switch (this.d) {
            case 0:
                return ((e) this.b).m;
            default:
                return ((e) this.b).l;
        }
    }

    @Override // defpackage.xx
    public final int k() {
        switch (this.d) {
            case 0:
                return ((e) this.b).D();
            default:
                return ((e) this.b).F();
        }
    }

    @Override // defpackage.xx
    public final int l() {
        int D;
        int E;
        int i = this.d;
        Object obj = this.b;
        switch (i) {
            case 0:
                e eVar = (e) obj;
                D = eVar.n - eVar.D();
                E = eVar.E();
                break;
            default:
                e eVar2 = (e) obj;
                D = eVar2.o - eVar2.F();
                E = eVar2.C();
                break;
        }
        return D - E;
    }

    @Override // defpackage.xx
    public final int m(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((e) obj2).J(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((e) obj2).J(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // defpackage.xx
    public final int n(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((e) obj2).J(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((e) obj2).J(view, rect2);
                return rect2.top;
        }
    }

    @Override // defpackage.xx
    public final void o(int i) {
        switch (this.d) {
            case 0:
                ((e) this.b).O(i);
                break;
            default:
                ((e) this.b).P(i);
                break;
        }
    }
}
