package defpackage;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ d61 q;

    public /* synthetic */ c61(d61 d61Var, int i) {
        this.p = i;
        this.q = d61Var;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        d61 d61Var = this.q;
        gi giVar = (gi) obj;
        switch (i) {
            case 0:
                giVar.getClass();
                giVar.a(HandleInvocationsFromAdViewer.KEY_AD_TYPE, mb1.b, false);
                giVar.a("value", ef0.M("kotlinx.serialization.Sealed<" + d61Var.a.c() + '>', e71.s, new a71[0], new c61(d61Var, 1)), false);
                List list = d61Var.b;
                list.getClass();
                giVar.b = list;
                break;
            default:
                giVar.getClass();
                for (Map.Entry entry : d61Var.e.entrySet()) {
                    giVar.a((String) entry.getKey(), ((vi0) entry.getValue()).getDescriptor(), false);
                }
                break;
        }
        return ak1Var;
    }
}
