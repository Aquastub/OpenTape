package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class as1 {
    public static final String e = cm0.i("WorkTimer");
    public final io1 a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final Object d = new Object();

    public as1(io1 io1Var) {
        this.a = io1Var;
    }

    public final void a(cr1 cr1Var) {
        synchronized (this.d) {
            try {
                if (((zr1) this.b.remove(cr1Var)) != null) {
                    cm0.e().a(e, "Stopping timer for " + cr1Var);
                    this.c.remove(cr1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
