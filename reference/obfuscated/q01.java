package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.g;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class q01 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ RecyclerView q;

    public /* synthetic */ q01(RecyclerView recyclerView, int i) {
        this.p = i;
        this.q = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.p;
        RecyclerView recyclerView = this.q;
        switch (i) {
            case 0:
                if (recyclerView.J && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.H) {
                        recyclerView.requestLayout();
                        break;
                    } else if (!recyclerView.M) {
                        recyclerView.p();
                        break;
                    } else {
                        recyclerView.L = true;
                        break;
                    }
                }
                break;
            default:
                d dVar = recyclerView.d0;
                if (dVar != null) {
                    st stVar = (st) dVar;
                    long j = stVar.d;
                    ArrayList arrayList = stVar.h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = stVar.j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = stVar.k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = stVar.i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            g gVar = (g) obj;
                            View view = gVar.itemView;
                            ArrayList arrayList5 = arrayList;
                            ViewPropertyAnimator animate = view.animate();
                            stVar.q.add(gVar);
                            animate.setDuration(j).alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(new nt(stVar, gVar, animate, view)).start();
                            arrayList = arrayList5;
                            isEmpty = isEmpty;
                            isEmpty2 = isEmpty2;
                        }
                        boolean z2 = isEmpty;
                        boolean z3 = isEmpty2;
                        arrayList.clear();
                        if (!z3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList2);
                            stVar.m.add(arrayList6);
                            arrayList2.clear();
                            mt mtVar = new mt(stVar, arrayList6, 0);
                            if (z2) {
                                mtVar.run();
                            } else {
                                View view2 = ((rt) arrayList6.get(0)).a.itemView;
                                WeakHashMap weakHashMap = pm1.a;
                                view2.postOnAnimationDelayed(mtVar, j);
                            }
                        }
                        if (!isEmpty3) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList3);
                            stVar.n.add(arrayList7);
                            arrayList3.clear();
                            mt mtVar2 = new mt(stVar, arrayList7, 1);
                            if (z2) {
                                mtVar2.run();
                            } else {
                                View view3 = ((qt) arrayList7.get(0)).a.itemView;
                                WeakHashMap weakHashMap2 = pm1.a;
                                view3.postOnAnimationDelayed(mtVar2, j);
                            }
                        }
                        if (!isEmpty4) {
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.addAll(arrayList4);
                            stVar.l.add(arrayList8);
                            arrayList4.clear();
                            mt mtVar3 = new mt(stVar, arrayList8, 2);
                            if (!z2 || !z3 || !isEmpty3) {
                                if (z2) {
                                    j = 0;
                                }
                                long max = Math.max(!z3 ? stVar.e : 0L, isEmpty3 ? 0L : stVar.f) + j;
                                z = false;
                                View view4 = ((g) arrayList8.get(0)).itemView;
                                WeakHashMap weakHashMap3 = pm1.a;
                                view4.postOnAnimationDelayed(mtVar3, max);
                                recyclerView.B0 = z;
                                break;
                            } else {
                                mtVar3.run();
                            }
                        }
                    }
                }
                z = false;
                recyclerView.B0 = z;
        }
    }
}
