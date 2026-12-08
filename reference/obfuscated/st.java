package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.g;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class st extends d {
    public static TimeInterpolator s;
    public boolean g;
    public ArrayList h;
    public ArrayList i;
    public ArrayList j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public ArrayList o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((g) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean a(g gVar, g gVar2, hs0 hs0Var, hs0 hs0Var2) {
        int i;
        int i2;
        int i3 = hs0Var.p;
        int i4 = hs0Var.q;
        if (gVar2.shouldIgnore()) {
            int i5 = hs0Var.p;
            i2 = hs0Var.q;
            i = i5;
        } else {
            i = hs0Var2.p;
            i2 = hs0Var2.q;
        }
        if (gVar == gVar2) {
            return g(gVar, i3, i4, i, i2);
        }
        float translationX = gVar.itemView.getTranslationX();
        float translationY = gVar.itemView.getTranslationY();
        float alpha = gVar.itemView.getAlpha();
        l(gVar);
        gVar.itemView.setTranslationX(translationX);
        gVar.itemView.setTranslationY(translationY);
        gVar.itemView.setAlpha(alpha);
        l(gVar2);
        gVar2.itemView.setTranslationX(-((int) ((i - i3) - translationX)));
        gVar2.itemView.setTranslationY(-((int) ((i2 - i4) - translationY)));
        gVar2.itemView.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ArrayList arrayList = this.k;
        qt qtVar = new qt();
        qtVar.a = gVar;
        qtVar.b = gVar2;
        qtVar.c = i3;
        qtVar.d = i4;
        qtVar.e = i;
        qtVar.f = i2;
        arrayList.add(qtVar);
        return true;
    }

    @Override // androidx.recyclerview.widget.d
    public final void d(g gVar) {
        ArrayList arrayList = this.l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = gVar.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((rt) arrayList4.get(size)).a == gVar) {
                view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                c(gVar);
                arrayList4.remove(size);
            }
        }
        j(this.k, gVar);
        if (this.h.remove(gVar)) {
            view.setAlpha(1.0f);
            c(gVar);
        }
        if (this.i.remove(gVar)) {
            view.setAlpha(1.0f);
            c(gVar);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, gVar);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((rt) arrayList6.get(size4)).a == gVar) {
                    view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    c(gVar);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(gVar)) {
                view.setAlpha(1.0f);
                c(gVar);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.q.remove(gVar);
        this.o.remove(gVar);
        this.r.remove(gVar);
        this.p.remove(gVar);
        i();
    }

    @Override // androidx.recyclerview.widget.d
    public final void e() {
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.n;
        ArrayList arrayList3 = this.l;
        ArrayList arrayList4 = this.m;
        ArrayList arrayList5 = this.i;
        ArrayList arrayList6 = this.h;
        ArrayList arrayList7 = this.j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            rt rtVar = (rt) arrayList7.get(size);
            View view = rtVar.a.itemView;
            view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            c(rtVar.a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((g) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            g gVar = (g) arrayList5.get(size3);
            gVar.itemView.setAlpha(1.0f);
            c(gVar);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList.size() - 1; size4 >= 0; size4--) {
            qt qtVar = (qt) arrayList.get(size4);
            g gVar2 = qtVar.a;
            if (gVar2 != null) {
                k(qtVar, gVar2);
            }
            g gVar3 = qtVar.b;
            if (gVar3 != null) {
                k(qtVar, gVar3);
            }
        }
        arrayList.clear();
        if (f()) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList4.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    rt rtVar2 = (rt) arrayList8.get(size6);
                    View view2 = rtVar2.a.itemView;
                    view2.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    view2.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    c(rtVar2.a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList4.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    g gVar4 = (g) arrayList9.get(size8);
                    gVar4.itemView.setAlpha(1.0f);
                    c(gVar4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList3.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList2.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    qt qtVar2 = (qt) arrayList10.get(size10);
                    g gVar5 = qtVar2.a;
                    if (gVar5 != null) {
                        k(qtVar2, gVar5);
                    }
                    g gVar6 = qtVar2.b;
                    if (gVar6 != null) {
                        k(qtVar2, gVar6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList2.remove(arrayList10);
                    }
                }
            }
            h(this.q);
            h(this.p);
            h(this.o);
            h(this.r);
            ArrayList arrayList11 = this.b;
            if (arrayList11.size() <= 0) {
                arrayList11.clear();
            } else {
                arrayList11.get(0).getClass();
                te0.y();
            }
        }
    }

    @Override // androidx.recyclerview.widget.d
    public final boolean f() {
        return (this.i.isEmpty() && this.k.isEmpty() && this.j.isEmpty() && this.h.isEmpty() && this.p.isEmpty() && this.q.isEmpty() && this.o.isEmpty() && this.r.isEmpty() && this.m.isEmpty() && this.l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(g gVar, int i, int i2, int i3, int i4) {
        View view = gVar.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) gVar.itemView.getTranslationY());
        l(gVar);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(gVar);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.j;
        rt rtVar = new rt();
        rtVar.a = gVar;
        rtVar.b = translationX;
        rtVar.c = translationY;
        rtVar.d = i3;
        rtVar.e = i4;
        arrayList.add(rtVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            te0.y();
        }
    }

    public final void j(ArrayList arrayList, g gVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qt qtVar = (qt) arrayList.get(size);
            if (k(qtVar, gVar) && qtVar.a == null && qtVar.b == null) {
                arrayList.remove(qtVar);
            }
        }
    }

    public final boolean k(qt qtVar, g gVar) {
        if (qtVar.b == gVar) {
            qtVar.b = null;
        } else {
            if (qtVar.a != gVar) {
                return false;
            }
            qtVar.a = null;
        }
        gVar.itemView.setAlpha(1.0f);
        gVar.itemView.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.itemView.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        c(gVar);
        return true;
    }

    public final void l(g gVar) {
        if (s == null) {
            s = new ValueAnimator().getInterpolator();
        }
        gVar.itemView.animate().setInterpolator(s);
        d(gVar);
    }
}
