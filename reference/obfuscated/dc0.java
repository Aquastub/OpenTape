package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dc0 extends fe1 {
    public final /* synthetic */ int e;
    public final /* synthetic */ jc0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dc0(String str, jc0 jc0Var, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = jc0Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.fe1
    public final long a() {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                jc0 jc0Var = this.f;
                try {
                    jc0Var.L.p(this.g, this.h, true);
                } catch (IOException e) {
                    jc0Var.g(2, 2, e);
                }
                return -1L;
            case 1:
                wa waVar = this.f.z;
                int i3 = this.h;
                waVar.getClass();
                if (i3 == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.N.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                jc0 jc0Var2 = this.f;
                try {
                    i = this.g;
                    i2 = this.h;
                } catch (IOException e2) {
                    jc0Var2.g(2, 2, e2);
                }
                if (i2 == 0) {
                    throw null;
                }
                jc0Var2.L.q(i, i2);
                return -1L;
        }
    }
}
