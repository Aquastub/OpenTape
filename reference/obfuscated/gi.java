package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gi {
    public final String a;
    public List b = xy.p;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public gi(String str) {
        this.a = str;
    }

    public final void a(String str, a71 a71Var, boolean z) {
        str.getClass();
        a71Var.getClass();
        if (!this.d.add(str)) {
            StringBuilder v = fo.v("Element with name '", str, "' is already registered in ");
            v.append(this.a);
            throw new IllegalArgumentException(v.toString().toString());
        }
        this.c.add(str);
        this.e.add(a71Var);
        this.f.add(xy.p);
        this.g.add(Boolean.valueOf(z));
    }
}
