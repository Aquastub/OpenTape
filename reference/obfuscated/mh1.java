package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class mh1 implements Cloneable {
    public static final Animator[] L = new Animator[0];
    public static final int[] M = {2, 1, 3, 4};
    public static final ih1 N = new ih1();
    public static final ThreadLocal O = new ThreadLocal();
    public ArrayList A;
    public lh1[] B;
    public ArrayList z;
    public final String p = getClass().getName();
    public long q = -1;
    public long r = -1;
    public TimeInterpolator s = null;
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public y4 v = new y4(15);
    public y4 w = new y4(15);
    public bb x = null;
    public final int[] y = M;
    public final ArrayList C = new ArrayList();
    public Animator[] D = L;
    public int E = 0;
    public boolean F = false;
    public boolean G = false;
    public mh1 H = null;
    public ArrayList I = null;
    public ArrayList J = new ArrayList();
    public us1 K = N;

    public static void b(y4 y4Var, View view, uh1 uh1Var) {
        ja jaVar = (ja) y4Var.p;
        ja jaVar2 = (ja) y4Var.s;
        SparseArray sparseArray = (SparseArray) y4Var.q;
        im0 im0Var = (im0) y4Var.r;
        jaVar.put(view, uh1Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = pm1.a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (jaVar2.containsKey(transitionName)) {
                jaVar2.put(transitionName, null);
            } else {
                jaVar2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (im0Var.p) {
                    int i = im0Var.s;
                    long[] jArr = im0Var.q;
                    Object[] objArr = im0Var.r;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != qd.h) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    im0Var.p = false;
                    im0Var.s = i2;
                }
                if (xc.j(im0Var.q, im0Var.s, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    im0Var.d(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) im0Var.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    im0Var.d(itemIdAtPosition, null);
                }
            }
        }
    }

    public static ja r() {
        ThreadLocal threadLocal = O;
        ja jaVar = (ja) threadLocal.get();
        if (jaVar != null) {
            return jaVar;
        }
        ja jaVar2 = new ja(0);
        threadLocal.set(jaVar2);
        return jaVar2;
    }

    public static boolean w(uh1 uh1Var, uh1 uh1Var2, String str) {
        Object obj = uh1Var.a.get(str);
        Object obj2 = uh1Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.F) {
            if (!this.G) {
                ArrayList arrayList = this.C;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.D);
                this.D = L;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.D = animatorArr;
                x(this, w31.u);
            }
            this.F = false;
        }
    }

    public void B() {
        I();
        ja r = r();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (r.containsKey(animator)) {
                I();
                if (animator != null) {
                    animator.addListener(new jh1(this, r));
                    long j = this.r;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.q;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.s;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new a2(this, 2));
                    animator.start();
                }
            }
        }
        this.J.clear();
        n();
    }

    public void C(long j) {
        this.r = j;
    }

    public void E(TimeInterpolator timeInterpolator) {
        this.s = timeInterpolator;
    }

    public void F(us1 us1Var) {
        if (us1Var == null) {
            this.K = N;
        } else {
            this.K = us1Var;
        }
    }

    public void H(long j) {
        this.q = j;
    }

    public final void I() {
        if (this.E == 0) {
            x(this, w31.q);
            this.G = false;
        }
        this.E++;
    }

    public String J(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.r != -1) {
            sb.append("dur(");
            sb.append(this.r);
            sb.append(") ");
        }
        if (this.q != -1) {
            sb.append("dly(");
            sb.append(this.q);
            sb.append(") ");
        }
        if (this.s != null) {
            sb.append("interp(");
            sb.append(this.s);
            sb.append(") ");
        }
        ArrayList arrayList = this.t;
        int size = arrayList.size();
        ArrayList arrayList2 = this.u;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(lh1 lh1Var) {
        if (this.I == null) {
            this.I = new ArrayList();
        }
        this.I.add(lh1Var);
    }

    public void c() {
        ArrayList arrayList = this.C;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.D);
        this.D = L;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.D = animatorArr;
        x(this, w31.s);
    }

    public abstract void d(uh1 uh1Var);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            uh1 uh1Var = new uh1(view);
            if (z) {
                h(uh1Var);
            } else {
                d(uh1Var);
            }
            uh1Var.c.add(this);
            f(uh1Var);
            if (z) {
                b(this.v, view, uh1Var);
            } else {
                b(this.w, view, uh1Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z);
            }
        }
    }

    public abstract void h(uh1 uh1Var);

    public final void i(ViewGroup viewGroup, boolean z) {
        j(z);
        ArrayList arrayList = this.t;
        int size = arrayList.size();
        ArrayList arrayList2 = this.u;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (findViewById != null) {
                uh1 uh1Var = new uh1(findViewById);
                if (z) {
                    h(uh1Var);
                } else {
                    d(uh1Var);
                }
                uh1Var.c.add(this);
                f(uh1Var);
                if (z) {
                    b(this.v, findViewById, uh1Var);
                } else {
                    b(this.w, findViewById, uh1Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            uh1 uh1Var2 = new uh1(view);
            if (z) {
                h(uh1Var2);
            } else {
                d(uh1Var2);
            }
            uh1Var2.c.add(this);
            f(uh1Var2);
            if (z) {
                b(this.v, view, uh1Var2);
            } else {
                b(this.w, view, uh1Var2);
            }
        }
    }

    public final void j(boolean z) {
        if (z) {
            ((ja) this.v.p).clear();
            ((SparseArray) this.v.q).clear();
            ((im0) this.v.r).a();
        } else {
            ((ja) this.w.p).clear();
            ((SparseArray) this.w.q).clear();
            ((im0) this.w.r).a();
        }
    }

    @Override // 
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public mh1 clone() {
        try {
            mh1 mh1Var = (mh1) super.clone();
            mh1Var.J = new ArrayList();
            mh1Var.v = new y4(15);
            mh1Var.w = new y4(15);
            mh1Var.z = null;
            mh1Var.A = null;
            mh1Var.H = this;
            mh1Var.I = null;
            return mh1Var;
        } catch (CloneNotSupportedException e) {
            b20.i(e);
            return null;
        }
    }

    public Animator l(ViewGroup viewGroup, uh1 uh1Var, uh1 uh1Var2) {
        return null;
    }

    public void m(ViewGroup viewGroup, y4 y4Var, y4 y4Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int i2;
        View view;
        uh1 uh1Var;
        Animator animator;
        uh1 uh1Var2;
        ja r = r();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        p().getClass();
        int i3 = 0;
        while (i3 < size) {
            uh1 uh1Var3 = (uh1) arrayList.get(i3);
            uh1 uh1Var4 = (uh1) arrayList2.get(i3);
            if (uh1Var3 != null && !uh1Var3.c.contains(this)) {
                uh1Var3 = null;
            }
            if (uh1Var4 != null && !uh1Var4.c.contains(this)) {
                uh1Var4 = null;
            }
            if ((uh1Var3 != null || uh1Var4 != null) && (uh1Var3 == null || uh1Var4 == null || u(uh1Var3, uh1Var4))) {
                Animator l = l(viewGroup, uh1Var3, uh1Var4);
                if (l != null) {
                    String str = this.p;
                    if (uh1Var4 != null) {
                        view = uh1Var4.b;
                        String[] s = s();
                        if (s != null && s.length > 0) {
                            uh1Var2 = new uh1(view);
                            uh1 uh1Var5 = (uh1) ((ja) y4Var2.p).get(view);
                            i = size;
                            if (uh1Var5 != null) {
                                int i4 = 0;
                                while (i4 < s.length) {
                                    String str2 = s[i4];
                                    uh1Var2.a.put(str2, uh1Var5.a.get(str2));
                                    i4++;
                                    i3 = i3;
                                    uh1Var5 = uh1Var5;
                                }
                            }
                            i2 = i3;
                            int i5 = r.r;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    animator = l;
                                    break;
                                }
                                kh1 kh1Var = (kh1) r.get((Animator) r.f(i6));
                                if (kh1Var.c != null && kh1Var.a == view && kh1Var.b.equals(str) && kh1Var.c.equals(uh1Var2)) {
                                    animator = null;
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            i = size;
                            i2 = i3;
                            animator = l;
                            uh1Var2 = null;
                        }
                        l = animator;
                        uh1Var = uh1Var2;
                    } else {
                        i = size;
                        i2 = i3;
                        view = uh1Var3.b;
                        uh1Var = null;
                    }
                    if (l != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        kh1 kh1Var2 = new kh1();
                        kh1Var2.a = view;
                        kh1Var2.b = str;
                        kh1Var2.c = uh1Var;
                        kh1Var2.d = windowId;
                        kh1Var2.e = this;
                        kh1Var2.f = l;
                        r.put(l, kh1Var2);
                        this.J.add(l);
                    }
                    i3 = i2 + 1;
                    size = i;
                }
            }
            i = size;
            i2 = i3;
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                kh1 kh1Var3 = (kh1) r.get((Animator) this.J.get(sparseIntArray.keyAt(i7)));
                kh1Var3.f.setStartDelay(kh1Var3.f.getStartDelay() + (sparseIntArray.valueAt(i7) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i = this.E - 1;
        this.E = i;
        if (i == 0) {
            x(this, w31.r);
            for (int i2 = 0; i2 < ((im0) this.v.r).e(); i2++) {
                View view = (View) ((im0) this.v.r).f(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((im0) this.w.r).e(); i3++) {
                View view2 = (View) ((im0) this.w.r).f(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.G = true;
        }
    }

    public final uh1 o(View view, boolean z) {
        bb bbVar = this.x;
        if (bbVar != null) {
            return bbVar.o(view, z);
        }
        ArrayList arrayList = z ? this.z : this.A;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            uh1 uh1Var = (uh1) arrayList.get(i);
            if (uh1Var == null) {
                return null;
            }
            if (uh1Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (uh1) (z ? this.A : this.z).get(i);
        }
        return null;
    }

    public final mh1 p() {
        bb bbVar = this.x;
        return bbVar != null ? bbVar.p() : this;
    }

    public String[] s() {
        return null;
    }

    public final uh1 t(View view, boolean z) {
        bb bbVar = this.x;
        if (bbVar != null) {
            return bbVar.t(view, z);
        }
        return (uh1) ((ja) (z ? this.v : this.w).p).get(view);
    }

    public final String toString() {
        return J("");
    }

    public boolean u(uh1 uh1Var, uh1 uh1Var2) {
        if (uh1Var != null && uh1Var2 != null) {
            String[] s = s();
            if (s != null) {
                for (String str : s) {
                    if (w(uh1Var, uh1Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = uh1Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (w(uh1Var, uh1Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean v(View view) {
        int id = view.getId();
        ArrayList arrayList = this.t;
        int size = arrayList.size();
        ArrayList arrayList2 = this.u;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final void x(mh1 mh1Var, w31 w31Var) {
        mh1 mh1Var2 = this.H;
        if (mh1Var2 != null) {
            mh1Var2.x(mh1Var, w31Var);
        }
        ArrayList arrayList = this.I;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.I.size();
        lh1[] lh1VarArr = this.B;
        if (lh1VarArr == null) {
            lh1VarArr = new lh1[size];
        }
        this.B = null;
        lh1[] lh1VarArr2 = (lh1[]) this.I.toArray(lh1VarArr);
        for (int i = 0; i < size; i++) {
            lh1 lh1Var = lh1VarArr2[i];
            switch (w31Var.p) {
                case 16:
                    lh1Var.f(mh1Var);
                    break;
                case 17:
                    lh1Var.c(mh1Var);
                    break;
                case 18:
                    lh1Var.e(mh1Var);
                    break;
                case 19:
                    lh1Var.b();
                    break;
                default:
                    lh1Var.d();
                    break;
            }
            lh1VarArr2[i] = null;
        }
        this.B = lh1VarArr2;
    }

    public void y(View view) {
        if (this.G) {
            return;
        }
        ArrayList arrayList = this.C;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.D);
        this.D = L;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.D = animatorArr;
        x(this, w31.t);
        this.F = true;
    }

    public mh1 z(lh1 lh1Var) {
        mh1 mh1Var;
        ArrayList arrayList = this.I;
        if (arrayList != null) {
            if (!arrayList.remove(lh1Var) && (mh1Var = this.H) != null) {
                mh1Var.z(lh1Var);
            }
            if (this.I.size() == 0) {
                this.I = null;
            }
        }
        return this;
    }

    public void G() {
    }

    public void D(fu1 fu1Var) {
    }

    public void f(uh1 uh1Var) {
    }
}
