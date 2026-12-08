package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tw0 extends j0 {
    public final ji0 a;
    public final List b;
    public final dj0 c;

    public tw0(fi fiVar, Annotation[] annotationArr) {
        fiVar.getClass();
        this.a = fiVar;
        this.b = xy.p;
        this.c = oi1.I(fj0.p, new u5(this, 23));
        List asList = Arrays.asList(annotationArr);
        asList.getClass();
        this.b = asList;
    }

    @Override // defpackage.j0
    public final ji0 c() {
        return this.a;
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return (a71) this.c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.a + ')';
    }
}
