package defpackage;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ph0 implements vi0 {
    public static final ph0 a = new ph0();
    public static final tx0 b = ef0.I("kotlinx.serialization.json.JsonLiteral");

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        JsonElement g = sc.g(zsVar).g();
        if (g instanceof oh0) {
            return (oh0) g;
        }
        throw xc.c(-1, g.toString(), "Unexpected JSON element, expected JsonLiteral, had " + x11.a(g.getClass()));
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return b;
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        oh0 oh0Var = (oh0) obj;
        oh0Var.getClass();
        String str = oh0Var.r;
        sc.d(bzVar);
        if (oh0Var.p) {
            bzVar.D(str);
            return;
        }
        a71 a71Var = oh0Var.q;
        if (a71Var != null) {
            bzVar.i(a71Var).D(str);
            return;
        }
        str.getClass();
        Long k0 = ub1.k0(10, str);
        if (k0 != null) {
            bzVar.r(k0.longValue());
            return;
        }
        kj1 M0 = ef0.M0(str);
        if (M0 != null) {
            bzVar.i(oj1.b).r(M0.p);
            return;
        }
        Double h0 = tb1.h0(str);
        if (h0 != null) {
            bzVar.f(h0.doubleValue());
            return;
        }
        Boolean bool = str.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE) ? Boolean.TRUE : str.equals("false") ? Boolean.FALSE : null;
        if (bool != null) {
            bzVar.w(bool.booleanValue());
        } else {
            bzVar.D(str);
        }
    }
}
