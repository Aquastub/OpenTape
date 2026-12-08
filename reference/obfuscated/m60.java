package defpackage;

import android.annotation.SuppressLint;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class m60 extends qk {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final o60 mFragments;
    boolean mResumed;
    final xj0 mFragmentLifecycleRegistry = new xj0(this);
    boolean mStopped = true;

    public m60() {
        final g7 g7Var = (g7) this;
        this.mFragments = new o60(new l60(g7Var));
        getSavedStateRegistry().c(LIFECYCLE_TAG, new i60(g7Var, 0));
        final int i = 0;
        addOnConfigurationChangedListener(new en() { // from class: j60
            @Override // defpackage.en
            public final void accept(Object obj) {
                int i2 = i;
                g7 g7Var2 = g7Var;
                switch (i2) {
                    case 0:
                        g7Var2.mFragments.a();
                        break;
                    default:
                        g7Var2.mFragments.a();
                        break;
                }
            }
        });
        final int i2 = 1;
        addOnNewIntentListener(new en() { // from class: j60
            @Override // defpackage.en
            public final void accept(Object obj) {
                int i22 = i2;
                g7 g7Var2 = g7Var;
                switch (i22) {
                    case 0:
                        g7Var2.mFragments.a();
                        break;
                    default:
                        g7Var2.mFragments.a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new k60(g7Var, 0));
    }

    public static boolean d(c70 c70Var) {
        boolean z = false;
        for (h60 h60Var : c70Var.c.t()) {
            if (h60Var != null) {
                l60 l60Var = h60Var.I;
                if ((l60Var == null ? null : l60Var.A) != null) {
                    z |= d(h60Var.f());
                }
                p70 p70Var = h60Var.f0;
                mj0 mj0Var = mj0.r;
                mj0 mj0Var2 = mj0.s;
                if (p70Var != null) {
                    p70Var.b();
                    if (p70Var.r.i.compareTo(mj0Var2) >= 0) {
                        xj0 xj0Var = h60Var.f0.r;
                        xj0Var.d("setCurrentState");
                        xj0Var.f(mj0Var);
                        z = true;
                    }
                }
                if (h60Var.e0.i.compareTo(mj0Var2) >= 0) {
                    xj0 xj0Var2 = h60Var.e0;
                    xj0Var2.d("setCurrentState");
                    xj0Var2.f(mj0Var);
                    z = true;
                }
            }
        }
        return z;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.a.z.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                dn1 viewModelStore = getViewModelStore();
                viewModelStore.getClass();
                pp ppVar = pp.b;
                ppVar.getClass();
                y4 y4Var = new y4(viewModelStore, ol0.b, ppVar);
                fi a = x11.a(ol0.class);
                String b = a.b();
                if (b == null) {
                    t0.k("Local and anonymous classes can not be ViewModels");
                    return;
                }
                ga1 ga1Var = ((ol0) y4Var.v(a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b))).a;
                if (ga1Var.r > 0) {
                    printWriter.print(str2);
                    printWriter.println("Loaders:");
                    if (ga1Var.r > 0) {
                        if (ga1Var.c(0) != null) {
                            te0.y();
                            return;
                        }
                        printWriter.print(str2);
                        printWriter.print("  #");
                        printWriter.print(ga1Var.p[0]);
                        printWriter.print(": ");
                        throw null;
                    }
                }
            }
            this.mFragments.a.z.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public c70 getSupportFragmentManager() {
        return this.mFragments.a.z;
    }

    @Deprecated
    public nl0 getSupportLoaderManager() {
        return new pl0(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        while (d(getSupportFragmentManager())) {
        }
    }

    @Override // defpackage.qk, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.qk, defpackage.pk, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(lj0.ON_CREATE);
        d70 d70Var = this.mFragments.a.z;
        d70Var.F = false;
        d70Var.G = false;
        d70Var.M.f = false;
        d70Var.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.a.z.k();
        this.mFragmentLifecycleRegistry.e(lj0.ON_DESTROY);
    }

    @Override // defpackage.qk, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.a.z.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.a.z.t(5);
        this.mFragmentLifecycleRegistry.e(lj0.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // defpackage.qk, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.a.z.y(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(lj0.ON_RESUME);
        d70 d70Var = this.mFragments.a.z;
        d70Var.F = false;
        d70Var.G = false;
        d70Var.M.f = false;
        d70Var.t(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            d70 d70Var = this.mFragments.a.z;
            d70Var.F = false;
            d70Var.G = false;
            d70Var.M.f = false;
            d70Var.t(4);
        }
        this.mFragments.a.z.y(true);
        this.mFragmentLifecycleRegistry.e(lj0.ON_START);
        d70 d70Var2 = this.mFragments.a.z;
        d70Var2.F = false;
        d70Var2.G = false;
        d70Var2.M.f = false;
        d70Var2.t(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        d70 d70Var = this.mFragments.a.z;
        d70Var.G = true;
        d70Var.M.f = true;
        d70Var.t(4);
        this.mFragmentLifecycleRegistry.e(lj0.ON_STOP);
    }

    public void setEnterSharedElementCallback(m81 m81Var) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(m81 m81Var) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(h60 h60Var, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            h60Var.K(intent, i, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(h60 h60Var, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        Intent intent2;
        if (i == -1) {
            startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (h60Var.I == null) {
            t0.o(ev.n("Fragment ", h60Var, " not attached to Activity"));
            return;
        }
        if (c70.G(2)) {
            Log.v("FragmentManager", "Fragment " + h60Var + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
        }
        c70 i5 = h60Var.i();
        if (i5.B == null) {
            l60 l60Var = i5.u;
            if (i == -1) {
                l60Var.w.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
                return;
            } else {
                l60Var.getClass();
                t0.o("Starting intent sender with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (c70.G(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + h60Var);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        intentSender.getClass();
        ze0 ze0Var = new ze0(intentSender, intent2, i2, i3);
        i5.D.addLast(new z60(h60Var.u, i));
        if (c70.G(2)) {
            Log.v("FragmentManager", "Fragment " + h60Var + "is launching an IntentSender for result ");
        }
        i5.B.a(ze0Var, null);
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    public void startActivityFromFragment(h60 h60Var, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityFromFragment(h60Var, intent, i, (Bundle) null);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(h60 h60Var) {
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }
}
