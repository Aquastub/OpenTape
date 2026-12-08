package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class y70 implements wc1 {
    public final Context p;
    public final String q;
    public final mh r;
    public final boolean s;
    public final boolean t;
    public final jd1 u;
    public boolean v;

    public y70(Context context, String str, mh mhVar, boolean z, boolean z2) {
        context.getClass();
        mhVar.getClass();
        this.p = context;
        this.q = str;
        this.r = mhVar;
        this.s = z;
        this.t = z2;
        this.u = new jd1(new i10(this, 1));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        jd1 jd1Var = this.u;
        if (jd1Var.a()) {
            ((x70) jd1Var.getValue()).close();
        }
    }

    public final uc1 g() {
        return ((x70) this.u.getValue()).g(true);
    }
}
