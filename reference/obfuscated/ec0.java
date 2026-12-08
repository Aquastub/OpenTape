package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ec0 implements d80 {
    public final mc0 p;
    public final /* synthetic */ jc0 q;

    public ec0(jc0 jc0Var, mc0 mc0Var) {
        this.q = jc0Var;
        this.p = mc0Var;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        jc0 jc0Var = this.q;
        mc0 mc0Var = this.p;
        try {
        } catch (IOException e) {
            jc0Var.g(2, 2, e);
        } catch (Throwable th) {
            jc0Var.g(3, 3, null);
            cl1.d(mc0Var);
            throw th;
        }
        if (!mc0Var.g(true, this)) {
            throw new IOException("Required SETTINGS preface not received");
        }
        while (mc0Var.g(false, this)) {
        }
        jc0Var.g(1, 9, null);
        cl1.d(mc0Var);
        return ak1.a;
    }
}
