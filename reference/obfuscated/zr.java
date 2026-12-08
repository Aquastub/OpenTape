package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zr implements bs {
    public final char p;

    public zr(char c) {
        this.p = c;
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        if (i == charSequence.length()) {
            return ~i;
        }
        return !msVar.a(this.p, charSequence.charAt(i)) ? ~i : i + 1;
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        sb.append(this.p);
        return true;
    }

    public final String toString() {
        char c = this.p;
        if (c == '\'') {
            return "''";
        }
        return "'" + c + "'";
    }
}
