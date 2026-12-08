package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes2.dex */
public final class c71 implements a71, be {
    public final String a;
    public final zu0 b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final a71[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final a71[] k;
    public final jd1 l;

    public c71(String str, zu0 zu0Var, int i, List list, gi giVar) {
        this.a = str;
        this.b = zu0Var;
        this.c = i;
        this.d = giVar.b;
        ArrayList arrayList = giVar.c;
        arrayList.getClass();
        HashSet hashSet = new HashSet(zn0.M(hj.v0(arrayList, 12)));
        fj.Y0(arrayList, hashSet);
        this.e = hashSet;
        int i2 = 0;
        this.f = (String[]) arrayList.toArray(new String[0]);
        this.g = us1.m(giVar.e);
        this.h = (List[]) giVar.f.toArray(new List[0]);
        ArrayList arrayList2 = giVar.g;
        arrayList2.getClass();
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            zArr[i2] = ((Boolean) obj).booleanValue();
            i2++;
        }
        this.i = zArr;
        String[] strArr = this.f;
        strArr.getClass();
        oa oaVar = new oa(new u5(strArr, 13), 1);
        ArrayList arrayList3 = new ArrayList(hj.v0(oaVar, 10));
        Iterator it = oaVar.iterator();
        while (true) {
            xw xwVar = (xw) it;
            if (!xwVar.q.hasNext()) {
                this.j = zn0.T(arrayList3);
                this.k = us1.m(list);
                this.l = new jd1(new c51(this, 2));
                return;
            }
            vd0 vd0Var = (vd0) xwVar.next();
            arrayList3.add(new xv0(vd0Var.b, Integer.valueOf(vd0Var.a)));
        }
    }

    @Override // defpackage.be
    public final Set a() {
        return this.e;
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.a71
    public final int d() {
        return this.c;
    }

    @Override // defpackage.a71
    public final String e(int i) {
        return this.f[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c71) {
            a71 a71Var = (a71) obj;
            if (this.a.equals(a71Var.h()) && Arrays.equals(this.k, ((c71) obj).k)) {
                int iD = a71Var.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        a71[] a71VarArr = this.g;
                        if (ef0.J(a71VarArr[i2].h(), a71Var.g(i2).h()) && ef0.J(a71VarArr[i2].getKind(), a71Var.g(i2).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.a71
    public final List f(int i) {
        return this.h[i];
    }

    @Override // defpackage.a71
    public final a71 g(int i) {
        return this.g[i];
    }

    @Override // defpackage.a71
    public final List getAnnotations() {
        return this.d;
    }

    @Override // defpackage.a71
    public final zu0 getKind() {
        return this.b;
    }

    @Override // defpackage.a71
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        return this.i[i];
    }

    public final String toString() {
        return qd.G(this);
    }
}
