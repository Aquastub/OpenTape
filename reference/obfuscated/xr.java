package defpackage;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xr {
    public static final xr f;
    public static final xr g;
    public static final xr h;
    public final as a;
    public final Locale b;
    public final ys c;
    public final z21 d;
    public final ai e;

    static {
        ks ksVar = new ks();
        vh vhVar = vh.YEAR;
        ksVar.h(vhVar, 4, 10, 5);
        ksVar.c('-');
        vh vhVar2 = vh.MONTH_OF_YEAR;
        ksVar.g(vhVar2, 2);
        ksVar.c('-');
        vh vhVar3 = vh.DAY_OF_MONTH;
        ksVar.g(vhVar3, 2);
        z21 z21Var = z21.p;
        xr l = ksVar.l(z21Var);
        nf0 nf0Var = nf0.p;
        xr c = l.c();
        f = c;
        ks ksVar2 = new ks();
        gs gsVar = gs.q;
        ksVar2.b(gsVar);
        ksVar2.a(c);
        fs fsVar = fs.s;
        ksVar2.b(fsVar);
        ksVar2.l(z21Var).c();
        ks ksVar3 = new ks();
        ksVar3.b(gsVar);
        ksVar3.a(c);
        ksVar3.j();
        ksVar3.b(fsVar);
        ksVar3.l(z21Var).c();
        ks ksVar4 = new ks();
        vh vhVar4 = vh.HOUR_OF_DAY;
        ksVar4.g(vhVar4, 2);
        ksVar4.c(':');
        vh vhVar5 = vh.MINUTE_OF_HOUR;
        ksVar4.g(vhVar5, 2);
        ksVar4.j();
        ksVar4.c(':');
        vh vhVar6 = vh.SECOND_OF_MINUTE;
        ksVar4.g(vhVar6, 2);
        ksVar4.j();
        ksVar4.b(new cs(vh.NANO_OF_SECOND));
        xr l2 = ksVar4.l(z21Var);
        ks ksVar5 = new ks();
        ksVar5.b(gsVar);
        ksVar5.a(l2);
        ksVar5.b(fsVar);
        ksVar5.l(z21Var);
        ks ksVar6 = new ks();
        ksVar6.b(gsVar);
        ksVar6.a(l2);
        ksVar6.j();
        ksVar6.b(fsVar);
        ksVar6.l(z21Var);
        ks ksVar7 = new ks();
        ksVar7.b(gsVar);
        ksVar7.a(c);
        ksVar7.c('T');
        ksVar7.a(l2);
        xr c2 = ksVar7.l(z21Var).c();
        ks ksVar8 = new ks();
        ksVar8.b(gsVar);
        ksVar8.a(c2);
        ksVar8.b(fsVar);
        xr c3 = ksVar8.l(z21Var).c();
        g = c3;
        ks ksVar9 = new ks();
        ksVar9.a(c3);
        ksVar9.j();
        ksVar9.c('[');
        gs gsVar2 = gs.p;
        ksVar9.b(gsVar2);
        int i = 1;
        ksVar9.b(new ds(i));
        ksVar9.c(']');
        ksVar9.l(z21Var).c();
        ks ksVar10 = new ks();
        ksVar10.a(c2);
        ksVar10.j();
        ksVar10.b(fsVar);
        ksVar10.j();
        ksVar10.c('[');
        ksVar10.b(gsVar2);
        ksVar10.b(new ds(i));
        ksVar10.c(']');
        ksVar10.l(z21Var).c();
        ks ksVar11 = new ks();
        ksVar11.b(gsVar);
        ksVar11.h(vhVar, 4, 10, 5);
        ksVar11.c('-');
        ksVar11.g(vh.DAY_OF_YEAR, 3);
        ksVar11.j();
        ksVar11.b(fsVar);
        ksVar11.l(z21Var).c();
        ks ksVar12 = new ks();
        ksVar12.b(gsVar);
        int i2 = uf0.a;
        ksVar12.h(sf0.s, 4, 10, 5);
        ksVar12.d("-W");
        ksVar12.g(sf0.r, 2);
        ksVar12.c('-');
        vh vhVar7 = vh.DAY_OF_WEEK;
        ksVar12.g(vhVar7, 1);
        ksVar12.j();
        ksVar12.b(fsVar);
        ksVar12.l(z21Var).c();
        ks ksVar13 = new ks();
        ksVar13.b(gsVar);
        ksVar13.b(new ds(0));
        h = ksVar13.l(z21Var);
        ks ksVar14 = new ks();
        ksVar14.b(gsVar);
        ksVar14.g(vhVar, 4);
        ksVar14.g(vhVar2, 2);
        ksVar14.g(vhVar3, 2);
        ksVar14.j();
        ksVar14.b(new fs("Z", "+HHMMss"));
        ksVar14.l(z21Var).c();
        HashMap hashMap = new HashMap();
        hashMap.put(1L, "Mon");
        hashMap.put(2L, "Tue");
        hashMap.put(3L, "Wed");
        hashMap.put(4L, "Thu");
        hashMap.put(5L, "Fri");
        hashMap.put(6L, "Sat");
        hashMap.put(7L, "Sun");
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1L, "Jan");
        hashMap2.put(2L, "Feb");
        hashMap2.put(3L, "Mar");
        hashMap2.put(4L, "Apr");
        hashMap2.put(5L, "May");
        hashMap2.put(6L, "Jun");
        hashMap2.put(7L, "Jul");
        hashMap2.put(8L, "Aug");
        hashMap2.put(9L, "Sep");
        hashMap2.put(10L, "Oct");
        hashMap2.put(11L, "Nov");
        hashMap2.put(12L, "Dec");
        ks ksVar15 = new ks();
        ksVar15.b(gsVar);
        ksVar15.b(gs.r);
        ksVar15.j();
        ksVar15.e(vhVar7, hashMap);
        ksVar15.d(", ");
        ksVar15.i();
        ksVar15.h(vhVar3, 1, 2, 4);
        ksVar15.c(' ');
        ksVar15.e(vhVar2, hashMap2);
        ksVar15.c(' ');
        ksVar15.g(vhVar, 4);
        ksVar15.c(' ');
        ksVar15.g(vhVar4, 2);
        ksVar15.c(':');
        ksVar15.g(vhVar5, 2);
        ksVar15.j();
        ksVar15.c(':');
        ksVar15.g(vhVar6, 2);
        ksVar15.i();
        ksVar15.c(' ');
        ksVar15.b(new fs("GMT", "+HHMM"));
        ksVar15.l(z21.q).c();
    }

    public xr(as asVar, Locale locale, ys ysVar, z21 z21Var, ai aiVar) {
        us1.Q(asVar, "printerParser");
        this.a = asVar;
        us1.Q(locale, "locale");
        this.b = locale;
        us1.Q(ysVar, "decimalStyle");
        this.c = ysVar;
        us1.Q(z21Var, "resolverStyle");
        this.d = z21Var;
        this.e = aiVar;
    }

    public final Object a(CharSequence charSequence, we1 we1Var) {
        String charSequence2;
        us1.Q(charSequence, "text");
        us1.Q(we1Var, HandleInvocationsFromAdViewer.KEY_AD_TYPE);
        try {
            vr b = b(charSequence);
            b.B0(this.d);
            return we1Var.e(b);
        } catch (ns e) {
            throw e;
        } catch (RuntimeException e2) {
            if (charSequence.length() > 64) {
                charSequence2 = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                charSequence2 = charSequence.toString();
            }
            StringBuilder v = fo.v("Text '", charSequence2, "' could not be parsed: ");
            v.append(e2.getMessage());
            throw new ns(v.toString(), charSequence, e2);
        }
    }

    public final vr b(CharSequence charSequence) {
        ls b;
        String charSequence2;
        ParsePosition parsePosition = new ParsePosition(0);
        us1.Q(charSequence, "text");
        ms msVar = new ms(this);
        int d = this.a.d(msVar, charSequence, parsePosition.getIndex());
        if (d < 0) {
            parsePosition.setErrorIndex(~d);
            b = null;
        } else {
            parsePosition.setIndex(d);
            b = msVar.b();
        }
        if (b != null && parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
            vr vrVar = new vr();
            vrVar.w.putAll(b.x);
            ms msVar2 = b.A;
            msVar2.b().getClass();
            ai aiVar = (ai) msVar2.e;
            if (aiVar == null) {
                aiVar = nf0.p;
            }
            vrVar.x = aiVar;
            js1 js1Var = b.w;
            if (js1Var != null) {
                vrVar.y = js1Var;
            } else {
                vrVar.y = null;
            }
            vrVar.B = b.z;
            return vrVar;
        }
        if (charSequence.length() > 64) {
            charSequence2 = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            charSequence2 = charSequence.toString();
        }
        if (parsePosition.getErrorIndex() >= 0) {
            StringBuilder v = fo.v("Text '", charSequence2, "' could not be parsed at index ");
            v.append(parsePosition.getErrorIndex());
            String sb = v.toString();
            parsePosition.getErrorIndex();
            throw new ns(charSequence, sb);
        }
        StringBuilder v2 = fo.v("Text '", charSequence2, "' could not be parsed, unparsed text found at index ");
        v2.append(parsePosition.getIndex());
        String sb2 = v2.toString();
        parsePosition.getIndex();
        throw new ns(charSequence, sb2);
    }

    public final xr c() {
        nf0 nf0Var = nf0.p;
        ai aiVar = this.e;
        if (aiVar == null ? false : aiVar.equals(nf0Var)) {
            return this;
        }
        return new xr(this.a, this.b, this.c, this.d, nf0Var);
    }

    public final String toString() {
        String asVar = this.a.toString();
        return asVar.startsWith("[") ? asVar : asVar.substring(1, asVar.length() - 1);
    }
}
