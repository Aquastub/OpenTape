package defpackage;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class g7 extends m60 implements k7 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private o7 mDelegate;
    private Resources mResources;

    public g7() {
        getSavedStateRegistry().c(DELEGATE_TAG, new e7(this));
        addOnContextAvailableListener(new f7(this));
    }

    @Override // defpackage.qk, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        z7 z7Var = (z7) getDelegate();
        z7Var.x();
        ((ViewGroup) z7Var.P.findViewById(R.id.content)).addView(view, layoutParams);
        z7Var.B.a(z7Var.A.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        z7 z7Var = (z7) getDelegate();
        z7Var.c0 = true;
        int i9 = z7Var.g0;
        if (i9 == -100) {
            i9 = o7.q;
        }
        int D = z7Var.D(context, i9);
        if (o7.c(context) && o7.c(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (o7.x) {
                    try {
                        ul0 ul0Var = o7.r;
                        if (ul0Var == null) {
                            if (o7.s == null) {
                                o7.s = ul0.a(vs.b0(context));
                            }
                            if (!o7.s.a.a.isEmpty()) {
                                o7.r = o7.s;
                            }
                        } else if (!ul0Var.equals(o7.s)) {
                            ul0 ul0Var2 = o7.r;
                            o7.s = ul0Var2;
                            vs.a0(context, ul0Var2.a.a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!o7.u) {
                o7.p.execute(new u4(context, 2));
            }
        }
        ul0 q = z7.q(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(z7.u(context, D, q, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof nn) {
            try {
                ((nn) context).a(z7.u(context, D, q, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (z7.x0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (configuration3.diff(configuration4) != 0) {
                    float f = configuration3.fontScale;
                    float f2 = configuration4.fontScale;
                    if (f != f2) {
                        configuration.fontScale = f2;
                    }
                    int i10 = configuration3.mcc;
                    int i11 = configuration4.mcc;
                    if (i10 != i11) {
                        configuration.mcc = i11;
                    }
                    int i12 = configuration3.mnc;
                    int i13 = configuration4.mnc;
                    if (i12 != i13) {
                        configuration.mnc = i13;
                    }
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configuration4.locale;
                    }
                    int i14 = configuration3.touchscreen;
                    int i15 = configuration4.touchscreen;
                    if (i14 != i15) {
                        configuration.touchscreen = i15;
                    }
                    int i16 = configuration3.keyboard;
                    int i17 = configuration4.keyboard;
                    if (i16 != i17) {
                        configuration.keyboard = i17;
                    }
                    int i18 = configuration3.keyboardHidden;
                    int i19 = configuration4.keyboardHidden;
                    if (i18 != i19) {
                        configuration.keyboardHidden = i19;
                    }
                    int i20 = configuration3.navigation;
                    int i21 = configuration4.navigation;
                    if (i20 != i21) {
                        configuration.navigation = i21;
                    }
                    int i22 = configuration3.navigationHidden;
                    int i23 = configuration4.navigationHidden;
                    if (i22 != i23) {
                        configuration.navigationHidden = i23;
                    }
                    int i24 = configuration3.orientation;
                    int i25 = configuration4.orientation;
                    if (i24 != i25) {
                        configuration.orientation = i25;
                    }
                    int i26 = configuration3.screenLayout & 15;
                    int i27 = configuration4.screenLayout & 15;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    int i28 = configuration3.screenLayout & 192;
                    int i29 = configuration4.screenLayout & 192;
                    if (i28 != i29) {
                        configuration.screenLayout |= i29;
                    }
                    int i30 = configuration3.screenLayout & 48;
                    int i31 = configuration4.screenLayout & 48;
                    if (i30 != i31) {
                        configuration.screenLayout |= i31;
                    }
                    int i32 = configuration3.screenLayout & 768;
                    int i33 = configuration4.screenLayout & 768;
                    if (i32 != i33) {
                        configuration.screenLayout |= i33;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        i = configuration3.colorMode;
                        int i34 = i & 3;
                        i2 = configuration4.colorMode;
                        if (i34 != (i2 & 3)) {
                            i7 = configuration.colorMode;
                            i8 = configuration4.colorMode;
                            configuration.colorMode = i7 | (i8 & 3);
                        }
                        i3 = configuration3.colorMode;
                        int i35 = i3 & 12;
                        i4 = configuration4.colorMode;
                        if (i35 != (i4 & 12)) {
                            i5 = configuration.colorMode;
                            i6 = configuration4.colorMode;
                            configuration.colorMode = i5 | (i6 & 12);
                        }
                    }
                    int i36 = configuration3.uiMode & 15;
                    int i37 = configuration4.uiMode & 15;
                    if (i36 != i37) {
                        configuration.uiMode |= i37;
                    }
                    int i38 = configuration3.uiMode & 48;
                    int i39 = configuration4.uiMode & 48;
                    if (i38 != i39) {
                        configuration.uiMode |= i39;
                    }
                    int i40 = configuration3.screenWidthDp;
                    int i41 = configuration4.screenWidthDp;
                    if (i40 != i41) {
                        configuration.screenWidthDp = i41;
                    }
                    int i42 = configuration3.screenHeightDp;
                    int i43 = configuration4.screenHeightDp;
                    if (i42 != i43) {
                        configuration.screenHeightDp = i43;
                    }
                    int i44 = configuration3.smallestScreenWidthDp;
                    int i45 = configuration4.smallestScreenWidthDp;
                    if (i44 != i45) {
                        configuration.smallestScreenWidthDp = i45;
                    }
                    int i46 = configuration3.densityDpi;
                    int i47 = configuration4.densityDpi;
                    if (i46 != i47) {
                        configuration.densityDpi = i47;
                    }
                }
            }
            Configuration u = z7.u(context, D, q, configuration, true);
            nn nnVar = new nn(context, com.owner.tapee.R.style.Theme_AppCompat_Empty);
            nnVar.a(u);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = nnVar.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        v9.h(theme);
                    } else {
                        synchronized (vs.t) {
                            if (!vs.v) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    vs.u = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                }
                                vs.v = true;
                            }
                            Method method = vs.u;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException e2) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                    vs.u = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = nnVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        w1 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.pk, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        w1 supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.k(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        z7 z7Var = (z7) getDelegate();
        z7Var.x();
        return (T) z7Var.A.findViewById(i);
    }

    public o7 getDelegate() {
        if (this.mDelegate == null) {
            d71 d71Var = o7.p;
            this.mDelegate = new z7(this, null, this, this);
        }
        return this.mDelegate;
    }

    public z1 getDrawerToggleDelegate() {
        ((z7) getDelegate()).getClass();
        return new wa(19);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        z7 z7Var = (z7) getDelegate();
        if (z7Var.E == null) {
            z7Var.B();
            w1 w1Var = z7Var.D;
            z7Var.E = new sc1(w1Var != null ? w1Var.e() : z7Var.z);
        }
        return z7Var.E;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        return resources == null ? super.getResources() : resources;
    }

    public w1 getSupportActionBar() {
        z7 z7Var = (z7) getDelegate();
        z7Var.B();
        return z7Var.D;
    }

    public Intent getSupportParentActivityIntent() {
        return fu1.s(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().b();
    }

    @Override // defpackage.qk, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        z7 z7Var = (z7) getDelegate();
        if (z7Var.T && z7Var.O) {
            z7Var.B();
            w1 w1Var = z7Var.D;
            if (w1Var != null) {
                w1Var.h();
            }
        }
        e8 a = e8.a();
        Context context = z7Var.z;
        synchronized (a) {
            b31 b31Var = a.a;
            synchronized (b31Var) {
                im0 im0Var = (im0) b31Var.b.get(context);
                if (im0Var != null) {
                    im0Var.a();
                }
            }
        }
        z7Var.f0 = new Configuration(z7Var.z.getResources().getConfiguration());
        z7Var.o(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(le1 le1Var) {
        ArrayList arrayList = le1Var.p;
        g7 g7Var = le1Var.q;
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = fu1.s(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(g7Var.getPackageManager());
            }
            int size = arrayList.size();
            try {
                for (Intent t = fu1.t(g7Var, component); t != null; t = fu1.t(g7Var, t.getComponent())) {
                    arrayList.add(size, t);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
    }

    @Override // defpackage.m60, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.m60, defpackage.qk, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        w1 supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // defpackage.qk, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((z7) getDelegate()).x();
    }

    @Override // defpackage.m60, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        z7 z7Var = (z7) getDelegate();
        z7Var.B();
        w1 w1Var = z7Var.D;
        if (w1Var != null) {
            w1Var.o(true);
        }
    }

    @Override // defpackage.m60, android.app.Activity
    public void onStart() {
        super.onStart();
        ((z7) getDelegate()).o(true, false);
    }

    @Override // defpackage.m60, android.app.Activity
    public void onStop() {
        super.onStop();
        z7 z7Var = (z7) getDelegate();
        z7Var.B();
        w1 w1Var = z7Var.D;
        if (w1Var != null) {
            w1Var.o(false);
        }
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        le1 le1Var = new le1(this);
        onCreateSupportNavigateUpTaskStack(le1Var);
        onPrepareSupportNavigateUpTaskStack(le1Var);
        ArrayList arrayList = le1Var.p;
        if (arrayList.isEmpty()) {
            t0.o("No intents added to TaskStackBuilder; cannot startActivities");
            return false;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        le1Var.q.startActivities(intentArr, null);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        getDelegate().l(charSequence);
    }

    @Override // defpackage.k7
    public r2 onWindowStartingSupportActionMode(q2 q2Var) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        w1 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.l()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // defpackage.qk, android.app.Activity
    public void setContentView(int i) {
        initializeViewTreeOwners();
        getDelegate().h(i);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        z7 z7Var = (z7) getDelegate();
        if (z7Var.y instanceof Activity) {
            z7Var.B();
            w1 w1Var = z7Var.D;
            if (w1Var instanceof fp1) {
                t0.o("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            z7Var.E = null;
            if (w1Var != null) {
                w1Var.i();
            }
            z7Var.D = null;
            if (toolbar != null) {
                Object obj = z7Var.y;
                mg1 mg1Var = new mg1(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : z7Var.F, z7Var.B);
                z7Var.D = mg1Var;
                z7Var.B.q = mg1Var.c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                z7Var.B.q = null;
            }
            z7Var.b();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        ((z7) getDelegate()).h0 = i;
    }

    public r2 startSupportActionMode(q2 q2Var) {
        return getDelegate().n(q2Var);
    }

    public void supportInvalidateOptionsMenu() {
        getDelegate().b();
    }

    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().g(i);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    @Override // defpackage.qk, android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().j(view);
    }

    @Override // defpackage.qk, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().k(view, layoutParams);
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public void onLocalesChanged(ul0 ul0Var) {
    }

    public void onNightModeChanged(int i) {
    }

    public void onPrepareSupportNavigateUpTaskStack(le1 le1Var) {
    }

    @Override // defpackage.k7
    public void onSupportActionModeFinished(r2 r2Var) {
    }

    @Override // defpackage.k7
    public void onSupportActionModeStarted(r2 r2Var) {
    }

    @Deprecated
    public void setSupportProgress(int i) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z) {
    }
}
