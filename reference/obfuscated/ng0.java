package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng0 extends e90 implements t80 {
    public static final ng0 p = new ng0(3, pg0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        pg0 pg0Var = (pg0) obj;
        l61 l61Var = (l61) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pg0.p;
        pg0Var.getClass();
        while (true) {
            Object obj4 = pg0.p.get(pg0Var);
            if (!(obj4 instanceof td0)) {
                if (!(obj4 instanceof bk)) {
                    obj4 = sc.Z(obj4);
                }
                l61Var.t = obj4;
            } else if (pg0Var.X(obj4) >= 0) {
                l61Var.r = fu1.x(pg0Var, true, new mg0(pg0Var, l61Var));
                break;
            }
        }
        return ak1.a;
    }
}
