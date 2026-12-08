package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yl extends aj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl(int i, Object obj, Object obj2) {
        super(0);
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        switch (this.p) {
            case 0:
                sm smVar = ((am) this.q).a;
                zl zlVar = (zl) this.r;
                smVar.getClass();
                synchronized (smVar.c) {
                    if (smVar.d.remove(zlVar) && smVar.d.isEmpty()) {
                        smVar.d();
                    }
                }
                return ak1.a;
            case 1:
                return xc.q((Context) this.q, ((ex0) this.r).a.concat(".preferences_pb"));
            default:
                SharedPreferences sharedPreferences = ((Context) this.q).getSharedPreferences((String) this.r, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
