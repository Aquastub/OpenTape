package defpackage;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class dk implements ComponentFactory {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ dk(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object c(ComponentContainer componentContainer) {
        int i = this.p;
        return this.q;
    }
}
