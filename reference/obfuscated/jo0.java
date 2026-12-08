package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class jo0 {
    public final MeasurementManager a;

    public jo0(MeasurementManager measurementManager) {
        measurementManager.getClass();
        this.a = measurementManager;
    }

    public static Object b(jo0 jo0Var, ru ruVar, rn rnVar) {
        new tf(1, oi1.D(rnVar)).r();
        MeasurementManager measurementManager = jo0Var.a;
        throw null;
    }

    public static Object d(jo0 jo0Var, rn rnVar) {
        tf tfVar = new tf(1, oi1.D(rnVar));
        tfVar.r();
        jo0Var.a.getMeasurementApiStatus(new x9(1), new tn(tfVar));
        return tfVar.q();
    }

    public static Object g(jo0 jo0Var, da1 da1Var, rn rnVar) {
        Object Z = ef0.Z(new bp(jo0Var, (rn) null, 4), rnVar);
        return Z == vo.p ? Z : ak1.a;
    }

    public static Object h(jo0 jo0Var, Uri uri, InputEvent inputEvent, rn rnVar) {
        tf tfVar = new tf(1, oi1.D(rnVar));
        tfVar.r();
        jo0Var.a.registerSource(uri, inputEvent, new x9(1), new tn(tfVar));
        Object q = tfVar.q();
        return q == vo.p ? q : ak1.a;
    }

    public static Object j(jo0 jo0Var, Uri uri, rn rnVar) {
        tf tfVar = new tf(1, oi1.D(rnVar));
        tfVar.r();
        jo0Var.a.registerTrigger(uri, new x9(1), new tn(tfVar));
        Object q = tfVar.q();
        return q == vo.p ? q : ak1.a;
    }

    public static Object l(jo0 jo0Var, lo1 lo1Var, rn rnVar) {
        new tf(1, oi1.D(rnVar)).r();
        MeasurementManager measurementManager = jo0Var.a;
        throw null;
    }

    public static Object n(jo0 jo0Var, mo1 mo1Var, rn rnVar) {
        new tf(1, oi1.D(rnVar)).r();
        MeasurementManager measurementManager = jo0Var.a;
        throw null;
    }

    public Object a(ru ruVar, rn rnVar) {
        return b(this, ruVar, rnVar);
    }

    public Object c(rn rnVar) {
        return d(this, rnVar);
    }

    public Object e(da1 da1Var, rn rnVar) {
        return g(this, da1Var, rnVar);
    }

    public Object f(Uri uri, InputEvent inputEvent, rn rnVar) {
        return h(this, uri, inputEvent, rnVar);
    }

    public Object i(Uri uri, rn rnVar) {
        return j(this, uri, rnVar);
    }

    public Object k(lo1 lo1Var, rn rnVar) {
        return l(this, lo1Var, rnVar);
    }

    public Object m(mo1 mo1Var, rn rnVar) {
        return n(this, mo1Var, rnVar);
    }
}
