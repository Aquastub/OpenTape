package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lk0 implements Iterator, mi0 {
    public final CharSequence p;
    public int q;
    public int r;
    public int s;
    public int t;

    public lk0(CharSequence charSequence) {
        charSequence.getClass();
        this.p = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        int i3 = this.q;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.t < 0) {
            this.q = 2;
            return false;
        }
        CharSequence charSequence = this.p;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i4 = this.r; i4 < length2; i4++) {
            char charAt = charSequence.charAt(i4);
            if (charAt == '\n' || charAt == '\r') {
                i = (charAt == '\r' && (i2 = i4 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.q = 1;
                this.t = i;
                this.s = length;
                return true;
            }
        }
        i = -1;
        this.q = 1;
        this.t = i;
        this.s = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            te0.p();
            return null;
        }
        this.q = 0;
        int i = this.s;
        int i2 = this.r;
        this.r = this.t + i;
        return this.p.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
