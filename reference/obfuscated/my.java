package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class my implements ly {
    public final /* synthetic */ int p;
    public String q;

    public /* synthetic */ my(String str, int i) {
        this.p = i;
        this.q = str;
    }

    @Override // defpackage.ly
    public boolean f(CharSequence charSequence, int i, int i2, wi1 wi1Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.q)) {
            return true;
        }
        wi1Var.c = (wi1Var.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.p) {
            case 2:
                return ev.r(new StringBuilder("<"), this.q, '>');
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ly
    public Object c() {
        return this;
    }
}
