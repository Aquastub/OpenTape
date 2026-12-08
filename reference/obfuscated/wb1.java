package defpackage;

import com.sun.jna.Structure;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb1 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Structure b;

    public /* synthetic */ wb1(Structure structure, int i) {
        this.a = i;
        this.b = structure;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        List lambda$fieldOrder$1;
        Boolean lambda$validateFields$2;
        int i = this.a;
        Structure structure = this.b;
        Class cls = (Class) obj;
        switch (i) {
            case 0:
                lambda$fieldOrder$1 = structure.lambda$fieldOrder$1(cls);
                return lambda$fieldOrder$1;
            default:
                lambda$validateFields$2 = structure.lambda$validateFields$2(cls);
                return lambda$validateFields$2;
        }
    }
}
