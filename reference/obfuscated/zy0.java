package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class zy0 extends ee implements ui0 {
    private final boolean syntheticJavaProperty;

    public zy0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = false;
    }

    @Override // defpackage.ee
    public ii0 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zy0) {
            zy0 zy0Var = (zy0) obj;
            return getOwner().equals(zy0Var.getOwner()) && getName().equals(zy0Var.getName()) && getSignature().equals(zy0Var.getSignature()) && ef0.J(getBoundReceiver(), zy0Var.getBoundReceiver());
        }
        if (obj instanceof ui0) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.ee
    public ui0 getReflected() {
        if (this.syntheticJavaProperty) {
            b20.h("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        ii0 compute = compute();
        if (compute != this) {
            return (ui0) compute;
        }
        throw new zo("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.ui0
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.ui0
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        ii0 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
