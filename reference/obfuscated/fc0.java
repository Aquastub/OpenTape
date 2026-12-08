package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fc0 extends fe1 {
    public final /* synthetic */ jc0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ bd g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc0(String str, jc0 jc0Var, int i, bd bdVar, int i2, boolean z) {
        super(str, true);
        this.e = jc0Var;
        this.f = i;
        this.g = bdVar;
        this.h = i2;
    }

    @Override // defpackage.fe1
    public final long a() {
        try {
            wa waVar = this.e.z;
            bd bdVar = this.g;
            int i = this.h;
            waVar.getClass();
            bdVar.skip(i);
            this.e.L.q(this.f, 9);
            synchronized (this.e) {
                this.e.N.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
