package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ks {
    public static final po f = new po(2);
    public static final bi g;
    public ks a;
    public final ks b;
    public final ArrayList c;
    public final boolean d;
    public int e;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put('G', vh.ERA);
        hashMap.put('y', vh.YEAR_OF_ERA);
        hashMap.put('u', vh.YEAR);
        int i = uf0.a;
        pf0 pf0Var = sf0.q;
        hashMap.put('Q', pf0Var);
        hashMap.put('q', pf0Var);
        vh vhVar = vh.MONTH_OF_YEAR;
        hashMap.put('M', vhVar);
        hashMap.put('L', vhVar);
        hashMap.put('D', vh.DAY_OF_YEAR);
        hashMap.put('d', vh.DAY_OF_MONTH);
        hashMap.put('F', vh.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        vh vhVar2 = vh.DAY_OF_WEEK;
        hashMap.put('E', vhVar2);
        hashMap.put('c', vhVar2);
        hashMap.put('e', vhVar2);
        hashMap.put('a', vh.AMPM_OF_DAY);
        hashMap.put('H', vh.HOUR_OF_DAY);
        hashMap.put('k', vh.CLOCK_HOUR_OF_DAY);
        hashMap.put('K', vh.HOUR_OF_AMPM);
        hashMap.put('h', vh.CLOCK_HOUR_OF_AMPM);
        hashMap.put('m', vh.MINUTE_OF_HOUR);
        hashMap.put('s', vh.SECOND_OF_MINUTE);
        vh vhVar3 = vh.NANO_OF_SECOND;
        hashMap.put('S', vhVar3);
        hashMap.put('A', vh.MILLI_OF_DAY);
        hashMap.put('n', vhVar3);
        hashMap.put('N', vh.NANO_OF_DAY);
        g = new bi(2);
    }

    public ks() {
        this.a = this;
        this.c = new ArrayList();
        this.e = -1;
        this.b = null;
        this.d = false;
    }

    public final void a(xr xrVar) {
        us1.Q(xrVar, "formatter");
        as asVar = xrVar.a;
        if (asVar.q) {
            asVar = new as(asVar.p, false);
        }
        b(asVar);
    }

    public final int b(bs bsVar) {
        us1.Q(bsVar, "pp");
        ks ksVar = this.a;
        ksVar.getClass();
        ksVar.c.add(bsVar);
        this.a.e = -1;
        return r1.c.size() - 1;
    }

    public final void c(char c) {
        b(new zr(c));
    }

    public final void d(String str) {
        if (str.length() > 0) {
            if (str.length() == 1) {
                b(new zr(str.charAt(0)));
            } else {
                b(new hs(str));
            }
        }
    }

    public final void e(ve1 ve1Var, HashMap hashMap) {
        us1.Q(ve1Var, "field");
        b(new is(ve1Var, new yr(new n8(Collections.singletonMap(ef1.p, new LinkedHashMap(hashMap))))));
    }

    public final void f(es esVar) {
        int i;
        ks ksVar = this.a;
        int i2 = ksVar.e;
        if (i2 < 0 || !(ksVar.c.get(i2) instanceof es)) {
            this.a.e = b(esVar);
            return;
        }
        ks ksVar2 = this.a;
        int i3 = ksVar2.e;
        es esVar2 = (es) ksVar2.c.get(i3);
        int i4 = esVar.q;
        int i5 = esVar.r;
        if (i4 == i5 && (i = esVar.s) == 4) {
            esVar2 = new es(esVar2.p, esVar2.q, esVar2.r, esVar2.s, esVar2.t + i5);
            if (esVar.t != -1) {
                esVar = new es(esVar.p, i4, i5, i, -1);
            }
            b(esVar);
            this.a.e = i3;
        } else {
            if (esVar2.t != -1) {
                esVar2 = new es(esVar2.p, esVar2.q, esVar2.r, esVar2.s, -1);
            }
            this.a.e = b(esVar);
        }
        this.a.c.set(i3, esVar2);
    }

    public final void g(ve1 ve1Var, int i) {
        us1.Q(ve1Var, "field");
        if (i < 1 || i > 19) {
            t0.k(ev.m(i, "The width must be from 1 to 19 inclusive but was "));
        } else {
            f(new es(ve1Var, i, i, 4));
        }
    }

    public final void h(ve1 ve1Var, int i, int i2, int i3) {
        if (i == i2 && i3 == 4) {
            g(ve1Var, i2);
            return;
        }
        us1.Q(ve1Var, "field");
        if (i3 == 0) {
            al1.g(ev.o("signStyle", " must not be null"));
        }
        if (i < 1 || i > 19) {
            t0.k(ev.m(i, "The minimum width must be from 1 to 19 inclusive but was "));
            return;
        }
        if (i2 < 1 || i2 > 19) {
            t0.k(ev.m(i2, "The maximum width must be from 1 to 19 inclusive but was "));
        } else if (i2 >= i) {
            f(new es(ve1Var, i, i2, i3));
        } else {
            t0.k(fo.j("The maximum width must exceed or equal the minimum width but ", i2, i, " < "));
        }
    }

    public final void i() {
        ks ksVar = this.a;
        if (ksVar.b == null) {
            t0.o("Cannot call optionalEnd() as there was no previous call to optionalStart()");
            return;
        }
        int size = ksVar.c.size();
        ks ksVar2 = this.a;
        if (size <= 0) {
            this.a = ksVar2.b;
            return;
        }
        as asVar = new as(ksVar2.c, ksVar2.d);
        this.a = this.a.b;
        b(asVar);
    }

    public final void j() {
        ks ksVar = this.a;
        ksVar.e = -1;
        this.a = new ks(ksVar);
    }

    public final xr k() {
        Locale locale = Locale.getDefault();
        us1.Q(locale, "locale");
        while (this.a.b != null) {
            i();
        }
        return new xr(new as(this.c, false), locale, ys.a, z21.q, null);
    }

    public final xr l(z21 z21Var) {
        xr k = k();
        z21 z21Var2 = k.d;
        return z21Var2 == null ? false : z21Var2.equals(z21Var) ? k : new xr(k.a, k.b, k.c, z21Var, k.e);
    }

    public ks(ks ksVar) {
        this.a = this;
        this.c = new ArrayList();
        this.e = -1;
        this.b = ksVar;
        this.d = true;
    }
}
