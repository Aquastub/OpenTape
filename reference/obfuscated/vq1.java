package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vq1 {
    public static final String f = cm0.i("WorkContinuationImpl");
    public final ir1 a;
    public final List b;
    public final ArrayList c;
    public final ArrayList d = new ArrayList();
    public boolean e;

    public vq1(ir1 ir1Var, List list) {
        this.a = ir1Var;
        this.b = list;
        this.c = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            String uuid = ((yu0) list.get(i)).a.toString();
            uuid.getClass();
            this.c.add(uuid);
            this.d.add(uuid);
        }
    }

    public static HashSet a(vq1 vq1Var) {
        HashSet hashSet = new HashSet();
        vq1Var.getClass();
        return hashSet;
    }
}
