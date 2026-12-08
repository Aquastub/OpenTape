package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ex implements vi0 {
    public static final ex a = new ex();
    public static final tx0 b = new tx0("kotlin.time.Duration", sx0.A);

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        int i = cx.s;
        String z = zsVar.z();
        z.getClass();
        try {
            return new cx(us1.f(z));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ev.p("Invalid ISO duration string format: '", z, "'."), e);
        }
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        long j = ((cx) obj).p;
        int i = cx.s;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long o = j < 0 ? cx.o(j) : j;
        long m = cx.m(o, fx.HOURS);
        boolean z = false;
        int m2 = cx.j(o) ? 0 : (int) (cx.m(o, fx.MINUTES) % 60);
        int m3 = cx.j(o) ? 0 : (int) (cx.m(o, fx.SECONDS) % 60);
        int i2 = cx.i(o);
        if (cx.j(j)) {
            m = 9999999999999L;
        }
        boolean z2 = m != 0;
        boolean z3 = (m3 == 0 && i2 == 0) ? false : true;
        if (m2 != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(m);
            sb.append('H');
        }
        if (z) {
            sb.append(m2);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            cx.e(sb, m3, i2, 9, "S", true);
        }
        bzVar.D(sb.toString());
    }
}
