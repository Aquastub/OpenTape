package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.g;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mt implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ ArrayList q;
    public final /* synthetic */ st r;

    public /* synthetic */ mt(st stVar, ArrayList arrayList, int i) {
        this.p = i;
        this.r = stVar;
        this.q = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        int i = this.p;
        int i2 = 0;
        ArrayList arrayList = this.q;
        switch (i) {
            case 0:
                int size = arrayList.size();
                while (true) {
                    st stVar = this.r;
                    if (i2 >= size) {
                        arrayList.clear();
                        stVar.m.remove(arrayList);
                        break;
                    } else {
                        Object obj = arrayList.get(i2);
                        i2++;
                        rt rtVar = (rt) obj;
                        g gVar = rtVar.a;
                        int i3 = rtVar.b;
                        int i4 = rtVar.c;
                        int i5 = rtVar.d;
                        int i6 = rtVar.e;
                        stVar.getClass();
                        View view = gVar.itemView;
                        int i7 = i5 - i3;
                        int i8 = i6 - i4;
                        if (i7 != 0) {
                            view.animate().translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        }
                        if (i8 != 0) {
                            view.animate().translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        stVar.p.add(gVar);
                        animate.setDuration(stVar.e).setListener(new ot(stVar, gVar, i7, view, i8, animate)).start();
                    }
                }
            case 1:
                int size2 = arrayList.size();
                while (true) {
                    st stVar2 = this.r;
                    if (i2 >= size2) {
                        arrayList.clear();
                        stVar2.n.remove(arrayList);
                        break;
                    } else {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        qt qtVar = (qt) obj2;
                        ArrayList arrayList2 = stVar2.r;
                        long j = stVar2.f;
                        g gVar2 = qtVar.a;
                        View view2 = gVar2 == null ? null : gVar2.itemView;
                        g gVar3 = qtVar.b;
                        View view3 = gVar3 != null ? gVar3.itemView : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(qtVar.a);
                            duration.translationX(qtVar.e - qtVar.c);
                            duration.translationY(qtVar.f - qtVar.d);
                            duration.alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(new pt(stVar2, qtVar, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList2.add(qtVar.b);
                            c = 0;
                            animate2.translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(j).alpha(1.0f).setListener(new pt(stVar2, qtVar, animate2, view3, 1)).start();
                        } else {
                            c = 0;
                        }
                    }
                }
            default:
                int size3 = arrayList.size();
                while (true) {
                    st stVar3 = this.r;
                    if (i2 >= size3) {
                        arrayList.clear();
                        stVar3.l.remove(arrayList);
                        break;
                    } else {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        g gVar4 = (g) obj3;
                        stVar3.getClass();
                        View view4 = gVar4.itemView;
                        ViewPropertyAnimator animate3 = view4.animate();
                        stVar3.o.add(gVar4);
                        animate3.alpha(1.0f).setDuration(stVar3.c).setListener(new nt(stVar3, gVar4, view4, animate3)).start();
                    }
                }
        }
    }
}
