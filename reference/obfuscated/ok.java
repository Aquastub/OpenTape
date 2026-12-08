package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ok extends aj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ qk q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ok(qk qkVar, int i) {
        super(0);
        this.p = i;
        this.q = qkVar;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        kk kkVar;
        int i = this.p;
        int i2 = 1;
        qk qkVar = this.q;
        switch (i) {
            case 0:
                return new l51(qkVar.getApplication(), qkVar, qkVar.getIntent() != null ? qkVar.getIntent().getExtras() : null);
            case 1:
                qkVar.reportFullyDrawn();
                return ak1.a;
            case 2:
                kkVar = qkVar.reportFullyDrawnExecutor;
                return new c80(kkVar, new ok(qkVar, i2));
            default:
                ju0 ju0Var = new ju0(new ek(qkVar, i2));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (ef0.J(Looper.myLooper(), Looper.getMainLooper())) {
                        qkVar.getLifecycle().a(new gk(0, ju0Var, qkVar));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new p4(6, qkVar, ju0Var));
                    }
                }
                return ju0Var;
        }
    }
}
