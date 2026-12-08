package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d71 implements Executor {
    public final /* synthetic */ int p;
    public final Executor q;
    public final ArrayDeque r;
    public Runnable s;
    public final Object t;

    public d71(Executor executor, int i) {
        this.p = i;
        switch (i) {
            case 1:
                executor.getClass();
                this.q = executor;
                this.r = new ArrayDeque();
                this.t = new Object();
                break;
            default:
                this.q = executor;
                this.r = new ArrayDeque();
                this.t = new Object();
                break;
        }
    }

    public final void a() {
        switch (this.p) {
            case 0:
                Runnable runnable = (Runnable) this.r.poll();
                this.s = runnable;
                if (runnable != null) {
                    this.q.execute(runnable);
                    return;
                }
                return;
            case 1:
                synchronized (this.t) {
                    Object poll = this.r.poll();
                    Runnable runnable2 = (Runnable) poll;
                    this.s = runnable2;
                    if (poll != null) {
                        this.q.execute(runnable2);
                    }
                }
                return;
            default:
                synchronized (this.t) {
                    try {
                        Runnable runnable3 = (Runnable) this.r.poll();
                        this.s = runnable3;
                        if (runnable3 != null) {
                            ((tv) this.q).execute(runnable3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.p) {
            case 0:
                synchronized (this.t) {
                    try {
                        this.r.add(new k2(12, (Object) this, (Object) runnable, false));
                        if (this.s == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                runnable.getClass();
                synchronized (this.t) {
                    this.r.offer(new p4(runnable, this));
                    if (this.s == null) {
                        a();
                    }
                }
                return;
            default:
                synchronized (this.t) {
                    try {
                        this.r.add(new p4(2, this, runnable));
                        if (this.s == null) {
                            a();
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public d71(tv tvVar) {
        this.p = 2;
        this.t = new Object();
        this.r = new ArrayDeque();
        this.q = tvVar;
    }
}
