package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wv extends yv implements wo, rn {
    public static final /* synthetic */ AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(wv.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final lo s;
    public final sn t;
    public Object u;
    public final Object v;

    public wv(lo loVar, sn snVar) {
        super(-1);
        this.s = loVar;
        this.t = snVar;
        this.u = ef0.b;
        this.v = sc.X(snVar.getContext());
    }

    @Override // defpackage.wo
    public final wo getCallerFrame() {
        return this.t;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return this.t.getContext();
    }

    @Override // defpackage.yv
    public final Object j() {
        Object obj = this.u;
        this.u = ef0.b;
        return obj;
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        Throwable b = m31.b(obj);
        Object bkVar = b == null ? obj : new bk(b, false);
        sn snVar = this.t;
        jo context = snVar.getContext();
        lo loVar = this.s;
        if (ef0.z0(loVar, context)) {
            this.u = bkVar;
            this.r = 0;
            ef0.y0(loVar, snVar.getContext(), this);
            return;
        }
        oz a = if1.a();
        if (a.q >= 4294967296L) {
            this.u = bkVar;
            this.r = 0;
            a.b0(this);
            return;
        }
        a.c0(true);
        try {
            jo context2 = snVar.getContext();
            Object a0 = sc.a0(context2, this.v);
            try {
                snVar.resumeWith(obj);
                while (a.g0()) {
                }
            } finally {
                sc.V(context2, a0);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.s + ", " + vs.m0(this.t) + ']';
    }

    @Override // defpackage.yv
    public final rn e() {
        return this;
    }
}
