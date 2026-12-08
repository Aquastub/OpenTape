package defpackage;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.owner.tapee.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class qk extends pk implements en1, db0, k51, k3 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final hk Companion = new hk();
    private dn1 _viewModelStore;
    private final j3 activityResultRegistry;
    private int contentLayoutId;
    private final dj0 defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final dj0 fullyDrawnReporter$delegate;
    private final AtomicInteger nextLocalRequestCode;
    private final dj0 onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<en> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<en> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<en> onNewIntentListeners;
    private final CopyOnWriteArrayList<en> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<en> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final kk reportFullyDrawnExecutor;
    private final i51 savedStateRegistryController;
    private final kn contextAwareHelper = new kn();
    private final qp0 menuHostHelper = new qp0(new ek(this, 0));

    public qk() {
        j51 j51Var = new j51(this, new c51(this, 1));
        this.savedStateRegistryController = new i51(j51Var);
        this.reportFullyDrawnExecutor = new lk(this);
        this.fullyDrawnReporter$delegate = new jd1(new ok(this, 2));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new nk(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() == null) {
            t0.o("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        getLifecycle().a(new fk(this, 0));
        int i = 1;
        getLifecycle().a(new fk(this, i));
        getLifecycle().a(new p01(this, i));
        j51Var.a();
        ef0.g0(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new i60(this, 1));
        addOnContextAvailableListener(new k60(this, 1));
        this.defaultViewModelProviderFactory$delegate = new jd1(new ok(this, 0));
        this.onBackPressedDispatcher$delegate = new jd1(new ok(this, 3));
    }

    public static void a(qk qkVar, Context context) {
        context.getClass();
        Bundle a = qkVar.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (a != null) {
            j3 j3Var = qkVar.activityResultRegistry;
            LinkedHashMap linkedHashMap = j3Var.b;
            LinkedHashMap linkedHashMap2 = j3Var.a;
            Bundle bundle = j3Var.g;
            ArrayList<Integer> integerArrayList = a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                j3Var.d.addAll(stringArrayList2);
            }
            Bundle bundle2 = a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        oi1.e(linkedHashMap2);
                        linkedHashMap2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i);
                num2.getClass();
                int intValue = num2.intValue();
                String str2 = stringArrayList.get(i);
                str2.getClass();
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(intValue), str3);
                j3Var.b.put(str3, Integer.valueOf(intValue));
            }
        }
    }

    public static final void access$ensureViewModelStore(qk qkVar) {
        if (qkVar._viewModelStore == null) {
            jk jkVar = (jk) qkVar.getLastNonConfigurationInstance();
            if (jkVar != null) {
                qkVar._viewModelStore = jkVar.b;
            }
            if (qkVar._viewModelStore == null) {
                qkVar._viewModelStore = new dn1();
            }
        }
    }

    public static void b(qk qkVar, uj0 uj0Var, lj0 lj0Var) {
        if (lj0Var == lj0.ON_DESTROY) {
            qkVar.contextAwareHelper.b = null;
            if (!qkVar.isChangingConfigurations()) {
                qkVar.getViewModelStore().a();
            }
            lk lkVar = (lk) qkVar.reportFullyDrawnExecutor;
            qk qkVar2 = lkVar.s;
            qkVar2.getWindow().getDecorView().removeCallbacks(lkVar);
            qkVar2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(lkVar);
        }
    }

    public static Bundle c(qk qkVar) {
        Bundle bundle = new Bundle();
        j3 j3Var = qkVar.activityResultRegistry;
        j3Var.getClass();
        LinkedHashMap linkedHashMap = j3Var.b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(j3Var.d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(j3Var.g));
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        kk kkVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk) kkVar).a(decorView);
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(eq0 eq0Var, uj0 uj0Var) {
        eq0Var.getClass();
        uj0Var.getClass();
        qp0 qp0Var = this.menuHostHelper;
        qp0Var.b.add(eq0Var);
        qp0Var.a.run();
        nj0 lifecycle = uj0Var.getLifecycle();
        HashMap hashMap = qp0Var.c;
        pp0 pp0Var = (pp0) hashMap.remove(eq0Var);
        if (pp0Var != null) {
            pp0Var.a.b(pp0Var.b);
            pp0Var.b = null;
        }
        hashMap.put(eq0Var, new pp0(lifecycle, new gk(1, qp0Var, eq0Var)));
    }

    public final void addOnConfigurationChangedListener(en enVar) {
        enVar.getClass();
        this.onConfigurationChangedListeners.add(enVar);
    }

    public final void addOnContextAvailableListener(mu0 mu0Var) {
        mu0Var.getClass();
        kn knVar = this.contextAwareHelper;
        knVar.getClass();
        qk qkVar = knVar.b;
        if (qkVar != null) {
            mu0Var.a(qkVar);
        }
        knVar.a.add(mu0Var);
    }

    public final void addOnMultiWindowModeChangedListener(en enVar) {
        enVar.getClass();
        this.onMultiWindowModeChangedListeners.add(enVar);
    }

    public final void addOnNewIntentListener(en enVar) {
        enVar.getClass();
        this.onNewIntentListeners.add(enVar);
    }

    public final void addOnPictureInPictureModeChangedListener(en enVar) {
        enVar.getClass();
        this.onPictureInPictureModeChangedListeners.add(enVar);
    }

    public final void addOnTrimMemoryListener(en enVar) {
        enVar.getClass();
        this.onTrimMemoryListeners.add(enVar);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.add(runnable);
    }

    @Override // defpackage.k3
    public final j3 getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // defpackage.db0
    public qp getDefaultViewModelCreationExtras() {
        nr0 nr0Var = new nr0(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = nr0Var.a;
        if (application != null) {
            Application application2 = getApplication();
            application2.getClass();
            linkedHashMap.put(zm1.d, application2);
        }
        linkedHashMap.put(ef0.e, this);
        linkedHashMap.put(ef0.f, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(ef0.g, extras);
        }
        return nr0Var;
    }

    public an1 getDefaultViewModelProviderFactory() {
        return (an1) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public c80 getFullyDrawnReporter() {
        return (c80) this.fullyDrawnReporter$delegate.getValue();
    }

    public Object getLastCustomNonConfigurationInstance() {
        jk jkVar = (jk) getLastNonConfigurationInstance();
        if (jkVar != null) {
            return jkVar.a;
        }
        return null;
    }

    @Override // defpackage.pk, defpackage.uj0
    public nj0 getLifecycle() {
        return super.getLifecycle();
    }

    public final ju0 getOnBackPressedDispatcher() {
        return (ju0) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // defpackage.k51
    public final h51 getSavedStateRegistry() {
        return this.savedStateRegistryController.b;
    }

    @Override // defpackage.en1
    public dn1 getViewModelStore() {
        if (getApplication() == null) {
            t0.o("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this._viewModelStore == null) {
            jk jkVar = (jk) getLastNonConfigurationInstance();
            if (jkVar != null) {
                this._viewModelStore = jkVar.b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new dn1();
            }
        }
        dn1 dn1Var = this._viewModelStore;
        dn1Var.getClass();
        return dn1Var;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.activityResultRegistry.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        getOnBackPressedDispatcher().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator<en> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // defpackage.pk, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.a(bundle);
        kn knVar = this.contextAwareHelper;
        knVar.getClass();
        knVar.b = this;
        Iterator it = knVar.a.iterator();
        while (it.hasNext()) {
            ((mu0) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = o21.q;
        m21.b(this);
        int i2 = this.contentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        qp0 qp0Var = this.menuHostHelper;
        getMenuInflater();
        Iterator it = qp0Var.b.iterator();
        while (it.hasNext()) {
            ((v60) ((eq0) it.next())).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.menuHostHelper.a();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<en> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new lr0(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator<en> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((v60) ((eq0) it.next())).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<en> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new jw0(z));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.menuHostHelper.b.iterator();
        while (it.hasNext()) {
            ((v60) ((eq0) it.next())).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.activityResultRegistry.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        jk jkVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        dn1 dn1Var = this._viewModelStore;
        if (dn1Var == null && (jkVar = (jk) getLastNonConfigurationInstance()) != null) {
            dn1Var = jkVar.b;
        }
        if (dn1Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        jk jkVar2 = new jk();
        jkVar2.a = onRetainCustomNonConfigurationInstance;
        jkVar2.b = dn1Var;
        return jkVar2;
    }

    @Override // defpackage.pk, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        if (getLifecycle() instanceof xj0) {
            nj0 lifecycle = getLifecycle();
            lifecycle.getClass();
            xj0 xj0Var = (xj0) lifecycle;
            xj0Var.d("setCurrentState");
            xj0Var.f(mj0.r);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.b(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<en> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.b;
    }

    public final <I, O> e3 registerForActivityResult(c3 c3Var, j3 j3Var, a3 a3Var) {
        c3Var.getClass();
        j3Var.getClass();
        a3Var.getClass();
        return j3Var.d("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, c3Var, a3Var);
    }

    public void removeMenuProvider(eq0 eq0Var) {
        eq0Var.getClass();
        this.menuHostHelper.b(eq0Var);
    }

    public final void removeOnConfigurationChangedListener(en enVar) {
        enVar.getClass();
        this.onConfigurationChangedListeners.remove(enVar);
    }

    public final void removeOnContextAvailableListener(mu0 mu0Var) {
        mu0Var.getClass();
        kn knVar = this.contextAwareHelper;
        knVar.getClass();
        knVar.a.remove(mu0Var);
    }

    public final void removeOnMultiWindowModeChangedListener(en enVar) {
        enVar.getClass();
        this.onMultiWindowModeChangedListeners.remove(enVar);
    }

    public final void removeOnNewIntentListener(en enVar) {
        enVar.getClass();
        this.onNewIntentListeners.remove(enVar);
    }

    public final void removeOnPictureInPictureModeChangedListener(en enVar) {
        enVar.getClass();
        this.onPictureInPictureModeChangedListeners.remove(enVar);
    }

    public final void removeOnTrimMemoryListener(en enVar) {
        enVar.getClass();
        this.onTrimMemoryListeners.remove(enVar);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        runnable.getClass();
        this.onUserLeaveHintListeners.remove(runnable);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (us1.F()) {
                us1.h("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            c80 fullyDrawnReporter = getFullyDrawnReporter();
            synchronized (fullyDrawnReporter.a) {
                try {
                    fullyDrawnReporter.b = true;
                    ArrayList arrayList = fullyDrawnReporter.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((d80) obj).invoke();
                    }
                    fullyDrawnReporter.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        initializeViewTreeOwners();
        kk kkVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk) kkVar).a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        kk kkVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk) kkVar).a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        kk kkVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ((lk) kkVar).a(decorView);
        super.setContentView(view, layoutParams);
    }

    public final <I, O> e3 registerForActivityResult(c3 c3Var, a3 a3Var) {
        c3Var.getClass();
        a3Var.getClass();
        return registerForActivityResult(c3Var, this.activityResultRegistry, a3Var);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<en> it = this.onMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new lr0(z));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<en> it = this.onPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new jw0(z));
        }
    }

    public void addMenuProvider(eq0 eq0Var) {
        eq0Var.getClass();
        qp0 qp0Var = this.menuHostHelper;
        qp0Var.b.add(eq0Var);
        qp0Var.a.run();
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(final eq0 eq0Var, uj0 uj0Var, final mj0 mj0Var) {
        eq0Var.getClass();
        uj0Var.getClass();
        mj0Var.getClass();
        final qp0 qp0Var = this.menuHostHelper;
        qp0Var.getClass();
        nj0 lifecycle = uj0Var.getLifecycle();
        HashMap hashMap = qp0Var.c;
        pp0 pp0Var = (pp0) hashMap.remove(eq0Var);
        if (pp0Var != null) {
            pp0Var.a.b(pp0Var.b);
            pp0Var.b = null;
        }
        hashMap.put(eq0Var, new pp0(lifecycle, new rj0() { // from class: op0
            @Override // defpackage.rj0
            public final void onStateChanged(uj0 uj0Var2, lj0 lj0Var) {
                qp0 qp0Var2 = qp0.this;
                qp0Var2.getClass();
                Runnable runnable = qp0Var2.a;
                CopyOnWriteArrayList copyOnWriteArrayList = qp0Var2.b;
                lj0.Companion.getClass();
                mj0 mj0Var2 = mj0Var;
                int ordinal = mj0Var2.ordinal();
                lj0 lj0Var2 = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : lj0.ON_RESUME : lj0.ON_START : lj0.ON_CREATE;
                eq0 eq0Var2 = eq0Var;
                if (lj0Var == lj0Var2) {
                    copyOnWriteArrayList.add(eq0Var2);
                    runnable.run();
                } else if (lj0Var == lj0.ON_DESTROY) {
                    qp0Var2.b(eq0Var2);
                } else if (lj0Var == jj0.a(mj0Var2)) {
                    copyOnWriteArrayList.remove(eq0Var2);
                    runnable.run();
                }
            }
        }));
    }
}
