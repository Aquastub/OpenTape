package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mz implements vi0 {
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;
    public final Object d;

    public mz(vi0 vi0Var, vi0 vi0Var2) {
        this.a = 2;
        vi0Var.getClass();
        vi0Var2.getClass();
        this.a = 2;
        this.b = vi0Var;
        this.c = vi0Var2;
        a71[] a71VarArr = new a71[0];
        if (nb1.A0("kotlin.Pair")) {
            t0.k("Blank serial names are prohibited");
            throw null;
        }
        gi giVar = new gi("kotlin.Pair");
        giVar.a("first", vi0Var.getDescriptor(), false);
        giVar.a("second", vi0Var2.getDescriptor(), false);
        this.d = new c71("kotlin.Pair", xb1.s, giVar.c.size(), na.o0(a71VarArr), giVar);
    }

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                int A = zsVar.A(getDescriptor());
                if (A >= 0 && A < enumArr.length) {
                    return enumArr[A];
                }
                throw new h71(A + " is not among valid " + getDescriptor().h() + " enum values, values size is " + enumArr.length);
            case 1:
                a71 descriptor = getDescriptor();
                xk b = zsVar.b(descriptor);
                int w = b.w(getDescriptor());
                if (w == -1) {
                    b.a(descriptor);
                    return obj;
                }
                t0.p(ev.m(w, "Unexpected index "));
                return null;
            default:
                a71 descriptor2 = getDescriptor();
                xk b2 = zsVar.b(descriptor2);
                Object obj2 = xc.h;
                Object obj3 = obj2;
                Object obj4 = obj3;
                while (true) {
                    int w2 = b2.w(getDescriptor());
                    if (w2 == -1) {
                        if (obj3 == obj2) {
                            t0.p("Element 'key' is missing");
                            return null;
                        }
                        if (obj4 == obj2) {
                            t0.p("Element 'value' is missing");
                            return null;
                        }
                        xv0 xv0Var = new xv0(obj3, obj4);
                        b2.a(descriptor2);
                        return xv0Var;
                    }
                    if (w2 == 0) {
                        obj3 = b2.y(getDescriptor(), 0, (vi0) obj, null);
                    } else {
                        if (w2 != 1) {
                            t0.p(ev.m(w2, "Invalid index: "));
                            return null;
                        }
                        obj4 = b2.y(getDescriptor(), 1, (vi0) this.c, null);
                    }
                }
        }
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        switch (this.a) {
            case 0:
                return (a71) ((jd1) this.d).getValue();
            case 1:
                return (a71) ((dj0) this.d).getValue();
            default:
                return (c71) this.d;
        }
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Enum r6 = (Enum) obj;
                r6.getClass();
                Enum[] enumArr = (Enum[]) obj2;
                int k0 = na.k0(r6, enumArr);
                if (k0 != -1) {
                    bzVar.n(getDescriptor(), k0);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(r6);
                String h = getDescriptor().h();
                String arrays = Arrays.toString(enumArr);
                arrays.getClass();
                sb.append(" is not a valid enum ");
                sb.append(h);
                sb.append(", must be one of ");
                sb.append(arrays);
                throw new h71(sb.toString());
            case 1:
                obj.getClass();
                bzVar.b(getDescriptor()).a(getDescriptor());
                return;
            default:
                yk b = bzVar.b(getDescriptor());
                xv0 xv0Var = (xv0) obj;
                xv0Var.getClass();
                b.k(getDescriptor(), 0, (vi0) obj2, xv0Var.p);
                a71 descriptor = getDescriptor();
                vi0 vi0Var = (vi0) this.c;
                xv0 xv0Var2 = (xv0) obj;
                xv0Var2.getClass();
                b.k(descriptor, 1, vi0Var, xv0Var2.q);
                b.a(getDescriptor());
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mz(String str, Object obj, Annotation[] annotationArr) {
        this(obj, str);
        this.a = 1;
        obj.getClass();
        List asList = Arrays.asList(annotationArr);
        asList.getClass();
        this.c = asList;
    }

    public mz(Object obj, String str) {
        this.a = 1;
        obj.getClass();
        this.b = obj;
        this.c = xy.p;
        this.d = oi1.I(fj0.p, new v5(13, str, this));
    }

    public mz(String str, Enum[] enumArr) {
        this.a = 0;
        enumArr.getClass();
        this.b = enumArr;
        this.d = new jd1(new v5(3, this, str));
    }
}
