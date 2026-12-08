package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class nm1 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static jn b(View view, jn jnVar) {
        ContentInfo g = jnVar.a.g();
        Objects.requireNonNull(g);
        ContentInfo performReceiveContent = view.performReceiveContent(g);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == g ? jnVar : new jn(new io1(performReceiveContent));
    }
}
