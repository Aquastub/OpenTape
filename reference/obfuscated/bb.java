package defpackage;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bb extends mh1 {
    public ArrayList P;
    public boolean Q;
    public int R;
    public boolean S;
    public int T;

    @Override // defpackage.mh1
    public final void A(View view) {
        super.A(view);
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).A(view);
        }
    }

    @Override // defpackage.mh1
    public final void B() {
        ArrayList arrayList;
        if (this.P.isEmpty()) {
            I();
            n();
            return;
        }
        rh1 rh1Var = new rh1();
        rh1Var.b = this;
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((mh1) obj).a(rh1Var);
        }
        this.R = this.P.size();
        if (this.Q) {
            ArrayList arrayList3 = this.P;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ((mh1) obj2).B();
            }
            return;
        }
        int i3 = 1;
        while (true) {
            int size3 = this.P.size();
            arrayList = this.P;
            if (i3 >= size3) {
                break;
            }
            ((mh1) arrayList.get(i3 - 1)).a(new rh1((mh1) this.P.get(i3)));
            i3++;
        }
        mh1 mh1Var = (mh1) arrayList.get(0);
        if (mh1Var != null) {
            mh1Var.B();
        }
    }

    @Override // defpackage.mh1
    public final void C(long j) {
        ArrayList arrayList;
        this.r = j;
        if (j < 0 || (arrayList = this.P) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).C(j);
        }
    }

    @Override // defpackage.mh1
    public final void D(fu1 fu1Var) {
        this.T |= 8;
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).D(fu1Var);
        }
    }

    @Override // defpackage.mh1
    public final void E(TimeInterpolator timeInterpolator) {
        this.T |= 1;
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((mh1) this.P.get(i)).E(timeInterpolator);
            }
        }
        this.s = timeInterpolator;
    }

    @Override // defpackage.mh1
    public final void F(us1 us1Var) {
        super.F(us1Var);
        this.T |= 4;
        if (this.P != null) {
            for (int i = 0; i < this.P.size(); i++) {
                ((mh1) this.P.get(i)).F(us1Var);
            }
        }
    }

    @Override // defpackage.mh1
    public final void G() {
        this.T |= 2;
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).G();
        }
    }

    @Override // defpackage.mh1
    public final void H(long j) {
        this.q = j;
    }

    @Override // defpackage.mh1
    public final String J(String str) {
        String J = super.J(str);
        for (int i = 0; i < this.P.size(); i++) {
            StringBuilder w = ev.w(J, "\n");
            w.append(((mh1) this.P.get(i)).J(str.concat("  ")));
            J = w.toString();
        }
        return J;
    }

    public final void K(mh1 mh1Var) {
        this.P.add(mh1Var);
        mh1Var.x = this;
        long j = this.r;
        if (j >= 0) {
            mh1Var.C(j);
        }
        if ((this.T & 1) != 0) {
            mh1Var.E(this.s);
        }
        if ((this.T & 2) != 0) {
            mh1Var.G();
        }
        if ((this.T & 4) != 0) {
            mh1Var.F(this.K);
        }
        if ((this.T & 8) != 0) {
            mh1Var.D(null);
        }
    }

    @Override // defpackage.mh1
    public final void c() {
        super.c();
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).c();
        }
    }

    @Override // defpackage.mh1
    public final void d(uh1 uh1Var) {
        if (v(uh1Var.b)) {
            ArrayList arrayList = this.P;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mh1 mh1Var = (mh1) obj;
                if (mh1Var.v(uh1Var.b)) {
                    mh1Var.d(uh1Var);
                    uh1Var.c.add(mh1Var);
                }
            }
        }
    }

    @Override // defpackage.mh1
    public final void f(uh1 uh1Var) {
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).f(uh1Var);
        }
    }

    @Override // defpackage.mh1
    public final void h(uh1 uh1Var) {
        if (v(uh1Var.b)) {
            ArrayList arrayList = this.P;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mh1 mh1Var = (mh1) obj;
                if (mh1Var.v(uh1Var.b)) {
                    mh1Var.h(uh1Var);
                    uh1Var.c.add(mh1Var);
                }
            }
        }
    }

    @Override // defpackage.mh1
    /* renamed from: k */
    public final mh1 clone() {
        bb bbVar = (bb) super.clone();
        bbVar.P = new ArrayList();
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            mh1 clone = ((mh1) this.P.get(i)).clone();
            bbVar.P.add(clone);
            clone.x = bbVar;
        }
        return bbVar;
    }

    @Override // defpackage.mh1
    public final void m(ViewGroup viewGroup, y4 y4Var, y4 y4Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.q;
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            mh1 mh1Var = (mh1) this.P.get(i);
            if (j > 0 && (this.Q || i == 0)) {
                long j2 = mh1Var.q;
                if (j2 > 0) {
                    mh1Var.H(j2 + j);
                } else {
                    mh1Var.H(j);
                }
            }
            mh1Var.m(viewGroup, y4Var, y4Var2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.mh1
    public final void y(View view) {
        super.y(view);
        int size = this.P.size();
        for (int i = 0; i < size; i++) {
            ((mh1) this.P.get(i)).y(view);
        }
    }

    @Override // defpackage.mh1
    public final mh1 z(lh1 lh1Var) {
        super.z(lh1Var);
        return this;
    }
}
