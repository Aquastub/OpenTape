package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hs implements bs {
    public final String p;

    public hs(String str) {
        this.p = str;
    }

    @Override // defpackage.bs
    public final int d(ms msVar, CharSequence charSequence, int i) {
        if (i > charSequence.length() || i < 0) {
            throw new IndexOutOfBoundsException();
        }
        String str = this.p;
        return !msVar.f(charSequence, i, str, 0, str.length()) ? ~i : str.length() + i;
    }

    @Override // defpackage.bs
    public final boolean e(j8 j8Var, StringBuilder sb) {
        sb.append(this.p);
        return true;
    }

    public final String toString() {
        return ev.p("'", this.p.replace("'", "''"), "'");
    }
}
