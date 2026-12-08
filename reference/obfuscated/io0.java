package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class io0 {
    public final jo0 a;

    public io0(jo0 jo0Var) {
        this.a = jo0Var;
    }

    public static final io0 b(Context context) {
        jo0 jo0Var;
        Object obj;
        StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
        int i = Build.VERSION.SDK_INT;
        v3 v3Var = v3.a;
        sb.append(i >= 33 ? v3Var.a() : 0);
        Log.d("MeasurementManager", sb.toString());
        if ((i >= 33 ? v3Var.a() : 0) >= 5) {
            Object systemService = context.getSystemService((Class<Object>) v2.m());
            systemService.getClass();
            jo0Var = new ho0(v2.A(systemService));
        } else {
            u3 u3Var = u3.a;
            if (((i == 31 || i == 32) ? u3Var.a() : 0) >= 9) {
                try {
                    obj = new go0(context, r3).invoke(context);
                } catch (NoClassDefFoundError unused) {
                    StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                    int i2 = Build.VERSION.SDK_INT;
                    sb2.append((i2 == 31 || i2 == 32) ? u3Var.a() : 0);
                    Log.d("MeasurementManager", sb2.toString());
                    obj = null;
                }
                jo0Var = (jo0) obj;
            } else {
                jo0Var = null;
            }
        }
        if (jo0Var != null) {
            return new io0(jo0Var);
        }
        return null;
    }

    public ListenableFuture<ak1> a(ru ruVar) {
        throw null;
    }

    public ListenableFuture<Integer> c() {
        return fu1.c(xc.h(ef0.G(aw.a), null, new yo(this, null, 2), 3));
    }

    public ListenableFuture<ak1> d(da1 da1Var) {
        throw null;
    }

    public ListenableFuture<ak1> e(Uri uri, InputEvent inputEvent) {
        uri.getClass();
        return fu1.c(xc.h(ef0.G(aw.a), null, new ng(this, uri, inputEvent, null, 7), 3));
    }

    public ListenableFuture<ak1> f(Uri uri) {
        uri.getClass();
        return fu1.c(xc.h(ef0.G(aw.a), null, new og(this, uri, null, 8), 3));
    }

    public ListenableFuture<ak1> g(lo1 lo1Var) {
        throw null;
    }

    public ListenableFuture<ak1> h(mo1 mo1Var) {
        throw null;
    }
}
