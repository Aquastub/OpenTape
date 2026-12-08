package defpackage;

import android.util.SparseArray;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class g11 {
    public SparseArray a;
    public int b;
    public Set c;

    public final f11 a(int i) {
        SparseArray sparseArray = this.a;
        f11 f11Var = (f11) sparseArray.get(i);
        if (f11Var != null) {
            return f11Var;
        }
        f11 f11Var2 = new f11();
        sparseArray.put(i, f11Var2);
        return f11Var2;
    }
}
