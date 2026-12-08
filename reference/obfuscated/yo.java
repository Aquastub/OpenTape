package defpackage;

import androidx.work.CoroutineWorker;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yo extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo(Object obj, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.r = obj;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        Object obj2 = this.r;
        switch (i) {
            case 0:
                return new yo((CoroutineWorker) obj2, rnVar, 0);
            case 1:
                return new yo((t30) obj2, rnVar, 1);
            default:
                return new yo((io0) obj2, rnVar, 2);
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        uo uoVar = (uo) obj;
        rn rnVar = (rn) obj2;
        switch (i) {
        }
        return ((yo) create(uoVar, rnVar)).invokeSuspend(ak1Var);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Object obj2 = this.r;
        vo voVar = vo.p;
        switch (i) {
            case 0:
                CoroutineWorker coroutineWorker = (CoroutineWorker) obj2;
                int i2 = this.q;
                try {
                    if (i2 == 0) {
                        kr1.K(obj);
                        this.q = 1;
                        obj = coroutineWorker.doWork(this);
                        if (obj == voVar) {
                            break;
                        }
                    } else if (i2 != 1) {
                        t0.o("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        kr1.K(obj);
                    }
                    coroutineWorker.getFuture$work_runtime_release().h((kl0) obj);
                    break;
                } catch (Throwable th) {
                    coroutineWorker.getFuture$work_runtime_release().i(th);
                    return ak1Var;
                }
            case 1:
                int i3 = this.q;
                if (i3 == 0) {
                    kr1.K(obj);
                    this.q = 1;
                    Object collect = ((t30) obj2).collect(xs0.p, this);
                    if (collect != voVar) {
                        collect = ak1Var;
                    }
                    if (collect == voVar) {
                        break;
                    }
                } else if (i3 != 1) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    kr1.K(obj);
                    break;
                }
                break;
            default:
                int i4 = this.q;
                if (i4 == 0) {
                    kr1.K(obj);
                    jo0 jo0Var = ((io0) obj2).a;
                    this.q = 1;
                    Object c = jo0Var.c(this);
                    if (c == voVar) {
                        break;
                    }
                } else if (i4 != 1) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    kr1.K(obj);
                    break;
                }
                break;
        }
        return voVar;
    }
}
