package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class m01 extends i31 {
    public final String p;
    public final long q;
    public final d01 r;

    public m01(String str, long j, d01 d01Var) {
        this.p = str;
        this.q = j;
        this.r = d01Var;
    }

    @Override // defpackage.i31
    public final long i() {
        return this.q;
    }

    @Override // defpackage.i31
    public final dp0 j() {
        String str = this.p;
        if (str != null) {
            Pattern pattern = dp0.c;
            try {
                return zu0.S(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.i31
    public final nd k() {
        return this.r;
    }
}
