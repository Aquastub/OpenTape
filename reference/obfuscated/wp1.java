package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class wp1 extends eq1 {
    public static boolean m = false;
    public static Method n;
    public static Class o;
    public static Field p;
    public static Field q;
    public final WindowInsets c;
    public le0[] d;
    public le0 e;
    public hq1 f;
    public le0 g;
    public int h;
    public int i;
    public int j;
    public Rect[][] k;
    public Rect[][] l;

    public wp1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var);
        this.e = null;
        this.k = new Rect[10][];
        this.l = new Rect[10][];
        this.c = windowInsets;
    }

    private static List<Rect> A(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[us1.D(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] B(le0 le0Var) {
        ArrayList arrayList = new ArrayList();
        int i = le0Var.a;
        int i2 = le0Var.d;
        int i3 = le0Var.c;
        int i4 = le0Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, le0Var.a, this.i));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.j, i4));
        }
        if (i3 != 0) {
            int i5 = this.j;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.i));
        }
        if (i2 != 0) {
            int i6 = this.i;
            arrayList.add(new Rect(0, i6 - i2, this.j, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    @SuppressLint({"WrongConstant"})
    private le0 C(int i, boolean z) {
        le0 le0Var = le0.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                le0Var = le0.a(le0Var, D(i2, z));
            }
        }
        return le0Var;
    }

    private le0 F() {
        hq1 hq1Var = this.f;
        return hq1Var != null ? hq1Var.a.j() : le0.e;
    }

    private le0 G(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            b20.h("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!m) {
            H();
        }
        Method method = n;
        if (method != null && o != null && p != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) p.get(q.get(invoke));
                if (rect != null) {
                    return le0.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void H() {
        try {
            n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            o = cls;
            p = cls.getDeclaredField("mVisibleInsets");
            q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            p.setAccessible(true);
            q.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        m = true;
    }

    public static boolean J(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    private ew z(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.r()) {
            return ew.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        c41 C = oi1.C(display, 0);
        c41 C2 = oi1.C(display, 1);
        c41 C3 = oi1.C(display, 2);
        c41 C4 = oi1.C(display, 3);
        return ew.a(point.x, point.y, false, C != null ? C.b : 0, C2 != null ? C2.b : 0, C3 != null ? C3.b : 0, C4 != null ? C4.b : 0);
    }

    public le0 D(int i, boolean z) {
        le0 j;
        int i2;
        le0 le0Var = le0.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    le0[] le0VarArr = this.d;
                    j = le0VarArr != null ? le0VarArr[us1.D(8)] : null;
                    if (j != null) {
                        return j;
                    }
                    le0 l = l();
                    le0 F = F();
                    int i3 = l.d;
                    if (i3 > F.d) {
                        return le0.b(0, 0, 0, i3);
                    }
                    le0 le0Var2 = this.g;
                    if (le0Var2 != null && !le0Var2.equals(le0Var) && (i2 = this.g.d) > F.d) {
                        return le0.b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return k();
                    }
                    if (i == 32) {
                        return i();
                    }
                    if (i == 64) {
                        return m();
                    }
                    if (i == 128) {
                        hq1 hq1Var = this.f;
                        bw g = hq1Var != null ? hq1Var.a.g() : g();
                        if (g != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return le0.b(i4 >= 28 ? g9.i(g.a) : 0, i4 >= 28 ? g9.k(g.a) : 0, i4 >= 28 ? g9.j(g.a) : 0, i4 >= 28 ? g9.h(g.a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    le0 F2 = F();
                    le0 j2 = j();
                    return le0.b(Math.max(F2.a, j2.a), 0, Math.max(F2.c, j2.c), Math.max(F2.d, j2.d));
                }
                if ((this.h & 2) == 0) {
                    le0 l2 = l();
                    hq1 hq1Var2 = this.f;
                    j = hq1Var2 != null ? hq1Var2.a.j() : null;
                    int i5 = l2.d;
                    if (j != null) {
                        i5 = Math.min(i5, j.d);
                    }
                    return le0.b(l2.a, 0, l2.c, i5);
                }
            }
        } else {
            if (z) {
                return le0.b(0, Math.max(F().b, l().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return le0.b(0, l().b, 0, 0);
            }
        }
        return le0Var;
    }

    public le0 E(int i) {
        return C(i, true);
    }

    public void I(le0 le0Var) {
        this.g = le0Var;
    }

    @Override // defpackage.eq1
    public void d(View view) {
        this.j = view.getWidth();
        this.i = view.getHeight();
        le0 G = G(view);
        if (G == null) {
            G = le0.e;
        }
        I(G);
    }

    @Override // defpackage.eq1
    public List<Rect> e(int i) {
        return A(this.k, i);
    }

    @Override // defpackage.eq1
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        wp1 wp1Var = (wp1) obj;
        return Objects.equals(this.g, wp1Var.g) && J(this.h, wp1Var.h);
    }

    @Override // defpackage.eq1
    public List<Rect> f(int i) {
        return A(this.l, i);
    }

    @Override // defpackage.eq1
    public le0 h(int i) {
        return C(i, false);
    }

    @Override // defpackage.eq1
    public final le0 l() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = le0.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.eq1
    public void n(View view) {
        z(view);
    }

    @Override // defpackage.eq1
    @SuppressLint({"WrongConstant"})
    public void o() {
        for (int i = 1; i <= 512; i <<= 1) {
            int D = us1.D(i);
            this.k[D] = B(h(i));
            if (i != 8) {
                this.l[D] = B(E(i));
            }
        }
    }

    @Override // defpackage.eq1
    public hq1 p(int i, int i2, int i3, int i4) {
        hq1 g = hq1.g(null, this.c);
        int i5 = Build.VERSION.SDK_INT;
        vp1 up1Var = i5 >= 36 ? new up1(g) : i5 >= 35 ? new tp1(g) : i5 >= 34 ? new sp1(g) : i5 >= 31 ? new rp1(g) : i5 >= 30 ? new qp1(g) : i5 >= 29 ? new pp1(g) : new np1(g);
        up1Var.h(hq1.e(l(), i, i2, i3, i4));
        up1Var.f(hq1.e(j(), i, i2, i3, i4));
        return up1Var.b();
    }

    @Override // defpackage.eq1
    public boolean r() {
        return this.c.isRound();
    }

    @Override // defpackage.eq1
    public void t(le0[] le0VarArr) {
        this.d = le0VarArr;
    }

    @Override // defpackage.eq1
    public void u(hq1 hq1Var) {
        this.f = hq1Var;
    }

    @Override // defpackage.eq1
    public void w(int i) {
        this.h = i;
    }

    @Override // defpackage.eq1
    public void x(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.k = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.eq1
    public void y(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.eq1
    public void s(ew ewVar) {
    }
}
