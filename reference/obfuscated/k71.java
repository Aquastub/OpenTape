package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class k71 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public boolean f;

    public final void a(ji0 ji0Var, vi0 vi0Var) {
        vi0Var.getClass();
        on onVar = new on(vi0Var);
        ji0Var.getClass();
        HashMap hashMap = this.a;
        qn qnVar = (qn) hashMap.get(ji0Var);
        if (qnVar != null && !qnVar.equals(onVar)) {
            throw new j71("Contextual serializer or serializer provider for " + ji0Var + " already registered in this module");
        }
        hashMap.put(ji0Var, onVar);
        if (vs.K(ji0Var).isInterface()) {
            this.f = true;
        }
    }
}
