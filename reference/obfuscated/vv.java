package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vv extends Exception {
    public final Throwable p;

    public vv(Throwable th, lo loVar, jo joVar) {
        super("Coroutine dispatcher " + loVar + " threw an exception, context = " + joVar, th);
        this.p = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.p;
    }
}
