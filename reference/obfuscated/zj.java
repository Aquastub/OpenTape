package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zj {
    public final Object a;
    public final mf b;
    public final t80 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ zj(Object obj, mf mfVar, t80 t80Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : mfVar, (i & 4) != 0 ? null : t80Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static zj a(zj zjVar, mf mfVar, Throwable th, int i) {
        Object obj = zjVar.a;
        if ((i & 2) != 0) {
            mfVar = zjVar.b;
        }
        mf mfVar2 = mfVar;
        t80 t80Var = zjVar.c;
        Object obj2 = zjVar.d;
        if ((i & 16) != 0) {
            th = zjVar.e;
        }
        return new zj(obj, mfVar2, t80Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj)) {
            return false;
        }
        zj zjVar = (zj) obj;
        return ef0.J(this.a, zjVar.a) && ef0.J(this.b, zjVar.b) && ef0.J(this.c, zjVar.c) && ef0.J(this.d, zjVar.d) && ef0.J(this.e, zjVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        mf mfVar = this.b;
        int hashCode2 = (hashCode + (mfVar == null ? 0 : mfVar.hashCode())) * 31;
        t80 t80Var = this.c;
        int hashCode3 = (hashCode2 + (t80Var == null ? 0 : t80Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public zj(Object obj, mf mfVar, t80 t80Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = mfVar;
        this.c = t80Var;
        this.d = obj2;
        this.e = th;
    }
}
