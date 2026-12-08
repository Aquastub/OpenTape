package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ee implements ii0, Serializable {
    public static final Object NO_RECEIVER = de.p;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ii0 reflected;
    private final String signature;

    public ee(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.ii0
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.ii0
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ii0 compute() {
        ii0 ii0Var = this.reflected;
        if (ii0Var != null) {
            return ii0Var;
        }
        ii0 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract ii0 computeReflected();

    @Override // defpackage.hi0
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public ki0 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return x11.a(cls);
        }
        x11.a.getClass();
        return new tv0(cls);
    }

    @Override // defpackage.ii0
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ii0 getReflected();

    @Override // defpackage.ii0
    public wi0 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.ii0
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.ii0
    public xi0 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.ii0
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.ii0
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.ii0
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.ii0, defpackage.li0
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
