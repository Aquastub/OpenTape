package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class b {
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(gh.a);
        bytes.getClass();
        a = bytes;
    }

    public static final String a(long j, bd bdVar) {
        if (j > 0) {
            long j2 = j - 1;
            if (bdVar.k(j2) == 13) {
                String w = bdVar.w(j2, gh.a);
                bdVar.skip(2L);
                return w;
            }
        }
        String w2 = bdVar.w(j, gh.a);
        bdVar.skip(1L);
        return w2;
    }
}
