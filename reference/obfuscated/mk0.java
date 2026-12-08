package defpackage;

import java.io.BufferedReader;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mk0 implements Iterator, mi0 {
    public String p;
    public boolean q;
    public final /* synthetic */ nj r;

    public mk0(nj njVar) {
        this.r = njVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.p == null && !this.q) {
            String readLine = ((BufferedReader) this.r.b).readLine();
            this.p = readLine;
            if (readLine == null) {
                this.q = true;
            }
        }
        return this.p != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            te0.p();
            return null;
        }
        String str = this.p;
        this.p = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
