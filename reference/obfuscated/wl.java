package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wl {
    public int b;
    public boolean c;
    public final vm d;
    public final int e;
    public wl f;
    public ba1 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public wl(vm vmVar, int i) {
        this.d = vmVar;
        this.e = i;
    }

    public final void a(wl wlVar, int i) {
        b(wlVar, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(wl wlVar, int i, int i2, boolean z) {
        if (wlVar == null) {
            j();
            return true;
        }
        if (!z && !i(wlVar)) {
            return false;
        }
        this.f = wlVar;
        if (wlVar.a == null) {
            wlVar.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, ap1 ap1Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                zu0.Q(((wl) it.next()).d, i, arrayList, ap1Var);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        wl wlVar;
        if (this.d.g0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (wlVar = this.f) == null || wlVar.d.g0 != 8) ? this.g : i;
    }

    public final wl f() {
        int i = this.e;
        int A = fo.A(i);
        vm vmVar = this.d;
        switch (A) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return vmVar.K;
            case 2:
                return vmVar.L;
            case 3:
                return vmVar.I;
            case 4:
                return vmVar.J;
            default:
                t0.n(fo.z(i));
                return null;
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((wl) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0061 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(defpackage.wl r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L5
            goto L63
        L5:
            vm r1 = r10.d
            int r10 = r10.e
            r2 = 6
            int r3 = r9.e
            r4 = 1
            if (r10 != r3) goto L1c
            if (r3 != r2) goto L61
            boolean r10 = r1.E
            if (r10 == 0) goto L63
            vm r9 = r9.d
            boolean r9 = r9.E
            if (r9 != 0) goto L61
            goto L63
        L1c:
            int r9 = defpackage.fo.A(r3)
            r5 = 4
            r6 = 2
            r7 = 9
            r8 = 8
            switch(r9) {
                case 0: goto L63;
                case 1: goto L51;
                case 2: goto L3d;
                case 3: goto L51;
                case 4: goto L3d;
                case 5: goto L38;
                case 6: goto L31;
                case 7: goto L63;
                case 8: goto L63;
                default: goto L29;
            }
        L29:
            java.lang.String r9 = defpackage.fo.z(r3)
            defpackage.t0.n(r9)
            return r0
        L31:
            if (r10 == r2) goto L63
            if (r10 == r8) goto L63
            if (r10 == r7) goto L63
            goto L61
        L38:
            if (r10 == r6) goto L63
            if (r10 != r5) goto L61
            goto L63
        L3d:
            r9 = 3
            if (r10 == r9) goto L46
            r9 = 5
            if (r10 != r9) goto L44
            goto L46
        L44:
            r9 = r0
            goto L47
        L46:
            r9 = r4
        L47:
            boolean r1 = r1 instanceof defpackage.ta0
            if (r1 == 0) goto L50
            if (r9 != 0) goto L61
            if (r10 != r7) goto L63
            goto L61
        L50:
            return r9
        L51:
            if (r10 == r6) goto L58
            if (r10 != r5) goto L56
            goto L58
        L56:
            r9 = r0
            goto L59
        L58:
            r9 = r4
        L59:
            boolean r1 = r1 instanceof defpackage.ta0
            if (r1 == 0) goto L62
            if (r9 != 0) goto L61
            if (r10 != r8) goto L63
        L61:
            return r4
        L62:
            return r9
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl.i(wl):boolean");
    }

    public final void j() {
        HashSet hashSet;
        wl wlVar = this.f;
        if (wlVar != null && (hashSet = wlVar.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        ba1 ba1Var = this.i;
        if (ba1Var == null) {
            this.i = new ba1(1);
        } else {
            ba1Var.g();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.h0 + ":" + fo.z(this.e);
    }
}
