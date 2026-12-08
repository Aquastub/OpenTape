package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ih extends ig0 {
    public final /* synthetic */ int t;
    public final tf u;

    public /* synthetic */ ih(tf tfVar, int i) {
        this.t = i;
        this.u = tfVar;
    }

    @Override // defpackage.ig0
    public final boolean j() {
        switch (this.t) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.ig0
    public final void k(Throwable th) {
        int i = this.t;
        tf tfVar = this.u;
        switch (i) {
            case 0:
                Throwable p = tfVar.p(i());
                if (tfVar.v()) {
                    wv wvVar = (wv) tfVar.s;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wv.w;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(wvVar);
                        my myVar = ef0.c;
                        if (ef0.J(obj, myVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(wvVar, myVar, p)) {
                                if (atomicReferenceFieldUpdater.get(wvVar) != myVar) {
                                    break;
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (!atomicReferenceFieldUpdater.compareAndSet(wvVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(wvVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                tfVar.c(p);
                if (!tfVar.v()) {
                    tfVar.n();
                    break;
                }
                break;
            default:
                tfVar.resumeWith(ak1.a);
                break;
        }
    }
}
