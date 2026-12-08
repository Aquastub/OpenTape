package defpackage;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gc0 extends fe1 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ jc0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc0(String str, jc0 jc0Var, int i, List list, boolean z) {
        super(str, true);
        this.f = jc0Var;
        this.g = i;
        this.h = list;
    }

    @Override // defpackage.fe1
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.z.getClass();
                try {
                    this.f.L.q(this.g, 9);
                    synchronized (this.f) {
                        this.f.N.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.z.getClass();
                try {
                    this.f.L.q(this.g, 9);
                    synchronized (this.f) {
                        this.f.N.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc0(String str, jc0 jc0Var, int i, List list) {
        super(str, true);
        this.f = jc0Var;
        this.g = i;
        this.h = list;
    }
}
