package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class j31 extends nb {
    public j31(rn rnVar) {
        super(rnVar);
        if (rnVar == null || rnVar.getContext() == vy.p) {
            return;
        }
        t0.k("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return vy.p;
    }
}
