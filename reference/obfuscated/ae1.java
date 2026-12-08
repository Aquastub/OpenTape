package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ae1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final int f;
    public final int g;

    public ae1(int i, int i2, String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        this.g = nb1.s0(upperCase, "INT", false) ? 3 : (nb1.s0(upperCase, "CHAR", false) || nb1.s0(upperCase, "CLOB", false) || nb1.s0(upperCase, "TEXT", false)) ? 2 : nb1.s0(upperCase, "BLOB", false) ? 5 : (nb1.s0(upperCase, "REAL", false) || nb1.s0(upperCase, "FLOA", false) || nb1.s0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof ae1)) {
                return false;
            }
            ae1 ae1Var = (ae1) obj;
            String str = ae1Var.e;
            int i = ae1Var.f;
            if (this.d != ae1Var.d || !this.a.equals(ae1Var.a) || this.c != ae1Var.c) {
                return false;
            }
            String str2 = this.e;
            int i2 = this.f;
            if (i2 == 1 && i == 2 && str2 != null && !zu0.J(str2, str)) {
                return false;
            }
            if (i2 == 2 && i == 1 && str != null && !zu0.J(str, str2)) {
                return false;
            }
            if (i2 != 0 && i2 == i) {
                if (str2 != null) {
                    if (!zu0.J(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.g != ae1Var.g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.a);
        sb.append("', type='");
        sb.append(this.b);
        sb.append("', affinity='");
        sb.append(this.g);
        sb.append("', notNull=");
        sb.append(this.c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.d);
        sb.append(", defaultValue='");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        return fo.s(sb, str, "'}");
    }
}
