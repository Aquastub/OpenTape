package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class eg0 extends CancellationException {
    public final transient pg0 p;

    public eg0(String str, Throwable th, pg0 pg0Var) {
        super(str);
        this.p = pg0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eg0)) {
            return false;
        }
        eg0 eg0Var = (eg0) obj;
        if (!ef0.J(eg0Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = eg0Var.p;
        if (obj2 == null) {
            obj2 = vs0.p;
        }
        Object obj3 = this.p;
        if (obj3 == null) {
            obj3 = vs0.p;
        }
        return ef0.J(obj2, obj3) && ef0.J(eg0Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int hashCode = message.hashCode() * 31;
        Object obj = this.p;
        if (obj == null) {
            obj = vs0.p;
        }
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.p;
        if (obj == null) {
            obj = vs0.p;
        }
        sb.append(obj);
        return sb.toString();
    }
}
