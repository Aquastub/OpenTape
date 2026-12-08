package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class nd1 implements lu0, zz {
    public static final String y = cm0.i("SystemFgDispatcher");
    public final ir1 p;
    public final he1 q;
    public final Object r = new Object();
    public cr1 s;
    public final LinkedHashMap t;
    public final HashMap u;
    public final HashMap v;
    public final dp1 w;
    public SystemForegroundService x;

    public nd1(Context context) {
        ir1 b = ir1.b(context);
        this.p = b;
        this.q = b.d;
        this.s = null;
        this.t = new LinkedHashMap();
        this.v = new HashMap();
        this.u = new HashMap();
        this.w = new dp1(b.j);
        b.f.a(this);
    }

    public static Intent b(Context context, cr1 cr1Var, a60 a60Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", a60Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", a60Var.b);
        intent.putExtra("KEY_NOTIFICATION", a60Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", cr1Var.a);
        intent.putExtra("KEY_GENERATION", cr1Var.b);
        return intent;
    }

    public static Intent c(Context context, cr1 cr1Var, a60 a60Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", cr1Var.a);
        intent.putExtra("KEY_GENERATION", cr1Var.b);
        intent.putExtra("KEY_NOTIFICATION_ID", a60Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", a60Var.b);
        intent.putExtra("KEY_NOTIFICATION", a60Var.c);
        return intent;
    }

    @Override // defpackage.zz
    public final void a(cr1 cr1Var, boolean z) {
        Map.Entry entry;
        synchronized (this.r) {
            try {
                dg0 dg0Var = ((ur1) this.u.remove(cr1Var)) != null ? (dg0) this.v.remove(cr1Var) : null;
                if (dg0Var != null) {
                    dg0Var.g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a60 a60Var = (a60) this.t.remove(cr1Var);
        int i = 2;
        if (cr1Var.equals(this.s)) {
            if (this.t.size() > 0) {
                Iterator it = this.t.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.s = (cr1) entry.getKey();
                if (this.x != null) {
                    a60 a60Var2 = (a60) entry.getValue();
                    SystemForegroundService systemForegroundService = this.x;
                    systemForegroundService.q.post(new yp(systemForegroundService, a60Var2.a, a60Var2.c, a60Var2.b));
                    SystemForegroundService systemForegroundService2 = this.x;
                    systemForegroundService2.q.post(new ne(a60Var2.a, i, systemForegroundService2));
                }
            } else {
                this.s = null;
            }
        }
        SystemForegroundService systemForegroundService3 = this.x;
        if (a60Var == null || systemForegroundService3 == null) {
            return;
        }
        cm0.e().a(y, "Removing Notification (id: " + a60Var.a + ", workSpecId: " + cr1Var + ", notificationType: " + a60Var.b);
        systemForegroundService3.q.post(new ne(a60Var.a, i, systemForegroundService3));
    }

    @Override // defpackage.lu0
    public final void d(ur1 ur1Var, dn dnVar) {
        if (dnVar instanceof cn) {
            String str = ur1Var.a;
            cm0.e().a(y, "Constraints unmet for WorkSpec " + str);
            cr1 n = qd.n(ur1Var);
            ir1 ir1Var = this.p;
            he1 he1Var = ir1Var.d;
            my0 my0Var = ir1Var.f;
            xa1 xa1Var = new xa1(n);
            my0Var.getClass();
            he1Var.a(new fb1(my0Var, xa1Var, true, -512));
        }
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        cr1 cr1Var = new cr1(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        cm0.e().a(y, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.x == null) {
            return;
        }
        a60 a60Var = new a60(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.t;
        linkedHashMap.put(cr1Var, a60Var);
        if (this.s == null) {
            this.s = cr1Var;
            SystemForegroundService systemForegroundService = this.x;
            systemForegroundService.q.post(new yp(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.x;
        systemForegroundService2.q.post(new d9(systemForegroundService2, intExtra, notification, 3));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((a60) ((Map.Entry) it.next()).getValue()).b;
        }
        a60 a60Var2 = (a60) linkedHashMap.get(this.s);
        if (a60Var2 != null) {
            SystemForegroundService systemForegroundService3 = this.x;
            systemForegroundService3.q.post(new yp(systemForegroundService3, a60Var2.a, a60Var2.c, i));
        }
    }

    public final void f() {
        this.x = null;
        synchronized (this.r) {
            try {
                Iterator it = this.v.values().iterator();
                while (it.hasNext()) {
                    ((dg0) it.next()).g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.p.f.e(this);
    }
}
