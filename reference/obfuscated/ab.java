package defpackage;

import android.database.Cursor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ab implements Runnable {
    public final /* synthetic */ int p;
    public final Object q;

    public ab(ct1 ct1Var) {
        this.p = 18;
        this.q = ct1Var.f;
    }

    public d81 a() {
        lf0 lf0Var = (lf0) this.q;
        d81 d81Var = new d81();
        Cursor query$default = v31.query$default(lf0Var.a, new n8(24, "SELECT * FROM room_table_modification_log WHERE invalidated = 1;", (Object) null), null, 2, null);
        while (query$default.moveToNext()) {
            try {
                d81Var.add(Integer.valueOf(query$default.getInt(0)));
            } finally {
            }
        }
        query$default.close();
        d81 h = oi1.h(d81Var);
        if (h.p.isEmpty()) {
            return h;
        }
        if (((lf0) this.q).g == null) {
            t0.o("Required value was null.");
            return null;
        }
        zc1 zc1Var = ((lf0) this.q).g;
        if (zc1Var != null) {
            zc1Var.v();
            return h;
        }
        t0.k("Required value was null.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab.run():void");
    }

    public /* synthetic */ ab(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }
}
