package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes2.dex */
public class qw0 implements a71, be {
    public final String a;
    public final z90 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public ArrayList g;
    public final boolean[] h;
    public Map i;
    public final dj0 j;
    public final dj0 k;
    public final dj0 l;

    public qw0(String str, z90 z90Var, int i) {
        this.a = str;
        this.b = z90Var;
        this.c = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i4 = this.c;
        this.f = new List[i4];
        this.h = new boolean[i4];
        this.i = yy.p;
        d80 d80Var = new d80(this) { // from class: pw0
            public final /* synthetic */ qw0 q;

            {
                this.q = this;
            }

            @Override // defpackage.d80
            public final Object invoke() {
                vi0[] vi0VarArrChildSerializers;
                ArrayList arrayList;
                vi0[] vi0VarArrTypeParametersSerializers;
                int i5 = i2;
                qw0 qw0Var = this.q;
                switch (i5) {
                    case 0:
                        z90 z90Var2 = qw0Var.b;
                        return (z90Var2 == null || (vi0VarArrChildSerializers = z90Var2.childSerializers()) == null) ? fu1.c : vi0VarArrChildSerializers;
                    case 1:
                        z90 z90Var3 = qw0Var.b;
                        if (z90Var3 == null || (vi0VarArrTypeParametersSerializers = z90Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(vi0VarArrTypeParametersSerializers.length);
                            for (vi0 vi0Var : vi0VarArrTypeParametersSerializers) {
                                arrayList.add(vi0Var.getDescriptor());
                            }
                        }
                        return us1.m(arrayList);
                    default:
                        return Integer.valueOf(qd.t(qw0Var, (a71[]) qw0Var.k.getValue()));
                }
            }
        };
        fj0 fj0Var = fj0.p;
        this.j = oi1.I(fj0Var, d80Var);
        final int i5 = 1;
        this.k = oi1.I(fj0Var, new d80(this) { // from class: pw0
            public final /* synthetic */ qw0 q;

            {
                this.q = this;
            }

            @Override // defpackage.d80
            public final Object invoke() {
                vi0[] vi0VarArrChildSerializers;
                ArrayList arrayList;
                vi0[] vi0VarArrTypeParametersSerializers;
                int i6 = i5;
                qw0 qw0Var = this.q;
                switch (i6) {
                    case 0:
                        z90 z90Var2 = qw0Var.b;
                        return (z90Var2 == null || (vi0VarArrChildSerializers = z90Var2.childSerializers()) == null) ? fu1.c : vi0VarArrChildSerializers;
                    case 1:
                        z90 z90Var3 = qw0Var.b;
                        if (z90Var3 == null || (vi0VarArrTypeParametersSerializers = z90Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(vi0VarArrTypeParametersSerializers.length);
                            for (vi0 vi0Var : vi0VarArrTypeParametersSerializers) {
                                arrayList.add(vi0Var.getDescriptor());
                            }
                        }
                        return us1.m(arrayList);
                    default:
                        return Integer.valueOf(qd.t(qw0Var, (a71[]) qw0Var.k.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.l = oi1.I(fj0Var, new d80(this) { // from class: pw0
            public final /* synthetic */ qw0 q;

            {
                this.q = this;
            }

            @Override // defpackage.d80
            public final Object invoke() {
                vi0[] vi0VarArrChildSerializers;
                ArrayList arrayList;
                vi0[] vi0VarArrTypeParametersSerializers;
                int i7 = i6;
                qw0 qw0Var = this.q;
                switch (i7) {
                    case 0:
                        z90 z90Var2 = qw0Var.b;
                        return (z90Var2 == null || (vi0VarArrChildSerializers = z90Var2.childSerializers()) == null) ? fu1.c : vi0VarArrChildSerializers;
                    case 1:
                        z90 z90Var3 = qw0Var.b;
                        if (z90Var3 == null || (vi0VarArrTypeParametersSerializers = z90Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(vi0VarArrTypeParametersSerializers.length);
                            for (vi0 vi0Var : vi0VarArrTypeParametersSerializers) {
                                arrayList.add(vi0Var.getDescriptor());
                            }
                        }
                        return us1.m(arrayList);
                    default:
                        return Integer.valueOf(qd.t(qw0Var, (a71[]) qw0Var.k.getValue()));
                }
            }
        });
    }

    @Override // defpackage.be
    public final Set a() {
        return this.i.keySet();
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.i.get(str);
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
        return this.e[i];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qw0) {
            a71 a71Var = (a71) obj;
            if (this.a.equals(a71Var.h()) && Arrays.equals((a71[]) this.k.getValue(), (a71[]) ((qw0) obj).k.getValue())) {
                int iD = a71Var.d();
                int i = this.c;
                if (i == iD) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (ef0.J(g(i2).h(), a71Var.g(i2).h()) && ef0.J(g(i2).getKind(), a71Var.g(i2).getKind())) {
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
        List list = this.f[i];
        return list == null ? xy.p : list;
    }

    @Override // defpackage.a71
    public a71 g(int i) {
        return ((vi0[]) this.j.getValue())[i].getDescriptor();
    }

    @Override // defpackage.a71
    public final List getAnnotations() {
        ArrayList arrayList = this.g;
        return arrayList == null ? xy.p : arrayList;
    }

    @Override // defpackage.a71
    public zu0 getKind() {
        return xb1.s;
    }

    @Override // defpackage.a71
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        return this.h[i];
    }

    public final void j(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.h[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.i = map;
        }
    }

    public final void k(Annotation annotation) {
        annotation.getClass();
        if (this.g == null) {
            this.g = new ArrayList(1);
        }
        ArrayList arrayList = this.g;
        arrayList.getClass();
        arrayList.add(annotation);
    }

    public String toString() {
        return qd.G(this);
    }
}
