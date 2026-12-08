package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hb {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(hb.class, "notCompletedCount$volatile");
    public final ju[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public hb(ju[] juVarArr) {
        this.a = juVarArr;
        this.notCompletedCount$volatile = juVarArr.length;
    }

    public final Object a(sn snVar) {
        tf tfVar = new tf(1, oi1.D(snVar));
        tfVar.r();
        dg0[] dg0VarArr = this.a;
        int length = dg0VarArr.length;
        fb[] fbVarArr = new fb[length];
        for (int i = 0; i < length; i++) {
            dg0 dg0Var = dg0VarArr[i];
            ((pg0) dg0Var).start();
            fb fbVar = new fb(this, tfVar);
            fbVar.u = fu1.x(dg0Var, true, fbVar);
            fbVarArr[i] = fbVar;
        }
        gb gbVar = new gb(fbVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            fb fbVar2 = fbVarArr[i2];
            fbVar2.getClass();
            fb.w.set(fbVar2, gbVar);
        }
        if (tf.v.get(tfVar) instanceof ys0) {
            tfVar.u(gbVar);
        } else {
            gbVar.b();
        }
        return tfVar.q();
    }
}
