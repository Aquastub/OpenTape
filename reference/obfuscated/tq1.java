package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class tq1 extends hd1 implements t80 {
    public int p;
    public /* synthetic */ v30 q;
    public /* synthetic */ Object[] r;

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        tq1 tq1Var = new tq1(3, (rn) obj3);
        tq1Var.q = (v30) obj;
        tq1Var.r = (Object[]) obj2;
        return tq1Var.invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        dn dnVar;
        int i = this.p;
        dn dnVar2 = null;
        if (i == 0) {
            kr1.K(obj);
            v30 v30Var = this.q;
            dn[] dnVarArr = (dn[]) this.r;
            int length = dnVarArr.length;
            int i2 = 0;
            while (true) {
                dnVar = bn.a;
                if (i2 >= length) {
                    break;
                }
                dn dnVar3 = dnVarArr[i2];
                if (!ef0.J(dnVar3, dnVar)) {
                    dnVar2 = dnVar3;
                    break;
                }
                i2++;
            }
            if (dnVar2 != null) {
                dnVar = dnVar2;
            }
            this.p = 1;
            Object emit = v30Var.emit(dnVar, this);
            vo voVar = vo.p;
            if (emit == voVar) {
                return voVar;
            }
        } else {
            if (i != 1) {
                t0.o("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kr1.K(obj);
        }
        return ak1.a;
    }
}
