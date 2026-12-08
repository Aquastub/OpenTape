package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public interface a71 {
    default boolean b() {
        return false;
    }

    int c(String str);

    int d();

    String e(int i);

    List f(int i);

    a71 g(int i);

    default List getAnnotations() {
        return xy.p;
    }

    zu0 getKind();

    String h();

    boolean i(int i);

    default boolean isInline() {
        return false;
    }
}
