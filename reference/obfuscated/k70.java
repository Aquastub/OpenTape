package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentContainerView;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class k70 {
    public final n8 a;
    public final y4 b;
    public final h60 c;
    public boolean d = false;
    public int e = -1;

    public k70(n8 n8Var, y4 y4Var, ClassLoader classLoader, w60 w60Var, j70 j70Var) {
        this.a = n8Var;
        this.b = y4Var;
        h60 a = w60Var.a(j70Var.p);
        Bundle bundle = j70Var.y;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a.J(bundle);
        a.u = j70Var.q;
        a.C = j70Var.r;
        a.E = true;
        a.L = j70Var.s;
        a.M = j70Var.t;
        a.N = j70Var.u;
        a.Q = j70Var.v;
        a.B = j70Var.w;
        a.P = j70Var.x;
        a.O = j70Var.z;
        a.d0 = mj0.values()[j70Var.A];
        Bundle bundle2 = j70Var.B;
        if (bundle2 != null) {
            a.q = bundle2;
        } else {
            a.q = new Bundle();
        }
        this.c = a;
        if (c70.G(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + h60Var);
        }
        Bundle bundle = h60Var.q;
        h60Var.J.M();
        h60Var.p = 3;
        h60Var.U = false;
        h60Var.q();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onActivityCreated()"));
        }
        if (c70.G(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + h60Var);
        }
        View view = h60Var.W;
        if (view != null) {
            Bundle bundle2 = h60Var.q;
            SparseArray<Parcelable> sparseArray = h60Var.r;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                h60Var.r = null;
            }
            if (h60Var.W != null) {
                h60Var.f0.s.a(h60Var.s);
                h60Var.s = null;
            }
            h60Var.U = false;
            h60Var.E(bundle2);
            if (!h60Var.U) {
                throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onViewStateRestored()"));
            }
            if (h60Var.W != null) {
                h60Var.f0.a(lj0.ON_CREATE);
            }
        }
        h60Var.q = null;
        d70 d70Var = h60Var.J;
        d70Var.F = false;
        d70Var.G = false;
        d70Var.M.f = false;
        d70Var.t(4);
        this.a.m(false);
    }

    public final void b() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.b.p;
        h60 h60Var = this.c;
        ViewGroup viewGroup = h60Var.V;
        int i = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(h60Var);
            int i2 = indexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        h60 h60Var2 = (h60) arrayList.get(indexOf);
                        if (h60Var2.V == viewGroup && (view = h60Var2.W) != null) {
                            i = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    h60 h60Var3 = (h60) arrayList.get(i2);
                    if (h60Var3.V == viewGroup && (view2 = h60Var3.W) != null) {
                        i = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        h60Var.V.addView(h60Var.W, i);
    }

    public final void c() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto ATTACHED: " + h60Var);
        }
        h60 h60Var2 = h60Var.w;
        k70 k70Var = null;
        y4 y4Var = this.b;
        if (h60Var2 != null) {
            k70 k70Var2 = (k70) ((HashMap) y4Var.q).get(h60Var2.u);
            if (k70Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(h60Var);
                h60 h60Var3 = h60Var.w;
                sb.append(" declared target fragment ");
                sb.append(h60Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            h60Var.x = h60Var.w.u;
            h60Var.w = null;
            k70Var = k70Var2;
        } else {
            String str = h60Var.x;
            if (str != null && (k70Var = (k70) ((HashMap) y4Var.q).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(h60Var);
                sb2.append(" declared target fragment ");
                t0.o(fo.s(sb2, h60Var.x, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (k70Var != null) {
            k70Var.k();
        }
        c70 c70Var = h60Var.H;
        h60Var.I = c70Var.u;
        h60Var.K = c70Var.w;
        n8 n8Var = this.a;
        n8Var.s(false);
        ArrayList arrayList = h60Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h60 h60Var4 = ((e60) obj).a;
            h60Var4.h0.a.a();
            ef0.g0(h60Var4);
        }
        arrayList.clear();
        h60Var.J.b(h60Var.I, h60Var.b(), h60Var);
        h60Var.p = 0;
        h60Var.U = false;
        h60Var.s(h60Var.I.x);
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onAttach()"));
        }
        Iterator it = h60Var.H.n.iterator();
        while (it.hasNext()) {
            ((h70) it.next()).h(h60Var);
        }
        d70 d70Var = h60Var.J;
        d70Var.F = false;
        d70Var.G = false;
        d70Var.M.f = false;
        d70Var.t(0);
        n8Var.n(false);
    }

    public final int d() {
        ja1 ja1Var;
        h60 h60Var = this.c;
        if (h60Var.H == null) {
            return h60Var.p;
        }
        int i = this.e;
        int ordinal = h60Var.d0.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (h60Var.C) {
            boolean z = h60Var.D;
            int i3 = this.e;
            if (z) {
                i = Math.max(i3, 2);
                View view = h60Var.W;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = i3 < 4 ? Math.min(i, h60Var.p) : Math.min(i, 1);
            }
        }
        if (!h60Var.A) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = h60Var.V;
        if (viewGroup != null) {
            fu f = fu.f(viewGroup, h60Var.i().E());
            ja1 d = f.d(h60Var);
            int i4 = d != null ? d.b : 0;
            ArrayList arrayList = f.c;
            int size = arrayList.size();
            while (true) {
                if (i2 >= size) {
                    ja1Var = null;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                ja1Var = (ja1) obj;
                h60 h60Var2 = ja1Var.c;
                h60Var2.getClass();
                if (h60Var2 == h60Var && !ja1Var.f) {
                    break;
                }
            }
            i2 = (ja1Var == null || !(i4 == 0 || i4 == 1)) ? i4 : ja1Var.b;
        }
        if (i2 == 2) {
            i = Math.min(i, 6);
        } else if (i2 == 3) {
            i = Math.max(i, 3);
        } else if (h60Var.B) {
            i = h60Var.p() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (h60Var.X && h60Var.p < 5) {
            i = Math.min(i, 4);
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + h60Var);
        }
        return i;
    }

    public final void e() {
        Parcelable parcelable;
        int i = 3;
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto CREATED: " + h60Var);
        }
        boolean z = h60Var.b0;
        Bundle bundle = h60Var.q;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                h60Var.J.S(parcelable);
                d70 d70Var = h60Var.J;
                d70Var.F = false;
                d70Var.G = false;
                d70Var.M.f = false;
                d70Var.t(1);
            }
            h60Var.p = 1;
            return;
        }
        n8 n8Var = this.a;
        n8Var.t(false);
        Bundle bundle2 = h60Var.q;
        h60Var.J.M();
        h60Var.p = 1;
        h60Var.U = false;
        h60Var.e0.a(new p01(h60Var, i));
        h60Var.h0.a(bundle2);
        h60Var.t(bundle2);
        h60Var.b0 = true;
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onCreate()"));
        }
        h60Var.e0.e(lj0.ON_CREATE);
        n8Var.o(false);
    }

    public final void f() {
        String str;
        h60 h60Var = this.c;
        if (h60Var.C) {
            return;
        }
        if (c70.G(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + h60Var);
        }
        LayoutInflater y = h60Var.y(h60Var.q);
        ViewGroup viewGroup = h60Var.V;
        if (viewGroup == null) {
            int i = h60Var.M;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    t0.k(ev.n("Cannot create fragment ", h60Var, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) h60Var.H.v.Y(i);
                if (viewGroup == null) {
                    if (!h60Var.E) {
                        try {
                            str = h60Var.j().getResourceName(h60Var.M);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(h60Var.M) + " (" + str + ") for fragment " + h60Var);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    l70 l70Var = m70.a;
                    m70.b(new n70(h60Var, viewGroup, 1));
                    m70.a(h60Var).getClass();
                }
            }
        }
        h60Var.V = viewGroup;
        h60Var.F(y, viewGroup, h60Var.q);
        View view = h60Var.W;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            h60Var.W.setTag(R.id.fragment_container_view_tag, h60Var);
            if (viewGroup != null) {
                b();
            }
            if (h60Var.O) {
                h60Var.W.setVisibility(8);
            }
            View view2 = h60Var.W;
            WeakHashMap weakHashMap = pm1.a;
            boolean isAttachedToWindow = view2.isAttachedToWindow();
            View view3 = h60Var.W;
            if (isAttachedToWindow) {
                view3.requestApplyInsets();
            } else {
                view3.addOnAttachStateChangeListener(new zf(view3, 1));
            }
            h60Var.D(h60Var.W);
            h60Var.J.t(2);
            this.a.y(false);
            int visibility = h60Var.W.getVisibility();
            h60Var.d().j = h60Var.W.getAlpha();
            if (h60Var.V != null && visibility == 0) {
                View findFocus = h60Var.W.findFocus();
                if (findFocus != null) {
                    h60Var.d().k = findFocus;
                    if (c70.G(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + h60Var);
                    }
                }
                h60Var.W.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        h60Var.p = 2;
    }

    public final void g() {
        h60 k;
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom CREATED: " + h60Var);
        }
        boolean z = true;
        int i = 0;
        boolean z2 = h60Var.B && !h60Var.p();
        y4 y4Var = this.b;
        if (z2) {
        }
        if (!z2) {
            g70 g70Var = (g70) y4Var.s;
            if (!((g70Var.a.containsKey(h60Var.u) && g70Var.d) ? g70Var.e : true)) {
                String str = h60Var.x;
                if (str != null && (k = y4Var.k(str)) != null && k.Q) {
                    h60Var.w = k;
                }
                h60Var.p = 0;
                return;
            }
        }
        l60 l60Var = h60Var.I;
        if (l60Var != null) {
            z = ((g70) y4Var.s).e;
        } else {
            g7 g7Var = l60Var.x;
            if (g7Var != null) {
                z = true ^ g7Var.isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((g70) y4Var.s).b(h60Var);
        }
        h60Var.J.k();
        h60Var.e0.e(lj0.ON_DESTROY);
        h60Var.p = 0;
        h60Var.U = false;
        h60Var.b0 = false;
        h60Var.v();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onDestroy()"));
        }
        this.a.p(false);
        ArrayList q = y4Var.q();
        int size = q.size();
        while (i < size) {
            Object obj = q.get(i);
            i++;
            k70 k70Var = (k70) obj;
            if (k70Var != null) {
                h60 h60Var2 = k70Var.c;
                if (h60Var.u.equals(h60Var2.x)) {
                    h60Var2.w = h60Var;
                    h60Var2.x = null;
                }
            }
        }
        String str2 = h60Var.x;
        if (str2 != null) {
            h60Var.w = y4Var.k(str2);
        }
        y4Var.z(this);
    }

    public final void h() {
        View view;
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + h60Var);
        }
        ViewGroup viewGroup = h60Var.V;
        if (viewGroup != null && (view = h60Var.W) != null) {
            viewGroup.removeView(view);
        }
        h60Var.J.t(1);
        if (h60Var.W != null) {
            p70 p70Var = h60Var.f0;
            p70Var.b();
            if (p70Var.r.i.compareTo(mj0.r) >= 0) {
                h60Var.f0.a(lj0.ON_DESTROY);
            }
        }
        h60Var.p = 1;
        h60Var.U = false;
        h60Var.w();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onDestroyView()"));
        }
        dn1 viewModelStore = h60Var.getViewModelStore();
        viewModelStore.getClass();
        pp ppVar = pp.b;
        ppVar.getClass();
        y4 y4Var = new y4(viewModelStore, ol0.b, ppVar);
        fi a = x11.a(ol0.class);
        String b = a.b();
        if (b == null) {
            t0.k("Local and anonymous classes can not be ViewModels");
            return;
        }
        ga1 ga1Var = ((ol0) y4Var.v(a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b))).a;
        if (ga1Var.r > 0) {
            ga1Var.c(0).getClass();
            te0.y();
            return;
        }
        h60Var.F = false;
        this.a.z(false);
        h60Var.V = null;
        h60Var.W = null;
        h60Var.f0 = null;
        h60Var.g0.d(null);
        h60Var.D = false;
    }

    public final void i() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + h60Var);
        }
        h60Var.p = -1;
        h60Var.U = false;
        h60Var.x();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onDetach()"));
        }
        d70 d70Var = h60Var.J;
        if (!d70Var.H) {
            d70Var.k();
            h60Var.J = new d70();
        }
        this.a.q(false);
        h60Var.p = -1;
        h60Var.I = null;
        h60Var.K = null;
        h60Var.H = null;
        if (!h60Var.B || h60Var.p()) {
            g70 g70Var = (g70) this.b.s;
            if (!((g70Var.a.containsKey(h60Var.u) && g70Var.d) ? g70Var.e : true)) {
                return;
            }
        }
        if (c70.G(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + h60Var);
        }
        h60Var.m();
    }

    public final void j() {
        h60 h60Var = this.c;
        if (h60Var.C && h60Var.D && !h60Var.F) {
            if (c70.G(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + h60Var);
            }
            h60Var.F(h60Var.y(h60Var.q), null, h60Var.q);
            View view = h60Var.W;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                h60Var.W.setTag(R.id.fragment_container_view_tag, h60Var);
                if (h60Var.O) {
                    h60Var.W.setVisibility(8);
                }
                h60Var.D(h60Var.W);
                h60Var.J.t(2);
                this.a.y(false);
                h60Var.p = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        y4 y4Var = this.b;
        boolean z = this.d;
        h60 h60Var = this.c;
        if (z) {
            if (c70.G(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + h60Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int d = d();
                int i = h60Var.p;
                if (d == i) {
                    if (!z2 && i == -1 && h60Var.B && !h60Var.p()) {
                        if (c70.G(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + h60Var);
                        }
                        ((g70) y4Var.s).b(h60Var);
                        y4Var.z(this);
                        if (c70.G(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + h60Var);
                        }
                        h60Var.m();
                    }
                    if (h60Var.a0) {
                        if (h60Var.W != null && (viewGroup = h60Var.V) != null) {
                            fu f = fu.f(viewGroup, h60Var.i().E());
                            if (h60Var.O) {
                                if (c70.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + h60Var);
                                }
                                f.a(3, 1, this);
                            } else {
                                if (c70.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + h60Var);
                                }
                                f.a(2, 1, this);
                            }
                        }
                        c70 c70Var = h60Var.H;
                        if (c70Var != null && h60Var.A && c70.H(h60Var)) {
                            c70Var.E = true;
                        }
                        h60Var.a0 = false;
                        h60Var.J.n();
                    }
                    this.d = false;
                    return;
                }
                if (d <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            h60Var.p = 1;
                            break;
                        case 2:
                            h60Var.D = false;
                            h60Var.p = 2;
                            break;
                        case 3:
                            if (c70.G(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + h60Var);
                            }
                            if (h60Var.W != null && h60Var.r == null) {
                                o();
                            }
                            if (h60Var.W != null && (viewGroup2 = h60Var.V) != null) {
                                fu f2 = fu.f(viewGroup2, h60Var.i().E());
                                if (c70.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + h60Var);
                                }
                                f2.a(1, 3, this);
                            }
                            h60Var.p = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            h60Var.p = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (h60Var.W != null && (viewGroup3 = h60Var.V) != null) {
                                fu f3 = fu.f(viewGroup3, h60Var.i().E());
                                int c = ev.c(h60Var.W.getVisibility());
                                if (c70.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + h60Var);
                                }
                                f3.a(c, 2, this);
                            }
                            h60Var.p = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            h60Var.p = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom RESUMED: " + h60Var);
        }
        h60Var.J.t(5);
        if (h60Var.W != null) {
            h60Var.f0.a(lj0.ON_PAUSE);
        }
        h60Var.e0.e(lj0.ON_PAUSE);
        h60Var.p = 6;
        h60Var.U = true;
        this.a.r(h60Var, false);
    }

    public final void m(ClassLoader classLoader) {
        h60 h60Var = this.c;
        Bundle bundle = h60Var.q;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        h60Var.r = h60Var.q.getSparseParcelableArray("android:view_state");
        h60Var.s = h60Var.q.getBundle("android:view_registry_state");
        h60Var.x = h60Var.q.getString("android:target_state");
        if (h60Var.x != null) {
            h60Var.y = h60Var.q.getInt("android:target_req_state", 0);
        }
        Boolean bool = h60Var.t;
        if (bool != null) {
            h60Var.Y = bool.booleanValue();
            h60Var.t = null;
        } else {
            h60Var.Y = h60Var.q.getBoolean("android:user_visible_hint", true);
        }
        if (h60Var.Y) {
            return;
        }
        h60Var.X = true;
    }

    public final void n() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto RESUMED: " + h60Var);
        }
        g60 g60Var = h60Var.Z;
        View view = g60Var == null ? null : g60Var.k;
        if (view != null) {
            if (view != h60Var.W) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != h60Var.W) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (c70.G(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(h60Var);
                sb.append(" resulting in focused view ");
                sb.append(h60Var.W.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        h60Var.d().k = null;
        h60Var.J.M();
        h60Var.J.y(true);
        h60Var.p = 7;
        h60Var.U = false;
        h60Var.z();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onResume()"));
        }
        xj0 xj0Var = h60Var.e0;
        lj0 lj0Var = lj0.ON_RESUME;
        xj0Var.e(lj0Var);
        if (h60Var.W != null) {
            h60Var.f0.r.e(lj0Var);
        }
        d70 d70Var = h60Var.J;
        d70Var.F = false;
        d70Var.G = false;
        d70Var.M.f = false;
        d70Var.t(7);
        this.a.u(h60Var, false);
        h60Var.q = null;
        h60Var.r = null;
        h60Var.s = null;
    }

    public final void o() {
        h60 h60Var = this.c;
        if (h60Var.W == null) {
            return;
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + h60Var + " with view " + h60Var.W);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        h60Var.W.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            h60Var.r = sparseArray;
        }
        Bundle bundle = new Bundle();
        h60Var.f0.s.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        h60Var.s = bundle;
    }

    public final void p() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto STARTED: " + h60Var);
        }
        h60Var.J.M();
        h60Var.J.y(true);
        h60Var.p = 5;
        h60Var.U = false;
        h60Var.B();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onStart()"));
        }
        xj0 xj0Var = h60Var.e0;
        lj0 lj0Var = lj0.ON_START;
        xj0Var.e(lj0Var);
        if (h60Var.W != null) {
            h60Var.f0.r.e(lj0Var);
        }
        d70 d70Var = h60Var.J;
        d70Var.F = false;
        d70Var.G = false;
        d70Var.M.f = false;
        d70Var.t(5);
        this.a.w(false);
    }

    public final void q() {
        boolean G = c70.G(3);
        h60 h60Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom STARTED: " + h60Var);
        }
        d70 d70Var = h60Var.J;
        d70Var.G = true;
        d70Var.M.f = true;
        d70Var.t(4);
        if (h60Var.W != null) {
            h60Var.f0.a(lj0.ON_STOP);
        }
        h60Var.e0.e(lj0.ON_STOP);
        h60Var.p = 4;
        h60Var.U = false;
        h60Var.C();
        if (!h60Var.U) {
            throw new gc1(ev.n("Fragment ", h60Var, " did not call through to super.onStop()"));
        }
        this.a.x(false);
    }

    public k70(n8 n8Var, y4 y4Var, h60 h60Var) {
        this.a = n8Var;
        this.b = y4Var;
        this.c = h60Var;
    }

    public k70(n8 n8Var, y4 y4Var, h60 h60Var, j70 j70Var) {
        this.a = n8Var;
        this.b = y4Var;
        this.c = h60Var;
        h60Var.r = null;
        h60Var.s = null;
        h60Var.G = 0;
        h60Var.D = false;
        h60Var.A = false;
        h60 h60Var2 = h60Var.w;
        h60Var.x = h60Var2 != null ? h60Var2.u : null;
        h60Var.w = null;
        Bundle bundle = j70Var.B;
        if (bundle != null) {
            h60Var.q = bundle;
        } else {
            h60Var.q = new Bundle();
        }
    }
}
