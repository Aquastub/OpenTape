package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class z7 extends o7 implements kp0, LayoutInflater.Factory2 {
    public static final j91 v0 = new j91(0);
    public static final int[] w0 = {R.attr.windowBackground};
    public static final boolean x0 = !"robolectric".equals(Build.FINGERPRINT);
    public Window A;
    public t7 B;
    public final k7 C;
    public w1 D;
    public sc1 E;
    public CharSequence F;
    public ActionBarOverlayLayout G;
    public q7 H;
    public q7 I;
    public r2 J;
    public ActionBarContextView K;
    public PopupWindow L;
    public p7 M;
    public boolean O;
    public ViewGroup P;
    public TextView Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public y7[] Z;
    public y7 a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public Configuration f0;
    public final int g0;
    public int h0;
    public int i0;
    public boolean j0;
    public u7 k0;
    public u7 l0;
    public boolean m0;
    public int n0;
    public boolean p0;
    public Rect q0;
    public Rect r0;
    public s9 s0;
    public OnBackInvokedDispatcher t0;
    public s7 u0;
    public final Object y;
    public final Context z;
    public gn1 N = null;
    public final p7 o0 = new p7(this, 0);

    public z7(Context context, Window window, k7 k7Var, Object obj) {
        g7 g7Var = null;
        this.g0 = -100;
        this.z = context;
        this.C = k7Var;
        this.y = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof g7)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        g7Var = (g7) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (g7Var != null) {
                this.g0 = ((z7) g7Var.getDelegate()).g0;
            }
        }
        if (this.g0 == -100) {
            String name = this.y.getClass().getName();
            j91 j91Var = v0;
            Integer num = (Integer) j91Var.get(name);
            if (num != null) {
                this.g0 = num.intValue();
                j91Var.remove(this.y.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        e8.d();
    }

    public static ul0 q(Context context) {
        ul0 ul0Var;
        ul0 ul0Var2;
        if (Build.VERSION.SDK_INT >= 33 || (ul0Var = o7.r) == null) {
            return null;
        }
        vl0 vl0Var = ul0Var.a;
        ul0 a = ul0.a(context.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags());
        if (vl0Var.a.isEmpty()) {
            ul0Var2 = ul0.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < a.a.a.size() + vl0Var.a.size()) {
                Locale locale = i < vl0Var.a.size() ? vl0Var.a.get(i) : a.a.a.get(i - vl0Var.a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            ul0Var2 = new ul0(new vl0(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return ul0Var2.a.a.isEmpty() ? a : ul0Var2;
    }

    public static Configuration u(Context context, int i, ul0 ul0Var, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (ul0Var != null) {
            configuration2.setLocales(LocaleList.forLanguageTags(ul0Var.a.a.toLanguageTags()));
        }
        return configuration2;
    }

    public final y7 A(int i) {
        y7[] y7VarArr = this.Z;
        if (y7VarArr == null || y7VarArr.length <= i) {
            y7[] y7VarArr2 = new y7[i + 1];
            if (y7VarArr != null) {
                System.arraycopy(y7VarArr, 0, y7VarArr2, 0, y7VarArr.length);
            }
            this.Z = y7VarArr2;
            y7VarArr = y7VarArr2;
        }
        y7 y7Var = y7VarArr[i];
        if (y7Var != null) {
            return y7Var;
        }
        y7 y7Var2 = new y7();
        y7Var2.a = i;
        y7Var2.n = false;
        y7VarArr[i] = y7Var2;
        return y7Var2;
    }

    public final void B() {
        x();
        if (this.T && this.D == null) {
            Object obj = this.y;
            if (obj instanceof Activity) {
                this.D = new fp1((Activity) obj, this.U);
            } else if (obj instanceof Dialog) {
                this.D = new fp1((Dialog) obj);
            }
            w1 w1Var = this.D;
            if (w1Var != null) {
                w1Var.n(this.p0);
            }
        }
    }

    public final void C(int i) {
        this.n0 = (1 << i) | this.n0;
        if (this.m0) {
            return;
        }
        View decorView = this.A.getDecorView();
        WeakHashMap weakHashMap = pm1.a;
        decorView.postOnAnimation(this.o0);
        this.m0 = true;
    }

    public final int D(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            t0.o("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.l0 == null) {
                            this.l0 = new u7(this, context);
                        }
                        return this.l0.f();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return z(context).f();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean E() {
        boolean z = this.b0;
        this.b0 = false;
        y7 A = A(0);
        if (!A.m) {
            r2 r2Var = this.J;
            if (r2Var != null) {
                r2Var.a();
                return true;
            }
            B();
            w1 w1Var = this.D;
            if (w1Var == null || !w1Var.b()) {
                return false;
            }
        } else if (!z) {
            t(A, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        if (r2.u.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0156, code lost:
    
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(defpackage.y7 r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.F(y7, android.view.KeyEvent):void");
    }

    public final boolean G(y7 y7Var, int i, KeyEvent keyEvent) {
        mp0 mp0Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((y7Var.k || H(y7Var, keyEvent)) && (mp0Var = y7Var.h) != null) {
            return mp0Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
    
        if (r13.h == null) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean H(defpackage.y7 r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.H(y7, android.view.KeyEvent):boolean");
    }

    public final void I() {
        if (this.O) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0019, code lost:
    
        if (r3.J != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L48
            android.window.OnBackInvokedDispatcher r0 = r3.t0
            r1 = 0
            if (r0 != 0) goto Ld
        Lb:
            r2 = r1
            goto L1b
        Ld:
            y7 r0 = r3.A(r1)
            boolean r0 = r0.m
            r2 = 1
            if (r0 == 0) goto L17
            goto L1b
        L17:
            r2 r0 = r3.J
            if (r0 == 0) goto Lb
        L1b:
            if (r2 == 0) goto L32
            s7 r0 = r3.u0
            if (r0 != 0) goto L32
            android.window.OnBackInvokedDispatcher r0 = r3.t0
            s7 r2 = new s7
            r2.<init>(r3, r1)
            android.window.OnBackInvokedDispatcher r0 = defpackage.e1.k(r0)
            defpackage.e1.t(r0, r2)
            r3.u0 = r2
            return
        L32:
            if (r2 != 0) goto L48
            s7 r0 = r3.u0
            if (r0 == 0) goto L48
            android.window.OnBackInvokedDispatcher r1 = r3.t0
            android.window.OnBackInvokedCallback r0 = defpackage.e1.g(r0)
            android.window.OnBackInvokedDispatcher r1 = defpackage.e1.k(r1)
            defpackage.e1.u(r1, r0)
            r0 = 0
            r3.u0 = r0
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.J():void");
    }

    @Override // defpackage.o7
    public final void a() {
        LayoutInflater from = LayoutInflater.from(this.z);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            if (from.getFactory2() instanceof z7) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.o7
    public final void b() {
        if (this.D != null) {
            B();
            if (this.D.g()) {
                return;
            }
            C(0);
        }
    }

    @Override // defpackage.o7
    public final void d() {
        String str;
        this.c0 = true;
        o(false, true);
        y();
        Object obj = this.y;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = fu1.u(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                w1 w1Var = this.D;
                if (w1Var == null) {
                    this.p0 = true;
                } else {
                    w1Var.n(true);
                }
            }
            synchronized (o7.w) {
                o7.f(this);
                o7.v.add(new WeakReference(this));
            }
        }
        this.f0 = new Configuration(this.z.getResources().getConfiguration());
        this.d0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.o7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.y
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = defpackage.o7.w
            monitor-enter(r0)
            defpackage.o7.f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.m0
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.A
            android.view.View r0 = r0.getDecorView()
            p7 r1 = r3.o0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.e0 = r0
            int r0 = r3.g0
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.y
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            j91 r0 = defpackage.z7.v0
            java.lang.Object r1 = r3.y
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.g0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            j91 r0 = defpackage.z7.v0
            java.lang.Object r1 = r3.y
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            w1 r0 = r3.D
            if (r0 == 0) goto L63
            r0.i()
        L63:
            u7 r0 = r3.k0
            if (r0 == 0) goto L6a
            r0.c()
        L6a:
            u7 r3 = r3.l0
            if (r3 == 0) goto L71
            r3.c()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.e():void");
    }

    @Override // defpackage.o7
    public final boolean g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.X && i == 108) {
            return false;
        }
        if (this.T && i == 1) {
            this.T = false;
        }
        if (i == 1) {
            I();
            this.X = true;
            return true;
        }
        if (i == 2) {
            I();
            this.R = true;
            return true;
        }
        if (i == 5) {
            I();
            this.S = true;
            return true;
        }
        if (i == 10) {
            I();
            this.V = true;
            return true;
        }
        if (i == 108) {
            I();
            this.T = true;
            return true;
        }
        if (i != 109) {
            return this.A.requestFeature(i);
        }
        I();
        this.U = true;
        return true;
    }

    @Override // defpackage.o7
    public final void h(int i) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.P.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.z).inflate(i, viewGroup);
        this.B.a(this.A.getCallback());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.k() != false) goto L20;
     */
    @Override // defpackage.kp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.mp0 r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = r5.G
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lc9
            r6.j()
            at r6 = r6.t
            pg1 r6 = (defpackage.pg1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto Lc9
            androidx.appcompat.widget.ActionMenuView r6 = r6.p
            if (r6 == 0) goto Lc9
            boolean r6 = r6.H
            if (r6 == 0) goto Lc9
            android.content.Context r6 = r5.z
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L46
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = r5.G
            r6.j()
            at r6 = r6.t
            pg1 r6 = (defpackage.pg1) r6
            androidx.appcompat.widget.Toolbar r6 = r6.a
            androidx.appcompat.widget.ActionMenuView r6 = r6.p
            if (r6 == 0) goto Lc9
            m2 r6 = r6.I
            if (r6 == 0) goto Lc9
            k2 r2 = r6.J
            if (r2 != 0) goto L46
            boolean r6 = r6.k()
            if (r6 == 0) goto Lc9
        L46:
            android.view.Window r6 = r5.A
            android.view.Window$Callback r6 = r6.getCallback()
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = r5.G
            r2.j()
            at r2 = r2.t
            pg1 r2 = (defpackage.pg1) r2
            androidx.appcompat.widget.Toolbar r2 = r2.a
            boolean r2 = r2.p()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L84
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = r5.G
            r0.j()
            at r0 = r0.t
            pg1 r0 = (defpackage.pg1) r0
            androidx.appcompat.widget.Toolbar r0 = r0.a
            androidx.appcompat.widget.ActionMenuView r0 = r0.p
            if (r0 == 0) goto L76
            m2 r0 = r0.I
            if (r0 == 0) goto L76
            boolean r0 = r0.j()
        L76:
            boolean r0 = r5.e0
            if (r0 != 0) goto Lc8
            y7 r5 = r5.A(r1)
            mp0 r5 = r5.h
            r6.onPanelClosed(r3, r5)
            return
        L84:
            if (r6 == 0) goto Lc8
            boolean r2 = r5.e0
            if (r2 != 0) goto Lc8
            boolean r2 = r5.m0
            if (r2 == 0) goto La1
            int r2 = r5.n0
            r0 = r0 & r2
            if (r0 == 0) goto La1
            android.view.Window r0 = r5.A
            android.view.View r0 = r0.getDecorView()
            p7 r2 = r5.o0
            r0.removeCallbacks(r2)
            r2.run()
        La1:
            y7 r0 = r5.A(r1)
            mp0 r2 = r0.h
            if (r2 == 0) goto Lc8
            boolean r4 = r0.o
            if (r4 != 0) goto Lc8
            android.view.View r4 = r0.g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Lc8
            mp0 r0 = r0.h
            r6.onMenuOpened(r3, r0)
            androidx.appcompat.widget.ActionBarOverlayLayout r5 = r5.G
            r5.j()
            at r5 = r5.t
            pg1 r5 = (defpackage.pg1) r5
            androidx.appcompat.widget.Toolbar r5 = r5.a
            r5.v()
        Lc8:
            return
        Lc9:
            y7 r6 = r5.A(r1)
            r6.n = r0
            r5.t(r6, r1)
            r0 = 0
            r5.F(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.i(mp0):void");
    }

    @Override // defpackage.o7
    public final void j(View view) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.P.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.B.a(this.A.getCallback());
    }

    @Override // defpackage.o7
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.P.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.B.a(this.A.getCallback());
    }

    @Override // defpackage.o7
    public final void l(CharSequence charSequence) {
        this.F = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.G;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        w1 w1Var = this.D;
        if (w1Var != null) {
            w1Var.q(charSequence);
            return;
        }
        TextView textView = this.Q;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // defpackage.kp0
    public final boolean m(mp0 mp0Var, MenuItem menuItem) {
        y7 y7Var;
        Window.Callback callback = this.A.getCallback();
        if (callback != null && !this.e0) {
            mp0 k = mp0Var.k();
            y7[] y7VarArr = this.Z;
            int length = y7VarArr != null ? y7VarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    y7Var = y7VarArr[i];
                    if (y7Var != null && y7Var.h == k) {
                        break;
                    }
                    i++;
                } else {
                    y7Var = null;
                    break;
                }
            }
            if (y7Var != null) {
                return callback.onMenuItemSelected(y7Var.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    @Override // defpackage.o7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.r2 n(defpackage.q2 r9) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.n(q2):r2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean o(boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.o(boolean, boolean):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x010c, code lost:
    
        if (r10.equals("ImageButton") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final void p(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcher2;
        s7 s7Var;
        int resourceId;
        if (this.A != null) {
            t0.o("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof t7) {
            t0.o("AppCompat has already installed itself into the Window");
            return;
        }
        t7 t7Var = new t7(this, callback);
        this.B = t7Var;
        window.setCallback(t7Var);
        Context context = this.z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, w0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            e8 a = e8.a();
            synchronized (a) {
                drawable = a.a.d(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.A = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.t0) != null) {
            return;
        }
        Object obj = this.y;
        if (onBackInvokedDispatcher != null && (s7Var = this.u0) != null) {
            e1.k(onBackInvokedDispatcher).unregisterOnBackInvokedCallback(e1.g(s7Var));
            this.u0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                onBackInvokedDispatcher2 = activity.getOnBackInvokedDispatcher();
                this.t0 = onBackInvokedDispatcher2;
                J();
            }
        }
        this.t0 = null;
        J();
    }

    public final void r(int i, y7 y7Var, mp0 mp0Var) {
        if (mp0Var == null) {
            if (y7Var == null && i >= 0) {
                y7[] y7VarArr = this.Z;
                if (i < y7VarArr.length) {
                    y7Var = y7VarArr[i];
                }
            }
            if (y7Var != null) {
                mp0Var = y7Var.h;
            }
        }
        if ((y7Var == null || y7Var.m) && !this.e0) {
            t7 t7Var = this.B;
            Window.Callback callback = this.A.getCallback();
            t7Var.getClass();
            try {
                t7Var.t = true;
                callback.onPanelClosed(i, mp0Var);
            } finally {
                t7Var.t = false;
            }
        }
    }

    public final void s(mp0 mp0Var) {
        m2 m2Var;
        if (this.Y) {
            return;
        }
        this.Y = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.G;
        actionBarOverlayLayout.j();
        ActionMenuView actionMenuView = ((pg1) actionBarOverlayLayout.t).a.p;
        if (actionMenuView != null && (m2Var = actionMenuView.I) != null) {
            m2Var.j();
            i2 i2Var = m2Var.I;
            if (i2Var != null && i2Var.b()) {
                i2Var.i.dismiss();
            }
        }
        Window.Callback callback = this.A.getCallback();
        if (callback != null && !this.e0) {
            callback.onPanelClosed(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
        }
        this.Y = false;
    }

    public final void t(y7 y7Var, boolean z) {
        x7 x7Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && y7Var.a == 0 && (actionBarOverlayLayout = this.G) != null) {
            actionBarOverlayLayout.j();
            if (((pg1) actionBarOverlayLayout.t).a.p()) {
                s(y7Var.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.z.getSystemService("window");
        if (windowManager != null && y7Var.m && (x7Var = y7Var.e) != null) {
            windowManager.removeView(x7Var);
            if (z) {
                r(y7Var.a, y7Var, null);
            }
        }
        y7Var.k = false;
        y7Var.l = false;
        y7Var.m = false;
        y7Var.f = null;
        y7Var.n = true;
        if (this.a0 == y7Var) {
            this.a0 = null;
        }
        if (y7Var.a == 0) {
            J();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e8, code lost:
    
        if (r6.j() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.v(android.view.KeyEvent):boolean");
    }

    public final void w(int i) {
        y7 A = A(i);
        if (A.h != null) {
            Bundle bundle = new Bundle();
            A.h.t(bundle);
            if (bundle.size() > 0) {
                A.p = bundle;
            }
            A.h.w();
            A.h.clear();
        }
        A.o = true;
        A.n = true;
        if ((i == 108 || i == 0) && this.G != null) {
            y7 A2 = A(0);
            A2.k = false;
            H(A2, null);
        }
    }

    public final void x() {
        ViewGroup viewGroup;
        if (this.O) {
            return;
        }
        Context context = this.z;
        int[] iArr = sz0.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            t0.o("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        int i = 0;
        int i2 = 1;
        if (obtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            g(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            g(FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.W = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        y();
        this.A.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.X) {
            viewGroup = this.V ? (ViewGroup) from.inflate(com.owner.tapee.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.owner.tapee.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.W) {
            viewGroup = (ViewGroup) from.inflate(com.owner.tapee.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.U = false;
            this.T = false;
        } else if (this.T) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.owner.tapee.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new nn(context, typedValue.resourceId) : context).inflate(com.owner.tapee.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.owner.tapee.R.id.decor_content_parent);
            this.G = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.A.getCallback());
            if (this.U) {
                this.G.i(FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD);
            }
            if (this.R) {
                this.G.i(2);
            }
            if (this.S) {
                this.G.i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.T + ", windowActionBarOverlay: " + this.U + ", android:windowIsFloating: " + this.W + ", windowActionModeOverlay: " + this.V + ", windowNoTitle: " + this.X + " }");
        }
        q7 q7Var = new q7(this, i);
        WeakHashMap weakHashMap = pm1.a;
        gm1.c(viewGroup, q7Var);
        if (this.G == null) {
            this.Q = (TextView) viewGroup.findViewById(com.owner.tapee.R.id.title);
        }
        boolean z = kn1.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.owner.tapee.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.A.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.A.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new q7(this, i2));
        this.P = viewGroup;
        Object obj = this.y;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.F;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.G;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                w1 w1Var = this.D;
                if (w1Var != null) {
                    w1Var.q(title);
                } else {
                    TextView textView = this.Q;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.P.findViewById(R.id.content);
        View decorView = this.A.getDecorView();
        contentFrameLayout2.v.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.O = true;
        y7 A = A(0);
        if (this.e0 || A.h != null) {
            return;
        }
        C(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS);
    }

    public final void y() {
        if (this.A == null) {
            Object obj = this.y;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.A != null) {
            return;
        }
        t0.o("We have not been given a Window");
    }

    public final w7 z(Context context) {
        if (this.k0 == null) {
            if (t9.f == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                t9 t9Var = new t9();
                t9Var.b = new mi1();
                t9Var.c = applicationContext;
                t9Var.a = locationManager;
                t9.f = t9Var;
            }
            this.k0 = new u7(this, t9.f);
        }
        return this.k0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
