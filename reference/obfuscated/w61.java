package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class w61 extends x61 {
    public static u61 u0(Iterator it) {
        it.getClass();
        return new vl(new nj(it, 3));
    }

    public static String v0(u61 u61Var, String str) {
        u61Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : u61Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            sc.f(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u61 w0(nj njVar, int i) {
        if (i >= 0) {
            return i == 0 ? zy.a : njVar instanceof zw ? ((zw) njVar).b(i) : new yw(njVar, i, 1);
        }
        t0.h(fo.i(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static List x0(u61 u61Var) {
        Iterator it = u61Var.iterator();
        if (!it.hasNext()) {
            return xy.p;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return xc.I(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
