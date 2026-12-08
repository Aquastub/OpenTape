package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class p41 extends sn implements v30 {
    public final v30 p;
    public final jo q;
    public final int r;
    public jo s;
    public rn t;

    public p41(v30 v30Var, jo joVar) {
        super(ak.r, vy.p);
        this.p = v30Var;
        this.q = joVar;
        this.r = ((Number) joVar.fold(0, new eb(12))).intValue();
    }

    public final Object d(rn rnVar, Object obj) {
        jo context = rnVar.getContext();
        fu1.o(context);
        jo joVar = this.s;
        if (joVar != context) {
            if (joVar instanceof pw) {
                throw new IllegalStateException(ob1.e0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((pw) joVar).q + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new hd0(this, 2))).intValue() != this.r) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.q + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.s = context;
        }
        this.t = rnVar;
        t80 t80Var = r41.a;
        v30 v30Var = this.p;
        v30Var.getClass();
        Object invoke = t80Var.invoke(v30Var, obj, this);
        if (!ef0.J(invoke, vo.p)) {
            this.t = null;
        }
        return invoke;
    }

    @Override // defpackage.v30
    public final Object emit(Object obj, rn rnVar) {
        try {
            Object d = d(rnVar, obj);
            return d == vo.p ? d : ak1.a;
        } catch (Throwable th) {
            this.s = new pw(rnVar.getContext(), th);
            throw th;
        }
    }

    @Override // defpackage.nb, defpackage.wo
    public final wo getCallerFrame() {
        rn rnVar = this.t;
        if (rnVar instanceof wo) {
            return (wo) rnVar;
        }
        return null;
    }

    @Override // defpackage.sn, defpackage.rn
    public final jo getContext() {
        jo joVar = this.s;
        return joVar == null ? vy.p : joVar;
    }

    @Override // defpackage.nb
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        Throwable b = m31.b(obj);
        if (b != null) {
            this.s = new pw(getContext(), b);
        }
        rn rnVar = this.t;
        if (rnVar != null) {
            rnVar.resumeWith(obj);
        }
        return vo.p;
    }
}
