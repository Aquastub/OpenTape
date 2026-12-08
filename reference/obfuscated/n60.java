package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n60 extends AnimationSet implements Runnable {
    public final ViewGroup p;
    public final View q;
    public boolean r;
    public boolean s;
    public boolean t;

    public n60(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.t = true;
        this.p = viewGroup;
        this.q = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.t = true;
        if (this.r) {
            return !this.s;
        }
        if (!super.getTransformation(j, transformation)) {
            this.r = true;
            xu0.a(this.p, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.r;
        ViewGroup viewGroup = this.p;
        if (z || !this.t) {
            viewGroup.endViewTransition(this.q);
            this.s = true;
        } else {
            this.t = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.t = true;
        if (this.r) {
            return !this.s;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.r = true;
            xu0.a(this.p, this);
        }
        return true;
    }
}
