package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sj extends hd1 implements s80 {
    public int p;
    public final /* synthetic */ t30[] q;
    public final /* synthetic */ int r;
    public final /* synthetic */ AtomicInteger s;
    public final /* synthetic */ jd t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj(t30[] t30VarArr, int i, AtomicInteger atomicInteger, jd jdVar, rn rnVar) {
        super(2, rnVar);
        this.q = t30VarArr;
        this.r = i;
        this.s = atomicInteger;
        this.t = jdVar;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        return new sj(this.q, this.r, this.s, this.t, rnVar);
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((sj) create((uo) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        AtomicInteger atomicInteger = this.s;
        jd jdVar = this.t;
        try {
            if (i == 0) {
                kr1.K(obj);
                t30[] t30VarArr = this.q;
                int i2 = this.r;
                t30 t30Var = t30VarArr[i2];
                rj rjVar = new rj(jdVar, i2);
                this.p = 1;
                Object collect = t30Var.collect(rjVar, this);
                vo voVar = vo.p;
                if (collect == voVar) {
                    return voVar;
                }
            } else {
                if (i != 1) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kr1.K(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                jdVar.e(null);
            }
            return ak1.a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                jdVar.e(null);
            }
        }
    }
}
