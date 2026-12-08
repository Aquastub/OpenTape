package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd extends e90 implements t80 {
    public static final fd p = new fd(3, jd.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ah ahVar;
        jd jdVar = (jd) obj;
        l61 l61Var = (l61) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = jd.q;
        jdVar.getClass();
        ah ahVar2 = (ah) jd.v.get(jdVar);
        while (true) {
            if (jdVar.w()) {
                l61Var.t = ld.l;
                break;
            }
            long andIncrement = jd.r.getAndIncrement(jdVar);
            long j = ld.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (ahVar2.r != j2) {
                ah p2 = jdVar.p(j2, ahVar2);
                if (p2 == null) {
                    continue;
                } else {
                    ahVar = p2;
                }
            } else {
                ahVar = ahVar2;
            }
            Object H = jdVar.H(ahVar, i, andIncrement, l61Var);
            ah ahVar3 = ahVar;
            if (H == ld.m) {
                if (l61Var == null) {
                    l61Var = null;
                }
                if (l61Var != null) {
                    l61Var.r = ahVar3;
                    l61Var.s = i;
                }
            } else if (H == ld.o) {
                if (andIncrement < jdVar.t()) {
                    ahVar3.b();
                }
                ahVar2 = ahVar3;
            } else {
                if (H == ld.n) {
                    t0.o("unexpected");
                    return null;
                }
                ahVar3.b();
                l61Var.t = H;
            }
        }
        return ak1.a;
    }
}
