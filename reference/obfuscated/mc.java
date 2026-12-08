package defpackage;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mc extends k {
    public final Thread s;
    public final oz t;

    public mc(jo joVar, Thread thread, oz ozVar) {
        super(joVar, true);
        this.s = thread;
        this.t = ozVar;
    }

    @Override // defpackage.pg0
    public final void n(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.s;
        if (ef0.J(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
