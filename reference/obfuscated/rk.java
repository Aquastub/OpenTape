package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class rk extends Dialog implements uj0, k51 {
    public xj0 p;
    public final i51 q;
    public final ju0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(Context context, int i) {
        super(context, i);
        context.getClass();
        this.q = new i51(new j51(this, new c51(this, 1)));
        this.r = new ju0(new o4(this, 8));
    }

    public static void a(rk rkVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // defpackage.uj0
    public final nj0 getLifecycle() {
        xj0 xj0Var = this.p;
        if (xj0Var != null) {
            return xj0Var;
        }
        xj0 xj0Var2 = new xj0(this);
        this.p = xj0Var2;
        return xj0Var2;
    }

    @Override // defpackage.k51
    public final h51 getSavedStateRegistry() {
        return this.q.b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.r.c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            ju0 ju0Var = this.r;
            ju0Var.e = onBackInvokedDispatcher;
            ju0Var.d(ju0Var.g);
        }
        this.q.a(bundle);
        xj0 xj0Var = this.p;
        if (xj0Var == null) {
            xj0Var = new xj0(this);
            this.p = xj0Var;
        }
        xj0Var.e(lj0.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        onSaveInstanceState.getClass();
        this.q.b(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        xj0 xj0Var = this.p;
        if (xj0Var == null) {
            xj0Var = new xj0(this);
            this.p = xj0Var;
        }
        xj0Var.e(lj0.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        xj0 xj0Var = this.p;
        if (xj0Var == null) {
            xj0Var = new xj0(this);
            this.p = xj0Var;
        }
        xj0Var.e(lj0.ON_DESTROY);
        this.p = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        b();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        b();
        super.setContentView(view, layoutParams);
    }
}
