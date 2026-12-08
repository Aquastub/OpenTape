package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jh1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public jh1(mh1 mh1Var, ja jaVar) {
        this.a = 0;
        this.c = mh1Var;
        this.b = jaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                ((hn1) this.b).k();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((ja) obj2).remove(animator);
                ((mh1) obj).C.remove(animator);
                break;
            case 1:
                ((hn1) obj2).r();
                break;
            default:
                mp1 mp1Var = (mp1) obj2;
                mp1Var.a.d(1.0f);
                ip1.e((View) obj, mp1Var);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((mh1) this.c).C.add(animator);
                break;
            case 1:
                ((hn1) this.b).p();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ jh1(Object obj, View view, int i) {
        this.a = i;
        this.b = obj;
        this.c = view;
    }
}
