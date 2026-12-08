package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class le extends q0 {
    public final /* synthetic */ me w;

    public le(me meVar) {
        this.w = meVar;
    }

    @Override // defpackage.q0
    public final String k() {
        je jeVar = (je) this.w.p.get();
        if (jeVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + jeVar.a + "]";
    }
}
