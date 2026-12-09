package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation.Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jp1 extends WindowInsetsAnimation.Callback {
    public final gt0 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public jp1(gt0 gt0Var) {
        super(0);
        this.d = new HashMap();
        this.a = gt0Var;
    }

    public final mp1 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap hashMap = this.d;
        mp1 mp1Var = (mp1) hashMap.get(windowInsetsAnimation);
        if (mp1Var != null) {
            return mp1Var;
        }
        mp1 mp1Var2 = new mp1(0, null, 0L);
        mp1Var2.a = new kp1(windowInsetsAnimation);
        hashMap.put(windowInsetsAnimation, mp1Var2);
        return mp1Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.c();
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        this.a.d();
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation j = y91.j(list.get(size));
            mp1 a = a(j);
            fraction = j.getFraction();
            a.a.d(fraction);
            this.c.add(a);
        }
        hq1 g = hq1.g(null, windowInsets);
        this.a.e(g, this.b);
        return g.f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        n8 n8Var = new n8(bounds);
        this.a.f(n8Var);
        y91.l();
        return y91.h(((le0) n8Var.q).d(), ((le0) n8Var.r).d());
    }
}
