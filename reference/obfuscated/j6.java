package defpackage;

/** App callback retained from a formerly mixed SDK callback adapter. */
public final class j6 implements o80 {
    public final int p; public final Object q; public final Object r;
    public j6(int i, Object a, Object b) { p=i; q=a; r=b; }
    @Override public Object invoke(Object ignored) {
        if (p == 4) { ((ab0) q).q.removeCallbacks((p4) r); return ak1.a; }
        return null;
    }
}
