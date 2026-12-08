package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class oa implements Iterable, mi0 {
    public final /* synthetic */ int p;
    public final Object q;

    public /* synthetic */ oa(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                return new b0((Object[]) obj);
            case 1:
                return new xw(ef0.q0((Object[]) ((u5) obj).q));
            case 2:
                return new su((tu) obj);
            default:
                return new b0((jz) obj);
        }
    }
}
