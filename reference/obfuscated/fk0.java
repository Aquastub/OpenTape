package defpackage;

import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fk0 {
    public xx a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public fk0() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        xx xxVar = this.a;
        this.c = z ? xxVar.g() : xxVar.k();
    }

    public final void b(View view, int i) {
        xx xxVar = this.a;
        int l = Integer.MIN_VALUE == xxVar.a ? 0 : xxVar.l() - xxVar.a;
        if (l >= 0) {
            boolean z = this.d;
            xx xxVar2 = this.a;
            if (z) {
                int b = xxVar2.b(view);
                xx xxVar3 = this.a;
                this.c = (Integer.MIN_VALUE != xxVar3.a ? xxVar3.l() - xxVar3.a : 0) + b;
            } else {
                this.c = xxVar2.e(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        xx xxVar4 = this.a;
        if (!z2) {
            int e = xxVar4.e(view);
            int k = e - this.a.k();
            this.c = e;
            if (k > 0) {
                int g = (this.a.g() - Math.min(0, (this.a.g() - l) - this.a.b(view))) - (this.a.c(view) + e);
                if (g < 0) {
                    this.c -= Math.min(k, -g);
                    return;
                }
                return;
            }
            return;
        }
        int g2 = (xxVar4.g() - l) - this.a.b(view);
        this.c = this.a.g() - g2;
        if (g2 > 0) {
            int c = this.c - this.a.c(view);
            int k2 = this.a.k();
            int min = c - (Math.min(this.a.e(view) - k2, 0) + k2);
            if (min < 0) {
                this.c = Math.min(g2, -min) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
