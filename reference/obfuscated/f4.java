package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class f4 {
    public int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;

    public f4(g4 g4Var, u70 u70Var, ce ceVar) {
        List k;
        u70Var.getClass();
        this.b = g4Var;
        this.d = u70Var;
        xy xyVar = xy.p;
        this.e = xyVar;
        this.f = xyVar;
        this.c = new ArrayList();
        tc0 tc0Var = g4Var.h;
        tc0Var.getClass();
        URI g = tc0Var.g();
        if (g.getHost() == null) {
            k = cl1.k(Proxy.NO_PROXY);
        } else {
            List<Proxy> select = g4Var.g.select(g);
            k = (select == null || select.isEmpty()) ? cl1.k(Proxy.NO_PROXY) : cl1.v(select);
        }
        this.e = k;
        this.a = 0;
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((nl) this.d) != null) {
                if (((nl) this.f) == null) {
                    this.f = new nl();
                }
                nl nlVar = (nl) this.f;
                nlVar.c = null;
                nlVar.b = false;
                nlVar.d = null;
                nlVar.a = false;
                WeakHashMap weakHashMap = pm1.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    nlVar.b = true;
                    nlVar.c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    nlVar.a = true;
                    nlVar.d = backgroundTintMode;
                }
                if (nlVar.b || nlVar.a) {
                    e8.e(background, nlVar, view.getDrawableState());
                    return;
                }
            }
            nl nlVar2 = (nl) this.e;
            if (nlVar2 != null) {
                e8.e(background, nlVar2, view.getDrawableState());
                return;
            }
            nl nlVar3 = (nl) this.d;
            if (nlVar3 != null) {
                e8.e(background, nlVar3, view.getDrawableState());
            }
        }
    }

    public boolean b(int i) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            e4 e4Var = (e4) arrayList.get(i2);
            int i3 = e4Var.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = e4Var.b;
                    int i5 = e4Var.d + i4;
                    while (i4 < i5) {
                        if (g(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (g(e4Var.d, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((b) this.e).a((e4) arrayList.get(i));
        }
        r(arrayList);
        this.a = 0;
    }

    public void d() {
        b bVar = (b) this.e;
        c();
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e4 e4Var = (e4) arrayList.get(i);
            int i2 = e4Var.a;
            if (i2 == 1) {
                bVar.a(e4Var);
                bVar.d(e4Var.b, e4Var.d);
            } else if (i2 == 2) {
                bVar.a(e4Var);
                int i3 = e4Var.b;
                int i4 = e4Var.d;
                RecyclerView recyclerView = bVar.a;
                recyclerView.S(i3, i4, true);
                recyclerView.y0 = true;
                recyclerView.v0.c += i4;
            } else if (i2 == 4) {
                bVar.a(e4Var);
                bVar.c(e4Var.b, e4Var.d, e4Var.c);
            } else if (i2 == 8) {
                bVar.a(e4Var);
                bVar.e(e4Var.b, e4Var.d);
            }
        }
        r(arrayList);
        this.a = 0;
    }

    public void e(e4 e4Var) {
        int i;
        vw0 vw0Var = (vw0) this.b;
        int i2 = e4Var.a;
        if (i2 == 1 || i2 == 8) {
            t0.k("should not dispatch add or move for pre layout");
            return;
        }
        int v = v(e4Var.b, i2);
        int i3 = e4Var.b;
        int i4 = e4Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                te0.w(e4Var, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < e4Var.d; i6++) {
            int v2 = v((i * i6) + e4Var.b, e4Var.a);
            int i7 = e4Var.a;
            if (i7 == 2 ? v2 != v : !(i7 == 4 && v2 == v + 1)) {
                e4 m = m(e4Var.c, i7, v, i5);
                f(m, i3);
                m.c = null;
                vw0Var.c(m);
                if (e4Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                v = v2;
            } else {
                i5++;
            }
        }
        Object obj = e4Var.c;
        e4Var.c = null;
        vw0Var.c(e4Var);
        if (i5 > 0) {
            e4 m2 = m(obj, e4Var.a, v, i5);
            f(m2, i3);
            m2.c = null;
            vw0Var.c(m2);
        }
    }

    public void f(e4 e4Var, int i) {
        b bVar = (b) this.e;
        bVar.a(e4Var);
        int i2 = e4Var.a;
        if (i2 != 2) {
            if (i2 == 4) {
                bVar.c(i, e4Var.d, e4Var.c);
                return;
            } else {
                t0.k("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = e4Var.d;
        RecyclerView recyclerView = bVar.a;
        recyclerView.S(i, i3, true);
        recyclerView.y0 = true;
        recyclerView.v0.c += i3;
    }

    public int g(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (i2 < size) {
            e4 e4Var = (e4) arrayList.get(i2);
            int i3 = e4Var.a;
            int i4 = e4Var.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = e4Var.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (e4Var.d <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = e4Var.d;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += e4Var.d;
            }
            i2++;
        }
        return i;
    }

    public ColorStateList h() {
        nl nlVar = (nl) this.e;
        if (nlVar != null) {
            return (ColorStateList) nlVar.c;
        }
        return null;
    }

    public PorterDuff.Mode i() {
        nl nlVar = (nl) this.e;
        if (nlVar != null) {
            return (PorterDuff.Mode) nlVar.d;
        }
        return null;
    }

    public boolean j() {
        return this.a < ((List) this.e).size() || !((ArrayList) this.c).isEmpty();
    }

    public boolean k() {
        return ((ArrayList) this.c).size() > 0;
    }

    public void l(AttributeSet attributeSet, int i) {
        ColorStateList f;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = sz0.z;
        t9 q = t9.q(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) q.a;
        View view2 = (View) this.b;
        pm1.l(view2, view2.getContext(), iArr, attributeSet, (TypedArray) q.a, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                e8 e8Var = (e8) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (e8Var) {
                    f = e8Var.a.f(context2, i2);
                }
                if (f != null) {
                    s(f);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(q.j(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(rw.c(typedArray.getInt(2, -1), null));
            }
            q.t();
        } catch (Throwable th) {
            q.t();
            throw th;
        }
    }

    public e4 m(Object obj, int i, int i2, int i3) {
        e4 e4Var = (e4) ((vw0) this.b).a();
        if (e4Var != null) {
            e4Var.a = i;
            e4Var.b = i2;
            e4Var.d = i3;
            e4Var.c = obj;
            return e4Var;
        }
        e4 e4Var2 = new e4();
        e4Var2.a = i;
        e4Var2.b = i2;
        e4Var2.d = i3;
        e4Var2.c = obj;
        return e4Var2;
    }

    public void n() {
        this.a = -1;
        s(null);
        a();
    }

    public void o(int i) {
        ColorStateList colorStateList;
        this.a = i;
        e8 e8Var = (e8) this.c;
        if (e8Var != null) {
            Context context = ((View) this.b).getContext();
            synchronized (e8Var) {
                colorStateList = e8Var.a.f(context, i);
            }
        } else {
            colorStateList = null;
        }
        s(colorStateList);
        a();
    }

    public void p(e4 e4Var) {
        b bVar = (b) this.e;
        ((ArrayList) this.d).add(e4Var);
        int i = e4Var.a;
        if (i == 1) {
            bVar.d(e4Var.b, e4Var.d);
            return;
        }
        if (i == 2) {
            int i2 = e4Var.b;
            int i3 = e4Var.d;
            RecyclerView recyclerView = bVar.a;
            recyclerView.S(i2, i3, false);
            recyclerView.y0 = true;
            return;
        }
        if (i == 4) {
            bVar.c(e4Var.b, e4Var.d, e4Var.c);
        } else if (i == 8) {
            bVar.e(e4Var.b, e4Var.d);
        } else {
            te0.w(e4Var, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0125 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q() {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f4.q():void");
    }

    public void r(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e4 e4Var = (e4) arrayList.get(i);
            e4Var.c = null;
            ((vw0) this.b).c(e4Var);
        }
        arrayList.clear();
    }

    public void s(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((nl) this.d) == null) {
                this.d = new nl();
            }
            nl nlVar = (nl) this.d;
            nlVar.c = colorStateList;
            nlVar.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void t(ColorStateList colorStateList) {
        if (((nl) this.e) == null) {
            this.e = new nl();
        }
        nl nlVar = (nl) this.e;
        nlVar.c = colorStateList;
        nlVar.b = true;
        a();
    }

    public void u(PorterDuff.Mode mode) {
        if (((nl) this.e) == null) {
            this.e = new nl();
        }
        nl nlVar = (nl) this.e;
        nlVar.d = mode;
        nlVar.a = true;
        a();
    }

    public int v(int i, int i2) {
        int i3;
        int i4;
        vw0 vw0Var = (vw0) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e4 e4Var = (e4) arrayList.get(size);
            int i5 = e4Var.a;
            int i6 = e4Var.b;
            if (i5 == 8) {
                int i7 = e4Var.d;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            e4Var.b = i6 + 1;
                            e4Var.d = i7 + 1;
                        } else if (i2 == 2) {
                            e4Var.b = i6 - 1;
                            e4Var.d = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        e4Var.d = i7 + 1;
                    } else if (i2 == 2) {
                        e4Var.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        e4Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        e4Var.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= e4Var.d;
                } else if (i5 == 2) {
                    i += e4Var.d;
                }
            } else if (i2 == 1) {
                e4Var.b = i6 + 1;
            } else if (i2 == 2) {
                e4Var.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            e4 e4Var2 = (e4) arrayList.get(size2);
            int i8 = e4Var2.a;
            int i9 = e4Var2.d;
            if (i8 == 8) {
                if (i9 == e4Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    e4Var2.c = null;
                    vw0Var.c(e4Var2);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                e4Var2.c = null;
                vw0Var.c(e4Var2);
            }
        }
        return i;
    }

    public f4(View view) {
        this.a = -1;
        this.b = view;
        this.c = e8.a();
    }

    public f4(b bVar) {
        this.b = new vw0(30);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.a = 0;
        this.e = bVar;
        this.f = new u70(this, 7);
    }
}
