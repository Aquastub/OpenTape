package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.e;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wv0 extends v91 {
    public gv0 c;
    public gv0 d;

    public static int f(View view, xx xxVar) {
        return ((xxVar.c(view) / 2) + xxVar.e(view)) - ((xxVar.l() / 2) + xxVar.k());
    }

    public static View g(e eVar, xx xxVar) {
        int v = eVar.v();
        View view = null;
        if (v == 0) {
            return null;
        }
        int l = (xxVar.l() / 2) + xxVar.k();
        int i = DescriptorProtos.Edition.EDITION_MAX_VALUE;
        for (int i2 = 0; i2 < v; i2++) {
            View u = eVar.u(i2);
            int abs = Math.abs(((xxVar.c(u) / 2) + xxVar.e(u)) - l);
            if (abs < i) {
                view = u;
                i = abs;
            }
        }
        return view;
    }

    @Override // defpackage.v91
    public final int[] a(e eVar, View view) {
        int[] iArr = new int[2];
        if (eVar.d()) {
            iArr[0] = f(view, h(eVar));
        } else {
            iArr[0] = 0;
        }
        if (eVar.e()) {
            iArr[1] = f(view, i(eVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // defpackage.v91
    public final jk0 b(e eVar) {
        if (eVar instanceof l11) {
            return new vv0(this, this.a.getContext());
        }
        return null;
    }

    @Override // defpackage.v91
    public final View c(e eVar) {
        if (eVar.e()) {
            return g(eVar, i(eVar));
        }
        if (eVar.d()) {
            return g(eVar, h(eVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v91
    public final int d(e eVar, int i, int i2) {
        PointF a;
        int B = eVar.B();
        if (B != 0) {
            View view = null;
            xx i3 = eVar.e() ? i(eVar) : eVar.d() ? h(eVar) : null;
            if (i3 != null) {
                int v = eVar.v();
                boolean z = false;
                int i4 = Integer.MAX_VALUE;
                int i5 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i6 = 0; i6 < v; i6++) {
                    View u = eVar.u(i6);
                    if (u != null) {
                        int f = f(u, i3);
                        if (f <= 0 && f > i5) {
                            view2 = u;
                            i5 = f;
                        }
                        if (f >= 0 && f < i4) {
                            view = u;
                            i4 = f;
                        }
                    }
                }
                boolean z2 = !eVar.d() ? i2 <= 0 : i <= 0;
                if (z2 && view != null) {
                    return e.G(view);
                }
                if (!z2 && view2 != null) {
                    return e.G(view2);
                }
                if (z2) {
                    view = view2;
                }
                if (view != null) {
                    int G = e.G(view);
                    int B2 = eVar.B();
                    if ((eVar instanceof l11) && (a = ((l11) eVar).a(B2 - 1)) != null && (a.x < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || a.y < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
                        z = true;
                    }
                    int i7 = G + (z == z2 ? -1 : 1);
                    if (i7 >= 0 && i7 < B) {
                        return i7;
                    }
                }
            }
        }
        return -1;
    }

    public final xx h(e eVar) {
        gv0 gv0Var = this.d;
        if (gv0Var == null || ((e) gv0Var.b) != eVar) {
            this.d = new gv0(eVar, 0);
        }
        return this.d;
    }

    public final xx i(e eVar) {
        gv0 gv0Var = this.c;
        if (gv0Var == null || ((e) gv0Var.b) != eVar) {
            this.c = new gv0(eVar, 1);
        }
        return this.c;
    }
}
