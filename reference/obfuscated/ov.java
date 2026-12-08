package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.owner.tapee.R;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class ov extends h60 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler l0;
    public boolean u0;
    public Dialog w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public final ab m0 = new ab(this, 3);
    public final lv n0 = new lv(this);
    public final mv o0 = new mv(this);
    public int p0 = 0;
    public int q0 = 0;
    public boolean r0 = true;
    public boolean s0 = true;
    public int t0 = -1;
    public final io1 v0 = new io1(this, 24);
    public boolean A0 = false;

    @Override // defpackage.h60
    public void A(Bundle bundle) {
        Dialog dialog = this.w0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.p0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.q0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.r0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.s0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.t0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.h60
    public void B() {
        this.U = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            this.x0 = false;
            dialog.show();
            View decorView = this.w0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // defpackage.h60
    public void C() {
        this.U = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.h60
    public final void E(Bundle bundle) {
        Bundle bundle2;
        this.U = true;
        if (this.w0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.w0.onRestoreInstanceState(bundle2);
    }

    @Override // defpackage.h60
    public final void F(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.F(layoutInflater, viewGroup, bundle);
        if (this.W != null || this.w0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.w0.onRestoreInstanceState(bundle2);
    }

    public final void L(boolean z, boolean z2) {
        if (this.y0) {
            return;
        }
        this.y0 = true;
        this.z0 = false;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.w0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.l0.getLooper()) {
                    onDismiss(this.w0);
                } else {
                    this.l0.post(this.m0);
                }
            }
        }
        this.x0 = true;
        if (this.t0 >= 0) {
            c70 i = i();
            int i2 = this.t0;
            if (i2 < 0) {
                t0.k(ev.m(i2, "Bad id: "));
                return;
            } else {
                i.w(new b70(i, i2), z);
                this.t0 = -1;
                return;
            }
        }
        jb jbVar = new jb(i());
        jbVar.o = true;
        c70 c70Var = this.H;
        if (c70Var != null && c70Var != jbVar.p) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        jbVar.b(new o70(3, this));
        if (z) {
            jbVar.d(true);
        } else {
            jbVar.d(false);
        }
    }

    public Dialog M(Bundle bundle) {
        if (c70.G(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new rk(G(), this.q0);
    }

    public void N(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    @Override // defpackage.h60
    public final vs b() {
        return new nv(this, new f60(this));
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.x0) {
            return;
        }
        if (c70.G(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        L(true, true);
    }

    @Override // defpackage.h60
    public final void q() {
        this.U = true;
    }

    @Override // defpackage.h60
    public final void s(Context context) {
        Object obj;
        super.s(context);
        pr0 pr0Var = this.g0;
        pr0Var.getClass();
        pr0.a("observeForever");
        io1 io1Var = this.v0;
        ml0 ml0Var = new ml0(pr0Var, io1Var);
        x41 x41Var = pr0Var.b;
        u41 u41Var = x41Var.p;
        while (u41Var != null && !u41Var.p.equals(io1Var)) {
            u41Var = u41Var.r;
        }
        if (u41Var != null) {
            obj = u41Var.q;
        } else {
            u41 u41Var2 = new u41(io1Var, ml0Var);
            x41Var.s++;
            u41 u41Var3 = x41Var.q;
            if (u41Var3 == null) {
                x41Var.p = u41Var2;
                x41Var.q = u41Var2;
            } else {
                u41Var3.r = u41Var2;
                u41Var2.s = u41Var3;
                x41Var.q = u41Var2;
            }
            obj = null;
        }
        if (((ml0) obj) == null) {
            ml0Var.a(true);
        }
        if (this.z0) {
            return;
        }
        this.y0 = false;
    }

    @Override // defpackage.h60
    public void t(Bundle bundle) {
        super.t(bundle);
        this.l0 = new Handler();
        this.s0 = this.M == 0;
        if (bundle != null) {
            this.p0 = bundle.getInt("android:style", 0);
            this.q0 = bundle.getInt("android:theme", 0);
            this.r0 = bundle.getBoolean("android:cancelable", true);
            this.s0 = bundle.getBoolean("android:showsDialog", this.s0);
            this.t0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.h60
    public void w() {
        this.U = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            this.x0 = true;
            dialog.setOnDismissListener(null);
            this.w0.dismiss();
            if (!this.y0) {
                onDismiss(this.w0);
            }
            this.w0 = null;
            this.A0 = false;
        }
    }

    @Override // defpackage.h60
    public final void x() {
        this.U = true;
        if (!this.z0 && !this.y0) {
            this.y0 = true;
        }
        pr0 pr0Var = this.g0;
        pr0Var.getClass();
        pr0.a("removeObserver");
        x41 x41Var = pr0Var.b;
        WeakHashMap weakHashMap = x41Var.r;
        u41 u41Var = x41Var.p;
        while (u41Var != null && !u41Var.p.equals(this.v0)) {
            u41Var = u41Var.r;
        }
        Object obj = null;
        if (u41Var != null) {
            x41Var.s--;
            if (!weakHashMap.isEmpty()) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((w41) it.next()).a(u41Var);
                }
            }
            u41 u41Var2 = u41Var.s;
            u41 u41Var3 = u41Var.r;
            if (u41Var2 != null) {
                u41Var2.r = u41Var3;
            } else {
                x41Var.p = u41Var3;
            }
            u41 u41Var4 = u41Var.r;
            if (u41Var4 != null) {
                u41Var4.s = u41Var2;
            } else {
                x41Var.q = u41Var2;
            }
            u41Var.r = null;
            u41Var.s = null;
            obj = u41Var.q;
        }
        ml0 ml0Var = (ml0) obj;
        if (ml0Var == null) {
            return;
        }
        ml0Var.a(false);
    }

    @Override // defpackage.h60
    public final LayoutInflater y(Bundle bundle) {
        LayoutInflater y = super.y(bundle);
        boolean z = this.s0;
        if (z && !this.u0) {
            if (z && !this.A0) {
                try {
                    this.u0 = true;
                    Dialog M = M(bundle);
                    this.w0 = M;
                    if (this.s0) {
                        N(M, this.p0);
                        Context g = g();
                        if (g != null) {
                            this.w0.setOwnerActivity((Activity) g);
                        }
                        this.w0.setCancelable(this.r0);
                        this.w0.setOnCancelListener(this.n0);
                        this.w0.setOnDismissListener(this.o0);
                        this.A0 = true;
                    } else {
                        this.w0 = null;
                    }
                    this.u0 = false;
                } catch (Throwable th) {
                    this.u0 = false;
                    throw th;
                }
            }
            if (c70.G(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.w0;
            if (dialog != null) {
                return y.cloneInContext(dialog.getContext());
            }
        } else if (c70.G(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.s0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return y;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return y;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
