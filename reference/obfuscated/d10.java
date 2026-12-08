package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d10 {
    public static final /* synthetic */ int c = 0;
    public final r91 a = r91.f();
    public boolean b;

    static {
        new d10(0);
    }

    public d10(int i) {
        a();
        a();
    }

    public static void b(aj ajVar, rq1 rq1Var, int i, Object obj) {
        if (rq1Var == rq1.s) {
            ajVar.B(i, 3);
            ((f0) obj).b(ajVar);
            ajVar.B(i, 4);
        }
        ajVar.B(i, rq1Var.q);
        switch (rq1Var.ordinal()) {
            case 0:
                ajVar.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                ajVar.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                ajVar.F(((Long) obj).longValue());
                break;
            case 3:
                ajVar.F(((Long) obj).longValue());
                break;
            case 4:
                ajVar.w(((Integer) obj).intValue());
                break;
            case 5:
                ajVar.u(((Long) obj).longValue());
                break;
            case 6:
                ajVar.s(((Integer) obj).intValue());
                break;
            case 7:
                ajVar.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof wd)) {
                    ajVar.A((String) obj);
                    break;
                } else {
                    ajVar.q((wd) obj);
                    break;
                }
            case 9:
                ((f0) obj).b(ajVar);
                break;
            case 10:
                f0 f0Var = (f0) obj;
                ajVar.D(((y90) f0Var).a(null));
                f0Var.b(ajVar);
                break;
            case 11:
                if (!(obj instanceof wd)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    ajVar.D(length);
                    ajVar.n(bArr, 0, length);
                    break;
                } else {
                    ajVar.q((wd) obj);
                    break;
                }
            case 12:
                ajVar.D(((Integer) obj).intValue());
                break;
            case 13:
                ajVar.w(((Integer) obj).intValue());
                break;
            case 14:
                ajVar.s(((Integer) obj).intValue());
                break;
            case 15:
                ajVar.u(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                ajVar.D((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                ajVar.F((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        r91 r91Var = this.a;
        int size = r91Var.p.size();
        for (int i = 0; i < size; i++) {
            Map.Entry c2 = r91Var.c(i);
            if (c2.getValue() instanceof y90) {
                y90 y90Var = (y90) c2.getValue();
                y90Var.getClass();
                az0 az0Var = az0.c;
                az0Var.getClass();
                az0Var.a(y90Var.getClass()).b(y90Var);
                y90Var.h();
            }
        }
        if (!r91Var.r) {
            if (r91Var.p.size() > 0) {
                r91Var.c(0).getKey().getClass();
                te0.y();
                return;
            } else {
                Iterator it = r91Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    te0.y();
                    return;
                }
            }
        }
        if (!r91Var.r) {
            r91Var.q = r91Var.q.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(r91Var.q);
            r91Var.t = r91Var.t.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(r91Var.t);
            r91Var.r = true;
        }
        this.b = true;
    }

    public final Object clone() {
        d10 d10Var = new d10();
        r91 r91Var = this.a;
        if (r91Var.p.size() > 0) {
            Map.Entry c2 = r91Var.c(0);
            if (c2.getKey() != null) {
                te0.y();
                return null;
            }
            c2.getValue();
            throw null;
        }
        Iterator it = r91Var.d().iterator();
        if (!it.hasNext()) {
            return d10Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            te0.y();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d10) {
            return this.a.equals(((d10) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public d10() {
    }
}
