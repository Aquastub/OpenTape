package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ms {
    public final /* synthetic */ int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Comparable e;
    public final Object f;

    public ms(ms msVar) {
        this.a = 0;
        this.b = true;
        this.c = true;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.d = (ys) msVar.d;
        this.e = (ai) msVar.e;
        this.b = msVar.b;
        this.c = msVar.c;
        arrayList.add(new ls(this));
    }

    public boolean a(char c, char c2) {
        return this.b ? c == c2 : c == c2 || Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }

    public ls b() {
        return (ls) fo.g(1, (ArrayList) this.f);
    }

    public Long c(ve1 ve1Var) {
        return (Long) b().x.get(ve1Var);
    }

    public void d(js1 js1Var) {
        us1.Q(js1Var, "zone");
        b().w = js1Var;
    }

    public int e(ve1 ve1Var, long j, int i, int i2) {
        us1.Q(ve1Var, "field");
        Long l = (Long) b().x.put(ve1Var, Long.valueOf(j));
        return (l == null || l.longValue() == j) ? i2 : ~i;
    }

    public boolean f(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        if (i + i3 <= charSequence.length() && i2 + i3 <= charSequence2.length()) {
            if (this.b) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (charSequence.charAt(i + i4) == charSequence2.charAt(i2 + i4)) {
                    }
                }
                return true;
            }
            for (int i5 = 0; i5 < i3; i5++) {
                char charAt = charSequence.charAt(i + i5);
                char charAt2 = charSequence2.charAt(i2 + i5);
                if (charAt == charAt2 || Character.toUpperCase(charAt) == Character.toUpperCase(charAt2) || Character.toLowerCase(charAt) == Character.toLowerCase(charAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return b().toString();
            default:
                return super.toString();
        }
    }

    public ms(xr xrVar) {
        this.a = 0;
        this.b = true;
        this.c = true;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.d = xrVar.c;
        this.e = xrVar.e;
        arrayList.add(new ls(this));
    }

    public ms(String str, boolean z, String str2, String str3, boolean z2) {
        this.a = 1;
        this.d = str;
        this.b = z;
        this.e = str2;
        this.f = str3;
        this.c = z2;
    }

    public ms(Context context, String str, mh mhVar, boolean z, boolean z2) {
        this.a = 2;
        context.getClass();
        mhVar.getClass();
        this.d = context;
        this.e = str;
        this.f = mhVar;
        this.b = z;
        this.c = z2;
    }
}
