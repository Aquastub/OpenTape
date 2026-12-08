package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class or extends aj0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or(Object obj, int i) {
        super(1);
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Object obj2 = this.q;
        switch (i) {
            case 0:
                Throwable th = (Throwable) obj;
                rr rrVar = (rr) obj2;
                jd1 jd1Var = rrVar.j;
                if (th != null) {
                    rrVar.h.S(new f30(th));
                }
                if (jd1Var.a()) {
                    ((m10) jd1Var.getValue()).close();
                }
                return ak1Var;
            case 1:
                Throwable th2 = (Throwable) obj;
                f81 f81Var = ((hg0) obj2).p;
                if (th2 == null) {
                    if (f81Var.isDone()) {
                        return ak1Var;
                    }
                    t0.k("Failed requirement.");
                    return null;
                }
                if (th2 instanceof CancellationException) {
                    f81Var.cancel(true);
                    return ak1Var;
                }
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                f81Var.i(th2);
                return ak1Var;
            case 2:
                ((ListenableFuture) obj2).cancel(false);
                return ak1Var;
            default:
                File file = (File) obj;
                file.getClass();
                return new kr0(((mn) obj2).p, file);
        }
    }
}
