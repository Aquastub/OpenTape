package defpackage;

/** Retained serializer and array adapters; Unity/Superwall callbacks removed. */
public final class u5 implements d80 {
    public final int p; public final Object q;
    public u5(Object obj, int i) { q=obj; p=i; }
    @Override public Object invoke() {
        if (p == 13) { Object[] a=(Object[])q; a.getClass(); return new b0(a); }
        if (p == 23) { tw0 t=(tw0)q; c71 c=ef0.M("kotlinx.serialization.Polymorphic", sw0.s, new a71[0], new rw0(t,1)); ji0 j=t.a; j.getClass(); return new ln(c,j); }
        return null;
    }
}
