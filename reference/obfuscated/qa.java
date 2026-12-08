package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qa extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        ta d;
        while (true) {
            try {
                reentrantLock = ta.h;
                reentrantLock.lock();
                try {
                    d = kr1.d();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (d == ta.l) {
                ta.l = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (d != null) {
                    d.j();
                }
            }
        }
    }
}
