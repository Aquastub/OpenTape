package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.Uninterruptibles;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gl0 implements Runnable {
    public final /* synthetic */ int p = 1;
    public final ListenableFuture q;
    public final tf r;

    public gl0(tf tfVar, ListenableFuture listenableFuture) {
        this.r = tfVar;
        this.q = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        tf tfVar = this.r;
        ListenableFuture listenableFuture = this.q;
        switch (i) {
            case 0:
                try {
                    tfVar.resumeWith(listenableFuture.get());
                    break;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        cause = th;
                    }
                    if (th instanceof CancellationException) {
                        tfVar.c(cause);
                        return;
                    } else {
                        tfVar.resumeWith(new l31(cause));
                        return;
                    }
                }
            default:
                if (listenableFuture.isCancelled()) {
                    tfVar.c(null);
                    break;
                } else {
                    try {
                        tfVar.resumeWith(Uninterruptibles.a(listenableFuture));
                        break;
                    } catch (ExecutionException e) {
                        Throwable cause2 = e.getCause();
                        cause2.getClass();
                        tfVar.resumeWith(new l31(cause2));
                    }
                }
        }
    }

    public gl0(f81 f81Var, tf tfVar) {
        this.q = f81Var;
        this.r = tfVar;
    }
}
