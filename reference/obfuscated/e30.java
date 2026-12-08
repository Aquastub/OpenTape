package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class e30 implements u61 {
    public final /* synthetic */ int a;
    public final u61 b;
    public final o80 c;

    public e30(u61 u61Var, o80 o80Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = u61Var;
                this.c = o80Var;
                break;
            default:
                o80Var.getClass();
                this.b = u61Var;
                this.c = o80Var;
                break;
        }
    }

    @Override // defpackage.u61
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new d30(this);
            default:
                return new hh1(this);
        }
    }
}
