package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.owner.tapee.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class h60 implements ComponentCallbacks, View.OnCreateContextMenuListener, uj0, en1, db0, k51 {
    public static final Object k0 = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public c70 H;
    public l60 I;
    public h60 K;
    public int L;
    public int M;
    public String N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean U;
    public ViewGroup V;
    public View W;
    public boolean X;
    public g60 Z;
    public boolean a0;
    public boolean b0;
    public String c0;
    public xj0 e0;
    public p70 f0;
    public i51 h0;
    public final ArrayList i0;
    public final e60 j0;
    public Bundle q;
    public SparseArray r;
    public Bundle s;
    public Boolean t;
    public Bundle v;
    public h60 w;
    public int y;
    public int p = -1;
    public String u = UUID.randomUUID().toString();
    public String x = null;
    public Boolean z = null;
    public d70 J = new d70();
    public boolean T = true;
    public boolean Y = true;
    public mj0 d0 = mj0.t;
    public final pr0 g0 = new pr0();

    public h60() {
        new AtomicInteger();
        this.i0 = new ArrayList();
        this.j0 = new e60(this);
        l();
    }

    public void B() {
        this.U = true;
    }

    public void C() {
        this.U = true;
    }

    public void E(Bundle bundle) {
        this.U = true;
    }

    public void F(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.J.M();
        this.F = true;
        this.f0 = new p70(this, getViewModelStore());
        View u = u(layoutInflater, viewGroup, bundle);
        this.W = u;
        p70 p70Var = this.f0;
        if (u == null) {
            if (p70Var.r == null) {
                this.f0 = null;
                return;
            } else {
                t0.o("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        p70Var.b();
        View view = this.W;
        p70 p70Var2 = this.f0;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, p70Var2);
        View view2 = this.W;
        p70 p70Var3 = this.f0;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, p70Var3);
        View view3 = this.W;
        p70 p70Var4 = this.f0;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, p70Var4);
        this.g0.d(this.f0);
    }

    public final Context G() {
        Context g = g();
        if (g != null) {
            return g;
        }
        t0.o(ev.n("Fragment ", this, " not attached to a context."));
        return null;
    }

    public final View H() {
        View view = this.W;
        if (view != null) {
            return view;
        }
        t0.o(ev.n("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    public final void I(int i, int i2, int i3, int i4) {
        if (this.Z == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        d().b = i;
        d().c = i2;
        d().d = i3;
        d().e = i4;
    }

    public final void J(Bundle bundle) {
        c70 c70Var = this.H;
        if (c70Var == null || !(c70Var.F || c70Var.G)) {
            this.v = bundle;
        } else {
            t0.o("Fragment already added and state has been saved");
        }
    }

    public final void K(Intent intent, int i, Bundle bundle) {
        if (this.I == null) {
            t0.o(ev.n("Fragment ", this, " not attached to Activity"));
            return;
        }
        c70 i2 = i();
        if (i2.A != null) {
            i2.D.addLast(new z60(this.u, i));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            i2.A.a(intent, null);
            return;
        }
        l60 l60Var = i2.u;
        if (i == -1) {
            l60Var.x.startActivity(intent, bundle);
        } else {
            l60Var.getClass();
            t0.o("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public Activity a() {
        return e();
    }

    public vs b() {
        return new f60(this);
    }

    public void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.L));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.M));
        printWriter.print(" mTag=");
        printWriter.println(this.N);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.p);
        printWriter.print(" mWho=");
        printWriter.print(this.u);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.G);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.A);
        printWriter.print(" mRemoving=");
        printWriter.print(this.B);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.C);
        printWriter.print(" mInLayout=");
        printWriter.println(this.D);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.O);
        printWriter.print(" mDetached=");
        printWriter.print(this.P);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.T);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.S);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.Q);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Y);
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.H);
        }
        if (this.I != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.I);
        }
        if (this.K != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.K);
        }
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.v);
        }
        if (this.q != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.q);
        }
        if (this.r != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.r);
        }
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.s);
        }
        h60 k = k(false);
        if (k != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(k);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        g60 g60Var = this.Z;
        printWriter.println(g60Var == null ? false : g60Var.a);
        g60 g60Var2 = this.Z;
        if ((g60Var2 == null ? 0 : g60Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            g60 g60Var3 = this.Z;
            printWriter.println(g60Var3 == null ? 0 : g60Var3.b);
        }
        g60 g60Var4 = this.Z;
        if ((g60Var4 == null ? 0 : g60Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            g60 g60Var5 = this.Z;
            printWriter.println(g60Var5 == null ? 0 : g60Var5.c);
        }
        g60 g60Var6 = this.Z;
        if ((g60Var6 == null ? 0 : g60Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            g60 g60Var7 = this.Z;
            printWriter.println(g60Var7 == null ? 0 : g60Var7.d);
        }
        g60 g60Var8 = this.Z;
        if ((g60Var8 == null ? 0 : g60Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            g60 g60Var9 = this.Z;
            printWriter.println(g60Var9 == null ? 0 : g60Var9.e);
        }
        if (this.V != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.V);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.W);
        }
        if (g() != null) {
            dn1 viewModelStore = getViewModelStore();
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
                printWriter.print(str);
                printWriter.println("Loaders:");
                if (ga1Var.r > 0) {
                    if (ga1Var.c(0) != null) {
                        te0.y();
                        return;
                    }
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(ga1Var.p[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("Child " + this.J + ":");
        this.J.v(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final g60 d() {
        if (this.Z == null) {
            g60 g60Var = new g60();
            Object obj = k0;
            g60Var.g = obj;
            g60Var.h = obj;
            g60Var.i = obj;
            g60Var.j = 1.0f;
            g60Var.k = null;
            this.Z = g60Var;
        }
        return this.Z;
    }

    public final m60 e() {
        l60 l60Var = this.I;
        if (l60Var == null) {
            return null;
        }
        return l60Var.w;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final c70 f() {
        if (this.I != null) {
            return this.J;
        }
        t0.o(ev.n("Fragment ", this, " has not been attached yet."));
        return null;
    }

    public final Context g() {
        l60 l60Var = this.I;
        if (l60Var == null) {
            return null;
        }
        return l60Var.x;
    }

    @Override // defpackage.db0
    public final qp getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = G().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && c70.G(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + G().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        nr0 nr0Var = new nr0(0);
        LinkedHashMap linkedHashMap = nr0Var.a;
        if (application != null) {
            linkedHashMap.put(zm1.d, application);
        }
        linkedHashMap.put(ef0.e, this);
        linkedHashMap.put(ef0.f, this);
        Bundle bundle = this.v;
        if (bundle != null) {
            linkedHashMap.put(ef0.g, bundle);
        }
        return nr0Var;
    }

    @Override // defpackage.uj0
    public final nj0 getLifecycle() {
        return this.e0;
    }

    @Override // defpackage.k51
    public final h51 getSavedStateRegistry() {
        return this.h0.b;
    }

    @Override // defpackage.en1
    public final dn1 getViewModelStore() {
        if (this.H == null) {
            t0.o("Can't access ViewModels from detached fragment");
            return null;
        }
        if (h() == 1) {
            t0.o("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.H.M.c;
        dn1 dn1Var = (dn1) hashMap.get(this.u);
        if (dn1Var != null) {
            return dn1Var;
        }
        dn1 dn1Var2 = new dn1();
        hashMap.put(this.u, dn1Var2);
        return dn1Var2;
    }

    public final int h() {
        mj0 mj0Var = this.d0;
        return (mj0Var == mj0.q || this.K == null) ? mj0Var.ordinal() : Math.min(mj0Var.ordinal(), this.K.h());
    }

    public final c70 i() {
        c70 c70Var = this.H;
        if (c70Var != null) {
            return c70Var;
        }
        t0.o(ev.n("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    public final Resources j() {
        return G().getResources();
    }

    public final h60 k(boolean z) {
        String str;
        if (z) {
            l70 l70Var = m70.a;
            m70.b(new da0(this, "Attempting to get target fragment from fragment " + this));
            m70.a(this).getClass();
        }
        h60 h60Var = this.w;
        if (h60Var != null) {
            return h60Var;
        }
        c70 c70Var = this.H;
        if (c70Var == null || (str = this.x) == null) {
            return null;
        }
        return c70Var.c.k(str);
    }

    public final void l() {
        this.e0 = new xj0(this);
        this.h0 = new i51(new j51(this, new c51(this, 1)));
        ArrayList arrayList = this.i0;
        e60 e60Var = this.j0;
        if (arrayList.contains(e60Var)) {
            return;
        }
        if (this.p < 0) {
            arrayList.add(e60Var);
            return;
        }
        h60 h60Var = e60Var.a;
        h60Var.h0.a.a();
        ef0.g0(h60Var);
    }

    public final void m() {
        l();
        this.c0 = this.u;
        this.u = UUID.randomUUID().toString();
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.G = 0;
        this.H = null;
        this.J = new d70();
        this.I = null;
        this.L = 0;
        this.M = 0;
        this.N = null;
        this.O = false;
        this.P = false;
    }

    public final boolean n() {
        return this.I != null && this.A;
    }

    public final boolean o() {
        if (this.O) {
            return true;
        }
        c70 c70Var = this.H;
        if (c70Var != null) {
            h60 h60Var = this.K;
            c70Var.getClass();
            if (h60Var == null ? false : h60Var.o()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.U = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m60 e = e();
        if (e != null) {
            e.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            t0.o(ev.n("Fragment ", this, " not attached to an activity."));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.U = true;
    }

    public final boolean p() {
        return this.G > 0;
    }

    public void q() {
        this.U = true;
    }

    public void r(int i, int i2, Intent intent) {
        if (c70.G(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void s(Context context) {
        this.U = true;
        l60 l60Var = this.I;
        if ((l60Var == null ? null : l60Var.w) != null) {
            this.U = true;
        }
    }

    public final void startActivityForResult(Intent intent, int i) {
        K(intent, i, null);
    }

    public void t(Bundle bundle) {
        Parcelable parcelable;
        this.U = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.J.S(parcelable);
            d70 d70Var = this.J;
            d70Var.F = false;
            d70Var.G = false;
            d70Var.M.f = false;
            d70Var.t(1);
        }
        d70 d70Var2 = this.J;
        if (d70Var2.t >= 1) {
            return;
        }
        d70Var2.F = false;
        d70Var2.G = false;
        d70Var2.M.f = false;
        d70Var2.t(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.u);
        if (this.L != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.L));
        }
        if (this.N != null) {
            sb.append(" tag=");
            sb.append(this.N);
        }
        sb.append(")");
        return sb.toString();
    }

    public View u(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void v() {
        this.U = true;
    }

    public void w() {
        this.U = true;
    }

    public void x() {
        this.U = true;
    }

    public LayoutInflater y(Bundle bundle) {
        l60 l60Var = this.I;
        if (l60Var == null) {
            t0.o("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        g7 g7Var = l60Var.A;
        LayoutInflater cloneInContext = g7Var.getLayoutInflater().cloneInContext(g7Var);
        cloneInContext.setFactory2(this.J.f);
        return cloneInContext;
    }

    public void z() {
        this.U = true;
    }

    public void A(Bundle bundle) {
    }

    public void D(View view) {
    }
}
