package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class xo1 {
    public static final yo1 a;

    static {
        yo1 waVar;
        try {
            waVar = new u70((WebViewProviderFactoryBoundaryInterface) xc.n(WebViewProviderFactoryBoundaryInterface.class, oi1.v()), 28);
        } catch (ClassNotFoundException unused) {
            waVar = new wa(5);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            b20.i(e);
            return;
        }
        a = waVar;
    }
}
