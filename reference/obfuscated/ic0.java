package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ic0 extends fe1 {
    public final /* synthetic */ jc0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic0(String str, jc0 jc0Var, int i, long j) {
        super(str, true);
        this.e = jc0Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.fe1
    public final long a() {
        jc0 jc0Var = this.e;
        try {
            jc0Var.L.w(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            jc0Var.g(2, 2, e);
            return -1L;
        }
    }
}
