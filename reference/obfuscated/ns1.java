package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ns1 extends js1 {
    public static final Pattern s = Pattern.compile("[A-Za-z][A-Za-z0-9~/._+-]+");
    public final String q;
    public final transient ps1 r;

    public ns1(String str, ps1 ps1Var) {
        this.q = str;
        this.r = ps1Var;
    }

    @Override // defpackage.js1
    public final String getId() {
        return this.q;
    }

    @Override // defpackage.js1
    public final ps1 h() {
        ps1 ps1Var = this.r;
        return ps1Var != null ? ps1Var : zi1.a(this.q);
    }
}
