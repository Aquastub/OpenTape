package defpackage;

import android.util.Log;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ja1 {
    public int a;
    public int b;
    public final h60 c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final k70 h;

    public ja1(int i, int i2, k70 k70Var, vf vfVar) {
        h60 h60Var = k70Var.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.a = i;
        this.b = i2;
        this.c = h60Var;
        vfVar.a(new u70(this, 18));
        this.h = k70Var;
    }

    public final void a() {
        HashSet hashSet = this.e;
        if (this.f) {
            return;
        }
        this.f = true;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vf vfVar = (vf) obj;
            synchronized (vfVar) {
                try {
                    if (!vfVar.a) {
                        vfVar.a = true;
                        vfVar.c = true;
                        uf ufVar = vfVar.b;
                        if (ufVar != null) {
                            try {
                                ufVar.onCancel();
                            } catch (Throwable th) {
                                synchronized (vfVar) {
                                    vfVar.c = false;
                                    vfVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (vfVar) {
                            vfVar.c = false;
                            vfVar.notifyAll();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (c70.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        int A = fo.A(i2);
        h60 h60Var = this.c;
        if (A == 0) {
            if (this.a != 1) {
                if (c70.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h60Var + " mFinalState = " + ev.D(this.a) + " -> " + ev.D(i) + ". ");
                }
                this.a = i;
                return;
            }
            return;
        }
        if (A == 1) {
            if (this.a == 1) {
                if (c70.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h60Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + ev.C(this.b) + " to ADDING.");
                }
                this.a = 2;
                this.b = 2;
                return;
            }
            return;
        }
        if (A != 2) {
            return;
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h60Var + " mFinalState = " + ev.D(this.a) + " -> REMOVED. mLifecycleImpact  = " + ev.C(this.b) + " to REMOVING.");
        }
        this.a = 1;
        this.b = 3;
    }

    public final void d() {
        int i = this.b;
        k70 k70Var = this.h;
        if (i != 2) {
            if (i == 3) {
                h60 h60Var = k70Var.c;
                View H = h60Var.H();
                if (c70.G(2)) {
                    Log.v("FragmentManager", "Clearing focus " + H.findFocus() + " on view " + H + " for Fragment " + h60Var);
                }
                H.clearFocus();
                return;
            }
            return;
        }
        h60 h60Var2 = k70Var.c;
        View findFocus = h60Var2.W.findFocus();
        if (findFocus != null) {
            h60Var2.d().k = findFocus;
            if (c70.G(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + h60Var2);
            }
        }
        View H2 = this.c.H();
        if (H2.getParent() == null) {
            k70Var.b();
            H2.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (H2.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && H2.getVisibility() == 0) {
            H2.setVisibility(4);
        }
        g60 g60Var = h60Var2.Z;
        H2.setAlpha(g60Var == null ? 1.0f : g60Var.j);
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + ev.D(this.a) + "} {mLifecycleImpact = " + ev.C(this.b) + "} {mFragment = " + this.c + "}";
    }
}
