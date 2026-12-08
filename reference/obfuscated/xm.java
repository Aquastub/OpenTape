package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xm {
    public final Uri a;
    public final boolean b;

    public xm(boolean z, Uri uri) {
        this.a = uri;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!xm.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        xm xmVar = (xm) obj;
        return this.a.equals(xmVar.a) && this.b == xmVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
