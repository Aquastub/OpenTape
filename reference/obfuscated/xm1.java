package defpackage;

import java.io.Closeable;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class xm1 {
    private final ym1 impl = new ym1();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        str.getClass();
        autoCloseable.getClass();
        ym1 ym1Var = this.impl;
        if (ym1Var != null) {
            if (ym1Var.d) {
                ym1.a(autoCloseable);
                return;
            }
            synchronized (ym1Var.a) {
                autoCloseable2 = (AutoCloseable) ym1Var.b.put(str, autoCloseable);
            }
            ym1.a(autoCloseable2);
        }
    }

    public final void clear$lifecycle_viewmodel() {
        ym1 ym1Var = this.impl;
        if (ym1Var != null && !ym1Var.d) {
            ym1Var.d = true;
            synchronized (ym1Var.a) {
                try {
                    Iterator it = ym1Var.b.values().iterator();
                    while (it.hasNext()) {
                        ym1.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = ym1Var.c.iterator();
                    while (it2.hasNext()) {
                        ym1.a((AutoCloseable) it2.next());
                    }
                    ym1Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        T t;
        str.getClass();
        ym1 ym1Var = this.impl;
        if (ym1Var == null) {
            return null;
        }
        synchronized (ym1Var.a) {
            t = (T) ym1Var.b.get(str);
        }
        return t;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        ym1 ym1Var = this.impl;
        if (ym1Var != null) {
            if (ym1Var.d) {
                ym1.a(autoCloseable);
                return;
            }
            synchronized (ym1Var.a) {
                ym1Var.c.add(autoCloseable);
            }
        }
    }

    public void addCloseable(Closeable closeable) {
        closeable.getClass();
        ym1 ym1Var = this.impl;
        if (ym1Var != null) {
            if (ym1Var.d) {
                ym1.a(closeable);
                return;
            }
            synchronized (ym1Var.a) {
                ym1Var.c.add(closeable);
            }
        }
    }
}
