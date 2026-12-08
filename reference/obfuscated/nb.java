package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class nb implements rn, wo, Serializable {
    private final rn completion;

    public nb(rn rnVar) {
        this.completion = rnVar;
    }

    public rn create(rn rnVar) {
        rnVar.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.wo
    public wo getCallerFrame() {
        rn rnVar = this.completion;
        if (rnVar instanceof wo) {
            return (wo) rnVar;
        }
        return null;
    }

    public final rn getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        us usVar = (us) getClass().getAnnotation(us.class);
        String str2 = null;
        if (usVar == null) {
            return null;
        }
        int v = usVar.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? usVar.l()[i] : -1;
        ri riVar = vs.r;
        ri riVar2 = vs.s;
        if (riVar2 == null) {
            try {
                ri riVar3 = new ri(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(MediationMetaData.KEY_NAME, null));
                vs.s = riVar3;
                riVar2 = riVar3;
            } catch (Exception unused2) {
                vs.s = riVar;
                riVar2 = riVar;
            }
        }
        if (riVar2 != riVar && (method = riVar2.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = riVar2.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = riVar2.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = usVar.c();
        } else {
            str = str2 + '/' + usVar.c();
        }
        return new StackTraceElement(str, usVar.m(), usVar.f(), i2);
    }

    public abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        while (true) {
            nb nbVar = this;
            rn rnVar = nbVar.completion;
            rnVar.getClass();
            try {
                obj = nbVar.invokeSuspend(obj);
                if (obj == vo.p) {
                    return;
                }
            } catch (Throwable th) {
                obj = new l31(th);
            }
            nbVar.releaseIntercepted();
            if (!(rnVar instanceof nb)) {
                rnVar.resumeWith(obj);
                return;
            }
            this = rnVar;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public rn create(Object obj, rn rnVar) {
        rnVar.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
