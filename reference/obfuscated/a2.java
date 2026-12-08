package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class a2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.O = null;
                actionBarOverlayLayout.y = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.O = null;
                actionBarOverlayLayout.y = false;
                break;
            case 1:
                s6 s6Var = (s6) obj;
                ArrayList arrayList = new ArrayList(s6Var.t);
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((o6) arrayList.get(i2)).a(s6Var);
                }
                break;
            default:
                ((mh1) obj).n();
                animator.removeListener(this);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                s6 s6Var = (s6) this.b;
                ArrayList arrayList = new ArrayList(s6Var.t);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((o6) arrayList.get(i)).b(s6Var);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
