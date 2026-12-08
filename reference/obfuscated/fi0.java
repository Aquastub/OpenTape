package defpackage;

import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fi0 extends k31 implements t80 {
    public int q;
    public /* synthetic */ ct r;
    public final /* synthetic */ e s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi0(e eVar, rn rnVar) {
        super(3, rnVar);
        this.s = eVar;
    }

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        fi0 fi0Var = new fi0(this.s, (rn) obj3);
        fi0Var.r = (ct) obj;
        return fi0Var.invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        e eVar = this.s;
        mh mhVar = (mh) eVar.r;
        int i = this.q;
        if (i == 0) {
            kr1.K(obj);
            ct ctVar = this.r;
            byte D = mhVar.D();
            if (D == 1) {
                return eVar.d(true);
            }
            if (D == 0) {
                return eVar.d(false);
            }
            if (D != 6) {
                if (D == 8) {
                    return eVar.c();
                }
                mh.q(mhVar, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.q = 1;
            obj = e.a(eVar, ctVar, this);
            vo voVar = vo.p;
            if (obj == voVar) {
                return voVar;
            }
        } else {
            if (i != 1) {
                t0.o("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kr1.K(obj);
        }
        return (JsonElement) obj;
    }
}
