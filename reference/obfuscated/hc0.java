package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hc0 extends fe1 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hc0(String str, int i, Object obj) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.fe1
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                jc0 jc0Var = (jc0) this.f;
                jc0Var.getClass();
                try {
                    jc0Var.L.p(2, 0, false);
                } catch (IOException e) {
                    jc0Var.g(2, 2, e);
                }
                return -1L;
            case 1:
                ux uxVar = (ux) this.f;
                long nanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) uxVar.d).iterator();
                long j = Long.MIN_VALUE;
                k01 k01Var = null;
                int i2 = 0;
                while (it.hasNext()) {
                    k01 k01Var2 = (k01) it.next();
                    k01Var2.getClass();
                    synchronized (k01Var2) {
                        if (uxVar.b(k01Var2, nanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = nanoTime - k01Var2.q;
                            if (j2 > j) {
                                k01Var = k01Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = uxVar.a;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                k01Var.getClass();
                synchronized (k01Var) {
                    if (!k01Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (k01Var.q + j != nanoTime) {
                        return 0L;
                    }
                    k01Var.j = true;
                    ((ConcurrentLinkedQueue) uxVar.d).remove(k01Var);
                    Socket socket = k01Var.d;
                    socket.getClass();
                    cl1.e(socket);
                    if (!((ConcurrentLinkedQueue) uxVar.d).isEmpty()) {
                        return 0L;
                    }
                    ((je1) uxVar.b).a();
                    return 0L;
                }
            default:
                ((d80) this.f).invoke();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc0(ux uxVar, String str) {
        super(str, true);
        this.e = 1;
        this.f = uxVar;
    }
}
