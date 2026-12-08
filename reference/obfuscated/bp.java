package defpackage;

import com.google.firebase.sessions.api.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bp extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp(Callable callable, tf tfVar, rn rnVar) {
        super(2, rnVar);
        this.p = 0;
        this.q = callable;
        this.r = tfVar;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        Object obj2 = this.r;
        switch (i) {
            case 0:
                return new bp((Callable) this.q, (tf) obj2, rnVar);
            case 1:
                bp bpVar = new bp((za1) obj2, rnVar, 1);
                bpVar.q = obj;
                return bpVar;
            case 2:
                bp bpVar2 = new bp((a) obj2, rnVar, 2);
                bpVar2.q = obj;
                return bpVar2;
            case 3:
                bp bpVar3 = new bp((oj0) obj2, rnVar, 3);
                bpVar3.q = obj;
                return bpVar3;
            case 4:
                bp bpVar4 = new bp((jo0) obj2, rnVar, 4);
                bpVar4.q = obj;
                return bpVar4;
            default:
                bp bpVar5 = new bp((Set) obj2, rnVar, 5);
                bpVar5.q = obj;
                return bpVar5;
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
            case 0:
                ((bp) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
                return ak1Var;
            case 1:
                return ((bp) create((za1) obj, (rn) obj2)).invokeSuspend(ak1Var);
            case 2:
                ((bp) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
                return ak1Var;
            case 3:
                ((bp) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
                return ak1Var;
            case 4:
                ((bp) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
                throw null;
            default:
                return ((bp) create((qr0) obj, (rn) obj2)).invokeSuspend(ak1Var);
        }
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2 = this.p;
        ak1 ak1Var = ak1.a;
        Object obj2 = this.r;
        switch (i2) {
            case 0:
                tf tfVar = (tf) obj2;
                kr1.K(obj);
                try {
                    tfVar.resumeWith(((Callable) this.q).call());
                } catch (Throwable th) {
                    tfVar.resumeWith(new l31(th));
                }
                return ak1Var;
            case 1:
                kr1.K(obj);
                za1 za1Var = (za1) this.q;
                return Boolean.valueOf((za1Var instanceof pq) && za1Var.a <= ((za1) obj2).a);
            case 2:
                kr1.K(obj);
                jo coroutineContext = ((uo) this.q).getCoroutineContext();
                a aVar = (a) obj2;
                try {
                    lf1 lf1Var = new lf1();
                    lf1Var.u = fu1.x(fu1.r(coroutineContext), true, lf1Var);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = lf1.v;
                    try {
                        do {
                            i = atomicIntegerFieldUpdater.get(lf1Var);
                            if (i != 0) {
                                if (i != 2 && i != 3) {
                                    lf1.m(i);
                                    throw null;
                                }
                            }
                            aVar.invoke();
                            return ak1Var;
                        } while (!atomicIntegerFieldUpdater.compareAndSet(lf1Var, i, 0));
                        aVar.invoke();
                        return ak1Var;
                    } finally {
                        lf1Var.l();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 3:
                kr1.K(obj);
                uo uoVar = (uo) this.q;
                oj0 oj0Var = (oj0) obj2;
                nj0 nj0Var = oj0Var.p;
                if (((xj0) nj0Var).i.compareTo(mj0.q) >= 0) {
                    nj0Var.a(oj0Var);
                } else {
                    dg0 dg0Var = (dg0) uoVar.getCoroutineContext().get(wa.v);
                    if (dg0Var != null) {
                        dg0Var.g(null);
                    }
                }
                return ak1Var;
            case 4:
                kr1.K(obj);
                throw null;
            default:
                kr1.K(obj);
                Set keySet = ((qr0) this.q).a().keySet();
                ArrayList arrayList = new ArrayList(hj.v0(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fx0) it.next()).a);
                }
                Set set = (Set) obj2;
                if (set != w81.a) {
                    if (set == null || !set.isEmpty()) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                            }
                        }
                    }
                    r3 = false;
                }
                return Boolean.valueOf(r3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bp(Object obj, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.r = obj;
    }
}
