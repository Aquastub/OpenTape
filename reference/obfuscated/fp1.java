package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fp1 extends w1 implements c2 {
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public at e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public ep1 i;
    public ep1 j;
    public n8 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public g21 t;
    public boolean u;
    public boolean v;
    public final cp1 w;
    public final cp1 x;
    public final dp1 y;
    public static final AccelerateInterpolator z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public fp1(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        int i = 0;
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new cp1(this, i);
        this.x = new cp1(this, 1);
        this.y = new dp1(this, i);
        View decorView = activity.getWindow().getDecorView();
        t(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.w1
    public final boolean b() {
        hg1 hg1Var;
        at atVar = this.e;
        if (atVar == null || (hg1Var = ((pg1) atVar).a.e0) == null || hg1Var.q == null) {
            return false;
        }
        hg1 hg1Var2 = ((pg1) atVar).a.e0;
        sp0 sp0Var = hg1Var2 == null ? null : hg1Var2.q;
        if (sp0Var == null) {
            return true;
        }
        sp0Var.collapseActionView();
        return true;
    }

    @Override // defpackage.w1
    public final void c(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        ArrayList arrayList = this.m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        te0.y();
    }

    @Override // defpackage.w1
    public final int d() {
        return ((pg1) this.e).b;
    }

    @Override // defpackage.w1
    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(com.owner.tapee.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // defpackage.w1
    public final void f() {
        if (this.p) {
            return;
        }
        this.p = true;
        v(false);
    }

    @Override // defpackage.w1
    public final void h() {
        u(this.a.getResources().getBoolean(com.owner.tapee.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.w1
    public final boolean j(int i, KeyEvent keyEvent) {
        mp0 mp0Var;
        ep1 ep1Var = this.i;
        if (ep1Var == null || (mp0Var = ep1Var.s) == null) {
            return false;
        }
        mp0Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return mp0Var.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.w1
    public final void m(ColorDrawable colorDrawable) {
        this.d.setPrimaryBackground(colorDrawable);
    }

    @Override // defpackage.w1
    public final void n(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        pg1 pg1Var = (pg1) this.e;
        int i2 = pg1Var.b;
        this.h = true;
        pg1Var.a((i & 4) | (i2 & (-5)));
    }

    @Override // defpackage.w1
    public final void o(boolean z2) {
        g21 g21Var;
        this.u = z2;
        if (z2 || (g21Var = this.t) == null) {
            return;
        }
        g21Var.b();
    }

    @Override // defpackage.w1
    public final void p(String str) {
        pg1 pg1Var = (pg1) this.e;
        pg1Var.g = true;
        Toolbar toolbar = pg1Var.a;
        pg1Var.h = str;
        if ((pg1Var.b & 8) != 0) {
            toolbar.setTitle(str);
            if (pg1Var.g) {
                pm1.n(toolbar.getRootView(), str);
            }
        }
    }

    @Override // defpackage.w1
    public final void q(CharSequence charSequence) {
        pg1 pg1Var = (pg1) this.e;
        if (pg1Var.g) {
            return;
        }
        Toolbar toolbar = pg1Var.a;
        pg1Var.h = charSequence;
        if ((pg1Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (pg1Var.g) {
                pm1.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.w1
    public final r2 r(n8 n8Var) {
        ep1 ep1Var = this.i;
        if (ep1Var != null) {
            ep1Var.a();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.e();
        ep1 ep1Var2 = new ep1(this, this.f.getContext(), n8Var);
        mp0 mp0Var = ep1Var2.s;
        mp0Var.w();
        try {
            if (!((q2) ep1Var2.t.q).d(ep1Var2, mp0Var)) {
                return null;
            }
            this.i = ep1Var2;
            ep1Var2.g();
            this.f.c(ep1Var2);
            s(true);
            return ep1Var2;
        } finally {
            mp0Var.v();
        }
    }

    public final void s(boolean z2) {
        gn1 j;
        gn1 gn1Var;
        boolean z3 = this.r;
        if (z2) {
            if (!z3) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                v(false);
            }
        } else if (z3) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            v(false);
        }
        boolean isLaidOut = this.d.isLaidOut();
        at atVar = this.e;
        if (!isLaidOut) {
            if (z2) {
                ((pg1) atVar).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((pg1) atVar).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            pg1 pg1Var = (pg1) atVar;
            j = pm1.a(pg1Var.a);
            j.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            j.c(100L);
            j.d(new og1(pg1Var, 4));
            gn1Var = this.f.j(0, 200L);
        } else {
            pg1 pg1Var2 = (pg1) atVar;
            gn1 a = pm1.a(pg1Var2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new og1(pg1Var2, 0));
            j = this.f.j(8, 100L);
            gn1Var = a;
        }
        g21 g21Var = new g21();
        ArrayList arrayList = (ArrayList) g21Var.c;
        arrayList.add(j);
        View view = (View) j.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) gn1Var.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(gn1Var);
        g21Var.c();
    }

    public final void t(View view) {
        at wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.owner.tapee.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.owner.tapee.R.id.action_bar);
        if (findViewById instanceof at) {
            wrapper = (at) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.owner.tapee.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.owner.tapee.R.id.action_bar_container);
        this.d = actionBarContainer;
        at atVar = this.e;
        if (atVar == null || this.f == null || actionBarContainer == null) {
            t0.o(fp1.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((pg1) atVar).a.getContext();
        this.a = context;
        if ((((pg1) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        u(context.getResources().getBoolean(com.owner.tapee.R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, sz0.a, com.owner.tapee.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.v) {
                t0.o("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = pm1.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void u(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((pg1) this.e).getClass();
        } else {
            ((pg1) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((pg1) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void v(boolean z2) {
        int i = 1;
        boolean z3 = this.r || !(this.p || this.q);
        boolean z4 = this.s;
        dp1 dp1Var = this.y;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.s = false;
                g21 g21Var = this.t;
                if (g21Var != null) {
                    g21Var.b();
                }
                int i2 = this.n;
                cp1 cp1Var = this.w;
                if (i2 != 0 || (!this.u && !z2)) {
                    cp1Var.r();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                g21 g21Var2 = new g21();
                ArrayList arrayList = (ArrayList) g21Var2.c;
                float f = -this.d.getHeight();
                if (z2) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                gn1 a = pm1.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(dp1Var != null ? new d7(i, dp1Var, view2) : null);
                }
                if (!g21Var2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    gn1 a2 = pm1.a(view);
                    a2.e(f);
                    if (!g21Var2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z5 = g21Var2.b;
                if (!z5) {
                    g21Var2.d = z;
                }
                if (!z5) {
                    g21Var2.a = 250L;
                }
                if (!z5) {
                    g21Var2.e = cp1Var;
                }
                this.t = g21Var2;
                g21Var2.c();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.s = true;
        g21 g21Var3 = this.t;
        if (g21Var3 != null) {
            g21Var3.b();
        }
        this.d.setVisibility(0);
        int i3 = this.n;
        cp1 cp1Var2 = this.x;
        if (i3 == 0 && (this.u || z2)) {
            this.d.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f2 = -this.d.getHeight();
            if (z2) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            g21 g21Var4 = new g21();
            ArrayList arrayList2 = (ArrayList) g21Var4.c;
            gn1 a3 = pm1.a(this.d);
            a3.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(dp1Var != null ? new d7(i, dp1Var, view3) : null);
            }
            if (!g21Var4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                gn1 a4 = pm1.a(view);
                a4.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                if (!g21Var4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z6 = g21Var4.b;
            if (!z6) {
                g21Var4.d = A;
            }
            if (!z6) {
                g21Var4.a = 250L;
            }
            if (!z6) {
                g21Var4.e = cp1Var2;
            }
            this.t = g21Var4;
            g21Var4.c();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (this.o && view != null) {
                view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            cp1Var2.r();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = pm1.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public fp1(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.s = true;
        this.w = new cp1(this, 0);
        this.x = new cp1(this, 1);
        this.y = new dp1(this, 0);
        t(dialog.getWindow().getDecorView());
    }
}
