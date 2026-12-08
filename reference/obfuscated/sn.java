package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class sn extends nb {
    private final jo _context;
    private transient rn intercepted;

    public sn(rn rnVar) {
        this(rnVar, rnVar != null ? rnVar.getContext() : null);
    }

    @Override // defpackage.rn
    public jo getContext() {
        jo joVar = this._context;
        joVar.getClass();
        return joVar;
    }

    public final rn intercepted() {
        rn rnVar = this.intercepted;
        if (rnVar != null) {
            return rnVar;
        }
        lo loVar = (lo) getContext().get(wa.r);
        rn wvVar = loVar != null ? new wv(loVar, this) : this;
        this.intercepted = wvVar;
        return wvVar;
    }

    @Override // defpackage.nb
    public void releaseIntercepted() {
        rn rnVar = this.intercepted;
        if (rnVar != null && rnVar != this) {
            ho hoVar = getContext().get(wa.r);
            hoVar.getClass();
            wv wvVar = (wv) rnVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wv.w;
            while (atomicReferenceFieldUpdater.get(wvVar) == ef0.c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(wvVar);
            tf tfVar = obj instanceof tf ? (tf) obj : null;
            if (tfVar != null) {
                tfVar.n();
            }
        }
        this.intercepted = ak.q;
    }

    public sn(rn rnVar, jo joVar) {
        super(rnVar);
        this._context = joVar;
    }
}
