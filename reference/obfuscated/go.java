package defpackage;

import android.os.CancellationSignal;
import java.io.File;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class go extends aj0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go(int i, Object obj, Object obj2) {
        super(1);
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 ak1Var;
        int i = this.p;
        Object obj2 = this.r;
        Object obj3 = this.q;
        ak1 ak1Var2 = ak1.a;
        switch (i) {
            case 0:
                Throwable th = (Throwable) obj;
                je jeVar = (je) obj3;
                if (th == null) {
                    jeVar.a(((ku) obj2).C());
                    break;
                } else if (!(th instanceof CancellationException)) {
                    jeVar.b(th);
                    break;
                } else {
                    jeVar.d = true;
                    me meVar = jeVar.b;
                    if (meVar != null && meVar.q.cancel(true)) {
                        jeVar.a = null;
                        jeVar.b = null;
                        jeVar.c = null;
                        break;
                    }
                }
                break;
            case 1:
                ((CancellationSignal) obj3).cancel();
                ((ta1) obj2).g(null);
                break;
            case 2:
                if (ef0.J((String) obj, ((File) obj3).getName())) {
                    zu0.i0((py0) obj2, ak1Var2);
                    break;
                }
                break;
            default:
                Throwable th2 = (Throwable) obj;
                ((or) obj3).invoke(th2);
                jd jdVar = (jd) ((y4) obj2).r;
                jdVar.j(th2, false);
                do {
                    Object m = jdVar.m();
                    if (m instanceof yg) {
                        m = null;
                    }
                    if (m != null) {
                        ((iq0) m).b.b0(th2 == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th2);
                        ak1Var = ak1Var2;
                    } else {
                        ak1Var = null;
                    }
                } while (ak1Var != null);
        }
        return ak1Var2;
    }
}
