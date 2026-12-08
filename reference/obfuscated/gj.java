package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class gj extends xc {
    public static List r0(Object... objArr) {
        if (objArr.length <= 0) {
            return xy.p;
        }
        List asList = Arrays.asList(objArr);
        asList.getClass();
        return asList;
    }

    public static ArrayList s0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new z9(objArr, true));
    }

    public static final List t0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : xc.I(list.get(0)) : xy.p;
    }

    public static void u0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
