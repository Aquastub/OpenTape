package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class y61 extends k31 implements s80 {
    public Object q;
    public Iterator r;
    public int s;
    public /* synthetic */ Object t;
    public final /* synthetic */ xv0 u;
    public final /* synthetic */ tu v;
    public final /* synthetic */ eb w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y61(xv0 xv0Var, tu tuVar, eb ebVar, rn rnVar) {
        super(2, rnVar);
        this.u = xv0Var;
        this.v = tuVar;
        this.w = ebVar;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        y61 y61Var = new y61(this.u, this.v, this.w, rnVar);
        y61Var.t = obj;
        return y61Var;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((y61) create((v61) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        v61 v61Var = (v61) this.t;
        int i = this.s;
        Object obj2 = this.u;
        vo voVar = vo.p;
        if (i == 0) {
            kr1.K(obj);
            this.t = v61Var;
            this.s = 1;
            v61Var.d(obj2, this);
            return voVar;
        }
        if (i == 1) {
            kr1.K(obj);
            it = this.v.iterator();
        } else {
            if (i != 2) {
                t0.o("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.r;
            obj2 = this.q;
            kr1.K(obj);
        }
        if (!it.hasNext()) {
            return ak1.a;
        }
        Object invoke = this.w.invoke(obj2, it.next());
        this.t = v61Var;
        this.q = invoke;
        this.r = it;
        this.s = 2;
        v61Var.d(invoke, this);
        return voVar;
    }
}
