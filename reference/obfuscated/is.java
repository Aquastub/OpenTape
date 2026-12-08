package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class is implements bs {
    public final ve1 p;
    public final yr q;
    public volatile es r;

    public is(ve1 ve1Var, yr yrVar) {
        this.p = ve1Var;
        this.q = yrVar;
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        ms msVar2;
        CharSequence charSequence2;
        int i2;
        int length = charSequence.length();
        if (i < 0 || i > length) {
            throw new IndexOutOfBoundsException();
        }
        List list = (List) ((HashMap) this.q.a.r).get(msVar.c ? ef1.p : null);
        Iterator it = list != null ? list.iterator() : null;
        if (it != null) {
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                ms msVar3 = msVar;
                CharSequence charSequence3 = charSequence;
                int i3 = i;
                if (msVar3.f(str, 0, charSequence3, i3, str.length())) {
                    return msVar3.e(this.p, ((Long) entry.getValue()).longValue(), i3, str.length() + i3);
                }
                msVar = msVar3;
                charSequence = charSequence3;
                i = i3;
            }
            msVar2 = msVar;
            charSequence2 = charSequence;
            i2 = i;
            if (msVar2.c) {
                return ~i2;
            }
        } else {
            msVar2 = msVar;
            charSequence2 = charSequence;
            i2 = i;
        }
        if (this.r == null) {
            this.r = new es(this.p, 1, 19, 1);
        }
        return this.r.d(msVar2, charSequence2, i2);
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        Long d = j8Var.d(this.p);
        if (d == null) {
            return false;
        }
        Map map = (Map) ((Map) this.q.a.q).get(ef1.p);
        String str = map != null ? (String) map.get(d) : null;
        if (str != null) {
            sb.append(str);
            return true;
        }
        if (this.r == null) {
            this.r = new es(this.p, 1, 19, 1);
        }
        return this.r.e(j8Var, sb);
    }

    public final String toString() {
        return "Text(" + this.p + ")";
    }
}
