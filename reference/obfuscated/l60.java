package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class l60 extends vs implements en1, uj0, k3, k51, h70 {
    public final /* synthetic */ g7 A;
    public final g7 w;
    public final g7 x;
    public final Handler y;
    public final d70 z;

    public l60(g7 g7Var) {
        this.A = g7Var;
        Handler handler = new Handler();
        this.z = new d70();
        this.w = g7Var;
        this.x = g7Var;
        this.y = handler;
    }

    @Override // defpackage.vs
    public final View Y(int i) {
        return this.A.findViewById(i);
    }

    @Override // defpackage.vs
    public final boolean Z() {
        Window window = this.A.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.k3
    public final j3 getActivityResultRegistry() {
        return this.A.getActivityResultRegistry();
    }

    @Override // defpackage.uj0
    public final nj0 getLifecycle() {
        return this.A.mFragmentLifecycleRegistry;
    }

    @Override // defpackage.k51
    public final h51 getSavedStateRegistry() {
        return this.A.getSavedStateRegistry();
    }

    @Override // defpackage.en1
    public final dn1 getViewModelStore() {
        return this.A.getViewModelStore();
    }

    @Override // defpackage.h70
    public final void h(h60 h60Var) {
        this.A.onAttachFragment(h60Var);
    }
}
