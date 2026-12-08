package defpackage;

import android.os.Process;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t21 extends Thread {
    public final int p;

    public t21(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.p = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.p);
        super.run();
    }
}
