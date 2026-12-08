package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class me implements ListenableFuture {
    public final WeakReference p;
    public final le q = new le(this);

    public me(je jeVar) {
        this.p = new WeakReference(jeVar);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c0(Runnable runnable, Executor executor) {
        this.q.c0(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        je jeVar = (je) this.p.get();
        boolean cancel = this.q.cancel(z);
        if (cancel && jeVar != null) {
            jeVar.a = null;
            jeVar.b = null;
            jeVar.c.m(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.q.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.q.p instanceof k0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.q.isDone();
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.q.get(j, timeUnit);
    }
}
