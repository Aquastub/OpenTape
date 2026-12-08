package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class su implements Iterator, mi0 {
    public int p = -1;
    public int q;
    public int r;
    public xe0 s;
    public final /* synthetic */ tu t;

    public su(tu tuVar) {
        this.t = tuVar;
        int U = ef0.U(0, ((CharSequence) tuVar.b).length());
        this.q = U;
        this.r = U;
    }

    public final void a() {
        tu tuVar = this.t;
        CharSequence charSequence = (CharSequence) tuVar.b;
        int i = this.r;
        if (i < 0) {
            this.p = 0;
            this.s = null;
            return;
        }
        if (i > charSequence.length()) {
            int i2 = this.q;
            charSequence.getClass();
            this.s = new xe0(i2, charSequence.length() - 1, 1);
            this.r = -1;
        } else {
            xv0 xv0Var = (xv0) ((s80) tuVar.c).invoke(charSequence, Integer.valueOf(this.r));
            if (xv0Var == null) {
                int i3 = this.q;
                charSequence.getClass();
                this.s = new xe0(i3, charSequence.length() - 1, 1);
                this.r = -1;
            } else {
                int intValue = ((Number) xv0Var.p).intValue();
                int intValue2 = ((Number) xv0Var.q).intValue();
                this.s = ef0.N0(this.q, intValue);
                int i4 = intValue + intValue2;
                this.q = i4;
                this.r = i4 + (intValue2 == 0 ? 1 : 0);
            }
        }
        this.p = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.p == -1) {
            a();
        }
        return this.p == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.p == -1) {
            a();
        }
        if (this.p == 0) {
            te0.p();
            return null;
        }
        xe0 xe0Var = this.s;
        xe0Var.getClass();
        this.s = null;
        this.p = -1;
        return xe0Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
