package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wg1 {
    public final zg1 a;

    public wg1(zg1 zg1Var) {
        this.a = zg1Var;
    }

    public static final wg1 a(Context context) {
        zg1 zg1Var;
        Object obj;
        Object obj2;
        int i = Build.VERSION.SDK_INT;
        v3 v3Var = v3.a;
        int i2 = 2;
        if ((i >= 33 ? v3Var.a() : 0) >= 11) {
            Object systemService = context.getSystemService((Class<Object>) v2.C());
            systemService.getClass();
            zg1Var = new vg1(v2.k(systemService), i2);
        } else {
            int i3 = 4;
            if ((i >= 33 ? v3Var.a() : 0) >= 5) {
                Object systemService2 = context.getSystemService((Class<Object>) v2.C());
                systemService2.getClass();
                zg1Var = new vg1(v2.k(systemService2), i3);
            } else {
                if ((i >= 33 ? v3Var.a() : 0) == 4) {
                    Object systemService3 = context.getSystemService((Class<Object>) v2.C());
                    systemService3.getClass();
                    zg1Var = new vg1(v2.k(systemService3), 3);
                } else {
                    u3 u3Var = u3.a;
                    if (((i == 31 || i == 32) ? u3Var.a() : 0) >= 11) {
                        try {
                            obj2 = new go0(context, 1).invoke(context);
                        } catch (NoClassDefFoundError unused) {
                            StringBuilder sb = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                            int i4 = Build.VERSION.SDK_INT;
                            sb.append((i4 == 31 || i4 == 32) ? u3Var.a() : 0);
                            Log.d("TopicsManager", sb.toString());
                            obj2 = null;
                        }
                        zg1Var = (zg1) obj2;
                    } else {
                        if (((i == 31 || i == 32) ? u3Var.a() : 0) >= 9) {
                            try {
                                obj = new go0(context, i2).invoke(context);
                            } catch (NoClassDefFoundError unused2) {
                                StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                                int i5 = Build.VERSION.SDK_INT;
                                sb2.append((i5 == 31 || i5 == 32) ? u3Var.a() : 0);
                                Log.d("TopicsManager", sb2.toString());
                                obj = null;
                            }
                            zg1Var = (zg1) obj;
                        } else {
                            zg1Var = null;
                        }
                    }
                }
            }
        }
        if (zg1Var != null) {
            return new wg1(zg1Var);
        }
        return null;
    }

    public ListenableFuture<ga0> b(fa0 fa0Var) {
        fa0Var.getClass();
        au auVar = aw.a;
        return fu1.c(xc.h(ef0.G(nn0.a), null, new og(this, fa0Var, null, 10), 3));
    }
}
