package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class d90 extends ee implements c90, li0 {
    private final int arity;
    private final int flags;

    public d90(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // defpackage.ee
    public ii0 computeReflected() {
        x11.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d90) {
            d90 d90Var = (d90) obj;
            return getName().equals(d90Var.getName()) && getSignature().equals(d90Var.getSignature()) && this.flags == d90Var.flags && this.arity == d90Var.arity && ef0.J(getBoundReceiver(), d90Var.getBoundReceiver()) && ef0.J(getOwner(), d90Var.getOwner());
        }
        if (obj instanceof li0) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.c90
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.ee
    public li0 getReflected() {
        ii0 compute = compute();
        if (compute != this) {
            return (li0) compute;
        }
        throw new zo("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.li0
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.li0
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.li0
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.li0
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.ee, defpackage.ii0, defpackage.li0
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ii0 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
