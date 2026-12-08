package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class cu0 {
    private final CopyOnWriteArrayList<qf> cancellables = new CopyOnWriteArrayList<>();
    private d80 enabledChangedCallback;
    private boolean isEnabled;

    public cu0(boolean z) {
        this.isEnabled = z;
    }

    public final void addCancellable(qf qfVar) {
        qfVar.getClass();
        this.cancellables.add(qfVar);
    }

    public final d80 getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(ib ibVar) {
        ibVar.getClass();
    }

    public void handleOnBackStarted(ib ibVar) {
        ibVar.getClass();
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((qf) it.next()).cancel();
        }
    }

    public final void removeCancellable(qf qfVar) {
        qfVar.getClass();
        this.cancellables.remove(qfVar);
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        d80 d80Var = this.enabledChangedCallback;
        if (d80Var != null) {
            d80Var.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(d80 d80Var) {
        this.enabledChangedCallback = d80Var;
    }

    public void handleOnBackCancelled() {
    }
}
