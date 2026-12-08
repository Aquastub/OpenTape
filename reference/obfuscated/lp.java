package defpackage;

import java.io.File;
import java.util.function.Predicate;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lp implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((File) obj).exists();
    }
}
