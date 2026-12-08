package defpackage;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.net.MediaType;
import java.util.Collection;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cp0 implements Function {
    public final /* synthetic */ int p;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.p) {
            case 0:
                String str = (String) obj;
                if (MediaType.g.n(str) && !str.isEmpty()) {
                    return str;
                }
                StringBuilder sb = new StringBuilder(str.length() + 16);
                sb.append('\"');
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt == '\r' || charAt == '\\' || charAt == '\"') {
                        sb.append('\\');
                    }
                    sb.append(charAt);
                }
                sb.append('\"');
                return sb.toString();
            default:
                return ImmutableMultiset.l((Collection) obj);
        }
    }
}
