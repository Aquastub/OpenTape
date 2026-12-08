package defpackage;

import com.facebook.ads.internal.dynamicloading.b;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wc implements InvocationHandler {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ wc(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                try {
                    return Class.forName(method.getDeclaringClass().getName(), true, io1.class.getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke((io1) obj2, objArr);
                } catch (InvocationTargetException e) {
                    throw e.getTargetException();
                } catch (ReflectiveOperationException e2) {
                    te0.l("Reflection failed for method ", method, e2);
                    return null;
                }
            default:
                if (!"toString".equals(method.getName())) {
                    ((b) obj2).a = method;
                }
                return null;
        }
    }
}
