package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ld1 implements zz {
    public static final String z = cm0.i("SystemAlarmDispatcher");
    public final Context p;
    public final he1 q;
    public final as1 r;
    public final my0 s;
    public final ir1 t;
    public final vj u;
    public final ArrayList v;
    public Intent w;
    public SystemAlarmService x;
    public final fr1 y;

    public ld1(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.p = applicationContext;
        n8 n8Var = new n8(26);
        ir1 b = ir1.b(systemAlarmService);
        jl jlVar = b.b;
        this.t = b;
        this.u = new vj(applicationContext, jlVar.c, n8Var);
        this.r = new as1(jlVar.f);
        my0 my0Var = b.f;
        this.s = my0Var;
        he1 he1Var = b.d;
        this.q = he1Var;
        this.y = new fr1(my0Var, he1Var);
        my0Var.a(this);
        this.v = new ArrayList();
        this.w = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        t0.o("Needs to be invoked on the main thread.");
    }

    @Override // defpackage.zz
    public final void a(cr1 cr1Var, boolean z2) {
        v21 v21Var = ((lr1) this.q).d;
        String str = vj.u;
        Intent intent = new Intent(this.p, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z2);
        vj.d(intent, cr1Var);
        v21Var.execute(new d9(this, intent, 0, 2));
    }

    public final void b(int i, Intent intent) {
        cm0 e = cm0.e();
        String str = z;
        e.a(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            cm0.e().j(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.v) {
                try {
                    ArrayList arrayList = this.v;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.v) {
            try {
                boolean isEmpty = this.v.isEmpty();
                this.v.add(intent);
                if (isEmpty) {
                    d();
                }
            } finally {
            }
        }
    }

    public final void d() {
        c();
        PowerManager.WakeLock a = fo1.a(this.p, "ProcessCommand");
        try {
            a.acquire();
            this.t.d.a(new kd1(this, 0));
        } finally {
            a.release();
        }
    }
}
