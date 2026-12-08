package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class o50 implements zx {
    public final Context a;
    public final n50 b;
    public final po c;
    public final Object d = new Object();
    public Handler e;
    public ThreadPoolExecutor f;
    public ThreadPoolExecutor g;
    public qd h;

    public o50(Context context, n50 n50Var) {
        kr1.j(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = n50Var;
        this.c = p50.d;
    }

    @Override // defpackage.zx
    public final void a(qd qdVar) {
        synchronized (this.d) {
            this.h = qdVar;
        }
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new zk("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                this.f.execute(new o4(this, 16));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final y50 c() {
        try {
            po poVar = this.c;
            Context context = this.a;
            n50 n50Var = this.b;
            poVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{n50Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            lw0 a = m50.a(context, Collections.unmodifiableList(arrayList));
            int i = a.b;
            if (i != 0) {
                t0.r(fo.i(i, "fetchFonts failed (", ")"));
                return null;
            }
            y50[] y50VarArr = (y50[]) ((List) a.c).get(0);
            if (y50VarArr != null && y50VarArr.length != 0) {
                return y50VarArr[0];
            }
            t0.r("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            te0.m("provider not found", e);
            return null;
        }
    }
}
