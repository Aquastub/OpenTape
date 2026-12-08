package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bu extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ja1 d;
    public final /* synthetic */ du e;

    public bu(ViewGroup viewGroup, View view, boolean z, ja1 ja1Var, du duVar) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = ja1Var;
        this.e = duVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        ja1 ja1Var = this.d;
        if (z) {
            ev.a(view, ja1Var.a);
        }
        this.e.d();
        if (c70.G(2)) {
            Log.v("FragmentManager", "Animator from operation " + ja1Var + " has ended.");
        }
    }
}
