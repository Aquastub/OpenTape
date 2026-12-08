package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class q7 implements bu0, fn, cq0 {
    public final /* synthetic */ int p;
    public final /* synthetic */ z7 q;

    public /* synthetic */ q7(z7 z7Var, int i) {
        this.p = i;
        this.q = z7Var;
    }

    @Override // defpackage.cq0
    public void b(mp0 mp0Var, boolean z) {
        y7 y7Var;
        int i = this.p;
        z7 z7Var = this.q;
        switch (i) {
            case 2:
                z7Var.s(mp0Var);
                break;
            default:
                mp0 k = mp0Var.k();
                int i2 = 0;
                boolean z2 = k != mp0Var;
                if (z2) {
                    mp0Var = k;
                }
                y7[] y7VarArr = z7Var.Z;
                int length = y7VarArr != null ? y7VarArr.length : 0;
                while (true) {
                    if (i2 >= length) {
                        y7Var = null;
                    } else {
                        y7Var = y7VarArr[i2];
                        if (y7Var == null || y7Var.h != mp0Var) {
                            i2++;
                        }
                    }
                }
                if (y7Var != null) {
                    if (!z2) {
                        z7Var.t(y7Var, z);
                        break;
                    } else {
                        z7Var.r(y7Var.a, y7Var, k);
                        z7Var.t(y7Var, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.cq0
    public boolean k(mp0 mp0Var) {
        Window.Callback callback;
        int i = this.p;
        z7 z7Var = this.q;
        switch (i) {
            case 2:
                Window.Callback callback2 = z7Var.A.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
                    break;
                }
                break;
            default:
                if (mp0Var == mp0Var.k() && z7Var.T && (callback = z7Var.A.getCallback()) != null && !z7Var.e0) {
                    callback.onMenuOpened(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        hq1 hq1Var2;
        int i;
        int i2;
        int d = hq1Var.d();
        int d2 = hq1Var.d();
        z7 z7Var = this.q;
        ActionBarContextView actionBarContextView = z7Var.K;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) z7Var.K.getLayoutParams();
            if (z7Var.K.isShown()) {
                if (z7Var.q0 == null) {
                    z7Var.q0 = new Rect();
                    z7Var.r0 = new Rect();
                }
                Rect rect = z7Var.q0;
                Rect rect2 = z7Var.r0;
                rect.set(hq1Var.b(), hq1Var.d(), hq1Var.c(), hq1Var.a());
                le0 h = hq1Var.a.h(2);
                ViewGroup viewGroup = z7Var.P;
                int i3 = 1;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z = kn1.a;
                    v9.a(viewGroup, rect, rect2);
                    i2 = 0;
                } else {
                    if (kn1.a) {
                        i2 = 0;
                    } else {
                        kn1.a = true;
                        i2 = 0;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            kn1.b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                kn1.b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = kn1.b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception e) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                        }
                    }
                }
                int i4 = i2;
                le0 b = le0.b(Math.max(i4, h.a - rect2.left), Math.max(i4, h.b - rect2.top), Math.max(i4, h.c - rect2.right), Math.max(i4, h.d - rect2.bottom));
                int i5 = b.c;
                int i6 = marginLayoutParams.leftMargin;
                int i7 = b.a;
                if (i6 == i7 && marginLayoutParams.rightMargin == i5) {
                    i3 = i4;
                } else {
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = i5;
                }
                ActionBarContextView actionBarContextView2 = z7Var.K;
                int i8 = rect.left - i7;
                int i9 = rect.top;
                int i10 = rect.right - i5;
                actionBarContextView2.J = i8;
                actionBarContextView2.K = i9;
                actionBarContextView2.L = i10;
                actionBarContextView2.k();
                if (!z7Var.V && rect.top > 0) {
                    d2 = i4;
                }
                i = i3;
            } else {
                i = 0;
            }
            if (i != 0) {
                z7Var.K.setLayoutParams(marginLayoutParams);
            }
        }
        if (d != d2) {
            int b2 = hq1Var.b();
            int c = hq1Var.c();
            int a = hq1Var.a();
            int i11 = Build.VERSION.SDK_INT;
            vp1 up1Var = i11 >= 36 ? new up1(hq1Var) : i11 >= 35 ? new tp1(hq1Var) : i11 >= 34 ? new sp1(hq1Var) : i11 >= 31 ? new rp1(hq1Var) : i11 >= 30 ? new qp1(hq1Var) : i11 >= 29 ? new pp1(hq1Var) : new np1(hq1Var);
            up1Var.h(le0.b(b2, d2, c, a));
            hq1Var2 = up1Var.b();
        } else {
            hq1Var2 = hq1Var;
        }
        WeakHashMap weakHashMap = pm1.a;
        WindowInsets f = hq1Var2.f();
        if (f == null) {
            return hq1Var2;
        }
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(f);
        return !onApplyWindowInsets.equals(f) ? hq1.g(view, onApplyWindowInsets) : hq1Var2;
    }
}
