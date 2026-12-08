package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.owner.tapee.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fu {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public fu(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static fu f(ViewGroup viewGroup, po poVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof fu) {
            return (fu) tag;
        }
        poVar.getClass();
        fu fuVar = new fu(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, fuVar);
        return fuVar;
    }

    public final void a(int i, int i2, k70 k70Var) {
        synchronized (this.b) {
            try {
                vf vfVar = new vf();
                ja1 d = d(k70Var.c);
                if (d != null) {
                    d.c(i, i2);
                    return;
                }
                ja1 ja1Var = new ja1(i, i2, k70Var, vfVar);
                this.b.add(ja1Var);
                ja1Var.d.add(new ia1(this, ja1Var, 0));
                ja1Var.d.add(new ia1(this, ja1Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ArrayList arrayList, boolean z) {
        boolean z2;
        int i;
        ViewGroup viewGroup;
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size();
        ja1 ja1Var = null;
        ja1 ja1Var2 = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ja1 ja1Var3 = (ja1) obj;
            int d = ev.d(ja1Var3.c.W);
            int A = fo.A(ja1Var3.a);
            if (A != 0) {
                if (A != 1) {
                    if (A != 2 && A != 3) {
                    }
                } else if (d != 2) {
                    ja1Var2 = ja1Var3;
                }
            }
            if (d == 2 && ja1Var == null) {
                ja1Var = ja1Var3;
            }
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "Executing operations from " + ja1Var + " to " + ja1Var2);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList(arrayList2);
        h60 h60Var = ((ja1) fo.g(1, arrayList2)).c;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            g60 g60Var = ((ja1) obj2).c.Z;
            g60 g60Var2 = h60Var.Z;
            g60Var.b = g60Var2.b;
            g60Var.c = g60Var2.c;
            g60Var.d = g60Var2.d;
            g60Var.e = g60Var2.e;
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            ja1 ja1Var4 = (ja1) obj3;
            vf vfVar = new vf();
            ja1Var4.d();
            HashSet hashSet = ja1Var4.e;
            hashSet.add(vfVar);
            du duVar = new du(ja1Var4, vfVar);
            duVar.d = false;
            duVar.c = z;
            arrayList3.add(duVar);
            vf vfVar2 = new vf();
            ja1Var4.d();
            hashSet.add(vfVar2);
            boolean z3 = !z ? ja1Var4 != ja1Var2 : ja1Var4 != ja1Var;
            eu euVar = new eu(ja1Var4, vfVar2);
            int i5 = ja1Var4.a;
            h60 h60Var2 = ja1Var4.c;
            if (i5 == 2) {
                if (z) {
                    g60 g60Var3 = h60Var2.Z;
                } else {
                    h60Var2.getClass();
                }
                if (z) {
                    g60 g60Var4 = h60Var2.Z;
                } else {
                    g60 g60Var5 = h60Var2.Z;
                }
            } else if (z) {
                g60 g60Var6 = h60Var2.Z;
            } else {
                h60Var2.getClass();
            }
            if (z3) {
                if (z) {
                    g60 g60Var7 = h60Var2.Z;
                } else {
                    h60Var2.getClass();
                }
            }
            arrayList4.add(euVar);
            ja1Var4.d.add(new k2(6, this, arrayList5, ja1Var4));
            arrayList2 = arrayList;
        }
        HashMap hashMap = new HashMap();
        int size4 = arrayList4.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList4.get(i6);
            i6++;
            ja1 ja1Var5 = (ja1) ((eu) obj4).a;
            if (ev.d(ja1Var5.c.W) != ja1Var5.a) {
            }
        }
        int size5 = arrayList4.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj5 = arrayList4.get(i7);
            i7++;
            eu euVar2 = (eu) obj5;
            hashMap.put((ja1) euVar2.a, Boolean.FALSE);
            euVar2.d();
        }
        boolean containsValue = hashMap.containsValue(Boolean.TRUE);
        ViewGroup viewGroup2 = this.a;
        Context context = viewGroup2.getContext();
        ArrayList arrayList6 = new ArrayList();
        int size6 = arrayList3.size();
        boolean z4 = false;
        int i8 = 0;
        while (i8 < size6) {
            Object obj6 = arrayList3.get(i8);
            int i9 = i8 + 1;
            du duVar2 = (du) obj6;
            boolean z5 = containsValue;
            ja1 ja1Var6 = (ja1) duVar2.a;
            ArrayList arrayList7 = arrayList3;
            int d2 = ev.d(ja1Var6.c.W);
            int i10 = ja1Var6.a;
            int i11 = size6;
            if (d2 == i10 || !(d2 == 2 || i10 == 2)) {
                z2 = z4;
                i = i9;
                viewGroup = viewGroup2;
                duVar2.d();
            } else {
                n8 j = duVar2.j(context);
                if (j == null) {
                    duVar2.d();
                } else {
                    Animator animator = (Animator) j.r;
                    if (animator == null) {
                        arrayList6.add(duVar2);
                    } else {
                        ja1 ja1Var7 = (ja1) duVar2.a;
                        h60 h60Var3 = ja1Var7.c;
                        z2 = z4;
                        i = i9;
                        if (Boolean.TRUE.equals(hashMap.get(ja1Var7))) {
                            if (c70.G(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + h60Var3 + " as this Fragment was involved in a Transition.");
                            }
                            duVar2.d();
                            viewGroup = viewGroup2;
                        } else {
                            boolean z6 = ja1Var7.a == 3;
                            if (z6) {
                                arrayList5.remove(ja1Var7);
                            }
                            View view = h60Var3.W;
                            viewGroup2.startViewTransition(view);
                            ViewGroup viewGroup3 = viewGroup2;
                            animator.addListener(new bu(viewGroup3, view, z6, ja1Var7, duVar2));
                            animator.setTarget(view);
                            animator.start();
                            if (c70.G(2)) {
                                Log.v("FragmentManager", "Animator from operation " + ja1Var7 + " has started.");
                            }
                            ((vf) duVar2.b).a(new n8(10, animator, ja1Var7));
                            size6 = i11;
                            containsValue = z5;
                            viewGroup2 = viewGroup3;
                            arrayList3 = arrayList7;
                            i8 = i;
                            z4 = true;
                        }
                    }
                }
                z2 = z4;
                i = i9;
                viewGroup = viewGroup2;
            }
            size6 = i11;
            containsValue = z5;
            viewGroup2 = viewGroup;
            arrayList3 = arrayList7;
            i8 = i;
            z4 = z2;
        }
        boolean z7 = containsValue;
        boolean z8 = z4;
        ViewGroup viewGroup4 = viewGroup2;
        int size7 = arrayList6.size();
        int i12 = 0;
        while (i12 < size7) {
            Object obj7 = arrayList6.get(i12);
            i12++;
            du duVar3 = (du) obj7;
            ja1 ja1Var8 = (ja1) duVar3.a;
            h60 h60Var4 = ja1Var8.c;
            if (z7) {
                if (c70.G(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + h60Var4 + " as Animations cannot run alongside Transitions.");
                }
                duVar3.d();
            } else if (z8) {
                if (c70.G(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + h60Var4 + " as Animations cannot run alongside Animators.");
                }
                duVar3.d();
            } else {
                View view2 = h60Var4.W;
                n8 j2 = duVar3.j(context);
                j2.getClass();
                Animation animation = (Animation) j2.q;
                animation.getClass();
                int i13 = size7;
                if (ja1Var8.a != 1) {
                    view2.startAnimation(animation);
                    duVar3.d();
                } else {
                    viewGroup4.startViewTransition(view2);
                    n60 n60Var = new n60(animation, viewGroup4, view2);
                    n60Var.setAnimationListener(new cu(ja1Var8, viewGroup4, view2, duVar3));
                    view2.startAnimation(n60Var);
                    if (c70.G(2)) {
                        Log.v("FragmentManager", "Animation from operation " + ja1Var8 + " has started.");
                    }
                }
                ((vf) duVar3.b).a(new y4(view2, viewGroup4, duVar3, ja1Var8));
                size7 = i13;
            }
        }
        int size8 = arrayList5.size();
        int i14 = 0;
        while (i14 < size8) {
            Object obj8 = arrayList5.get(i14);
            i14++;
            ja1 ja1Var9 = (ja1) obj8;
            ev.a(ja1Var9.c.W, ja1Var9.a);
        }
        arrayList5.clear();
        if (c70.G(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + ja1Var + " to " + ja1Var2);
        }
    }

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = pm1.a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.c);
                    this.c.clear();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ja1 ja1Var = (ja1) obj;
                        if (c70.G(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + ja1Var);
                        }
                        ja1Var.a();
                        if (!ja1Var.g) {
                            this.c.add(ja1Var);
                        }
                    }
                    g();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    if (c70.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ((ja1) obj2).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                    if (c70.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ja1 d(h60 h60Var) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ja1 ja1Var = (ja1) obj;
            h60 h60Var2 = ja1Var.c;
            h60Var2.getClass();
            if (h60Var2 == h60Var && !ja1Var.f) {
                return ja1Var;
            }
        }
        return null;
    }

    public final void e() {
        String str;
        String str2;
        if (c70.G(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = pm1.a;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            try {
                g();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ja1) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.c);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ja1 ja1Var = (ja1) obj2;
                    if (c70.G(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(ja1Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    ja1Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.b);
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    ja1 ja1Var2 = (ja1) obj3;
                    if (c70.G(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(ja1Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    ja1Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ja1 ja1Var = (ja1) obj;
            if (ja1Var.b == 2) {
                ja1Var.c(ev.c(ja1Var.c.H().getVisibility()), 1);
            }
        }
    }
}
