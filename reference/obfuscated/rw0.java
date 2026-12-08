package defpackage;

import java.util.List;
import kotlinx.serialization.json.JsonElement;

/** Retained serialization callbacks; advertising and paywall branches removed. */
public final class rw0 implements o80 {
    public final int p; public final Object q;
    public rw0(Object obj, int i) { q=obj; p=i; }
    @Override public Object invoke(Object obj) {
        switch (p) {
            case 0: { a71 a=(a71)q; int i=((Integer)obj).intValue(); return a.e(i) + ": " + a.g(i).h(); }
            case 1: { tw0 t=(tw0)q; gi g=(gi)obj; g.a("type", mb1.b, false); g.a("value", ef0.N("kotlinx.serialization.Polymorphic<" + ((fi)t.a).c() + '>', e71.s, new a71[0]), false); List l=t.b; l.getClass(); g.b=l; return ak1.a; }
            case 10: { JsonElement e=(JsonElement)obj; e.getClass(); ((w11)q).p=e; return ak1.a; }
            default: return null;
        }
    }
}
