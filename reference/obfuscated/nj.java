package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nj implements u61 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ nj(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.u61
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return ((Iterable) this.b).iterator();
            case 1:
                return new ba0(this);
            case 2:
                return new mk0(this);
            case 3:
                return (Iterator) this.b;
            default:
                return new lk0((CharSequence) this.b);
        }
    }
}
