package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class if1 {
    public static final ThreadLocal a = new ThreadLocal();

    public static oz a() {
        ThreadLocal threadLocal = a;
        oz ozVar = (oz) threadLocal.get();
        if (ozVar != null) {
            return ozVar;
        }
        nc ncVar = new nc(Thread.currentThread());
        threadLocal.set(ncVar);
        return ncVar;
    }
}
