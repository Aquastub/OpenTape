package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kg extends mh1 {
    public static final String[] P = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final gg Q = new gg(0, PointF.class, "topLeft");
    public static final gg R = new gg(1, PointF.class, "bottomRight");
    public static final gg S = new gg(2, PointF.class, "bottomRight");
    public static final gg T = new gg(3, PointF.class, "topLeft");
    public static final gg U = new gg(4, PointF.class, "position");

    public static void K(uh1 uh1Var) {
        View view = uh1Var.b;
        HashMap hashMap = uh1Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", uh1Var.b.getParent());
    }

    @Override // defpackage.mh1
    public final void d(uh1 uh1Var) {
        K(uh1Var);
    }

    @Override // defpackage.mh1
    public final void h(uh1 uh1Var) {
        K(uh1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mh1
    public final Animator l(ViewGroup viewGroup, uh1 uh1Var, uh1 uh1Var2) {
        int i;
        kg kgVar;
        ObjectAnimator a;
        if (uh1Var == null) {
            return null;
        }
        HashMap hashMap = uh1Var.a;
        if (uh1Var2 == null) {
            return null;
        }
        HashMap hashMap2 = uh1Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = uh1Var2.b;
        Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
        Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        jn1.a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            kgVar = this;
            a = (i2 == i3 && i4 == i5) ? tt0.a(view, S, kgVar.K.C(i6, i8, i7, i9)) : tt0.a(view, T, kgVar.K.C(i2, i4, i3, i5));
        } else if (i10 == i12 && i11 == i13) {
            kgVar = this;
            a = tt0.a(view, U, kgVar.K.C(i2, i4, i3, i5));
        } else {
            kgVar = this;
            jg jgVar = new jg(view);
            ObjectAnimator a2 = tt0.a(jgVar, Q, kgVar.K.C(i2, i4, i3, i5));
            ObjectAnimator a3 = tt0.a(jgVar, R, kgVar.K.C(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(a2, a3);
            animatorSet.addListener(new hg(jgVar));
            a = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            xc.e0(viewGroup4, true);
            kgVar.p().a(new ig(viewGroup4));
        }
        return a;
    }

    @Override // defpackage.mh1
    public final String[] s() {
        return P;
    }
}
