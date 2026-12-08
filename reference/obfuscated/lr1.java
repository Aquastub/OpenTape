package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lr1 implements he1 {
    public final d71 a;
    public final lo b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final v21 d = new v21(this, 1);

    public lr1(ExecutorService executorService) {
        d71 d71Var = new d71(executorService, 0);
        this.a = d71Var;
        this.b = xc.u(d71Var);
    }
}
