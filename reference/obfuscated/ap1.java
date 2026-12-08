package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ap1 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                ap1 ap1Var = (ap1) arrayList.get(i);
                if (this.e == ap1Var.b) {
                    c(this.c, ap1Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(kk0 kk0Var, int i) {
        int n;
        int n2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        wm wmVar = (wm) ((vm) arrayList.get(0)).T;
        kk0Var.t();
        wmVar.b(kk0Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((vm) arrayList.get(i2)).b(kk0Var, false);
        }
        if (i == 0 && wmVar.z0 > 0) {
            qd.d(wmVar, kk0Var, arrayList, 0);
        }
        if (i == 1 && wmVar.A0 > 0) {
            qd.d(wmVar, kk0Var, arrayList, 1);
        }
        try {
            kk0Var.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            vm vmVar = (vm) arrayList.get(i3);
            hz0 hz0Var = new hz0(23);
            new WeakReference(vmVar);
            kk0.n(vmVar.I);
            kk0.n(vmVar.J);
            kk0.n(vmVar.K);
            kk0.n(vmVar.L);
            kk0.n(vmVar.M);
            this.d.add(hz0Var);
        }
        if (i == 0) {
            n = kk0.n(wmVar.I);
            n2 = kk0.n(wmVar.K);
            kk0Var.t();
        } else {
            n = kk0.n(wmVar.J);
            n2 = kk0.n(wmVar.L);
            kk0Var.t();
        }
        return n2 - n;
    }

    public final void c(int i, ap1 ap1Var) {
        int i2 = ap1Var.b;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vm vmVar = (vm) obj;
            ArrayList arrayList2 = ap1Var.a;
            if (!arrayList2.contains(vmVar)) {
                arrayList2.add(vmVar);
            }
            if (i == 0) {
                vmVar.n0 = i2;
            } else {
                vmVar.o0 = i2;
            }
        }
        this.e = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String p = fo.p(sb, this.b, "] <");
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            StringBuilder w = ev.w(p, " ");
            w.append(((vm) obj).h0);
            p = w.toString();
        }
        return p.concat(" >");
    }
}
