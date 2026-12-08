package defpackage;

import android.content.res.Resources;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d31 {
    public final Resources a;
    public final Resources.Theme b;

    public d31(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d31.class == obj.getClass()) {
            d31 d31Var = (d31) obj;
            if (this.a.equals(d31Var.a) && Objects.equals(this.b, d31Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
