package defpackage;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ut implements rj0 {
    public final /* synthetic */ int p = 0;
    public final Object q;
    public final Object r;

    public ut(tj0 tj0Var) {
        this.q = tj0Var;
        ji jiVar = ji.c;
        Class<?> cls = tj0Var.getClass();
        hi hiVar = (hi) jiVar.a.get(cls);
        this.r = hiVar == null ? jiVar.a(cls, null) : hiVar;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        int i = this.p;
        Object obj = this.q;
        Object obj2 = this.r;
        switch (i) {
            case 0:
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) obj;
                switch (tt.a[lj0Var.ordinal()]) {
                    case 1:
                        defaultLifecycleObserver.onCreate(uj0Var);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(uj0Var);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(uj0Var);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(uj0Var);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(uj0Var);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(uj0Var);
                        break;
                    case 7:
                        t0.k("ON_ANY must not been send by anybody");
                        break;
                    default:
                        te0.b();
                        break;
                }
                rj0 rj0Var = (rj0) obj2;
                if (rj0Var != null) {
                    rj0Var.onStateChanged(uj0Var, lj0Var);
                    break;
                }
                break;
            case 1:
                if (lj0Var == lj0.ON_START) {
                    ((nj0) obj).b(this);
                    ((h51) obj2).d();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((hi) obj2).a;
                hi.a((List) hashMap.get(lj0Var), uj0Var, lj0Var, obj);
                hi.a((List) hashMap.get(lj0.ON_ANY), uj0Var, lj0Var, obj);
                break;
        }
    }

    public ut(DefaultLifecycleObserver defaultLifecycleObserver, rj0 rj0Var) {
        defaultLifecycleObserver.getClass();
        this.q = defaultLifecycleObserver;
        this.r = rj0Var;
    }

    public ut(nj0 nj0Var, h51 h51Var) {
        this.q = nj0Var;
        this.r = h51Var;
    }
}
