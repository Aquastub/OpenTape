package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cx0 extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ s80 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx0(s80 s80Var, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.s = s80Var;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        s80 s80Var = this.s;
        switch (i) {
            case 0:
                cx0 cx0Var = new cx0(s80Var, rnVar, 0);
                cx0Var.r = obj;
                return cx0Var;
            case 1:
                cx0 cx0Var2 = new cx0(s80Var, rnVar, 1);
                cx0Var2.r = obj;
                return cx0Var2;
            default:
                cx0 cx0Var3 = new cx0(s80Var, rnVar, 2);
                cx0Var3.r = obj;
                return cx0Var3;
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
            case 0:
                return ((cx0) create((qr0) obj, (rn) obj2)).invokeSuspend(ak1Var);
            case 1:
                return ((cx0) create((qr0) obj, (rn) obj2)).invokeSuspend(ak1Var);
            default:
                return ((cx0) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
        }
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        s80 s80Var = this.s;
        vo voVar = vo.p;
        switch (i) {
            case 0:
                int i2 = this.q;
                if (i2 == 0) {
                    kr1.K(obj);
                    qr0 qr0Var = (qr0) this.r;
                    this.q = 1;
                    obj = s80Var.invoke(qr0Var, this);
                    if (obj == voVar) {
                        return voVar;
                    }
                } else {
                    if (i2 != 1) {
                        t0.o("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kr1.K(obj);
                }
                qr0 qr0Var2 = (qr0) obj;
                qr0Var2.getClass();
                ((AtomicBoolean) qr0Var2.b.q).set(true);
                return qr0Var2;
            case 1:
                int i3 = this.q;
                if (i3 == 0) {
                    kr1.K(obj);
                    qr0 qr0Var3 = new qr0(new LinkedHashMap(((qr0) this.r).a()), false);
                    this.r = qr0Var3;
                    this.q = 1;
                    return s80Var.invoke(qr0Var3, this) == voVar ? voVar : qr0Var3;
                }
                if (i3 != 1) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qr0 qr0Var4 = (qr0) this.r;
                kr1.K(obj);
                return qr0Var4;
            default:
                int i4 = this.q;
                if (i4 == 0) {
                    kr1.K(obj);
                    uo uoVar = (uo) this.r;
                    this.q = 1;
                    if (s80Var.invoke(uoVar, this) == voVar) {
                        return voVar;
                    }
                } else {
                    if (i4 != 1) {
                        t0.o("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kr1.K(obj);
                }
                return ak1.a;
        }
    }
}
