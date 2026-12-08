package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class sm {
    public final lr1 a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public sm(Context context, lr1 lr1Var) {
        this.a = lr1Var;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                this.a.d.execute(new p4(7, fj.Z0(this.d), this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
