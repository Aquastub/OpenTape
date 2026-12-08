package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.util.HashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class w7 {
    public Object a;
    public Object b;

    public w7(ja1 ja1Var, vf vfVar) {
        this.a = ja1Var;
        this.b = vfVar;
    }

    public void c() {
        v7 v7Var = (v7) this.a;
        if (v7Var != null) {
            try {
                ((z7) this.b).z.unregisterReceiver(v7Var);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public void d() {
        ja1 ja1Var = (ja1) this.a;
        vf vfVar = (vf) this.b;
        HashSet hashSet = ja1Var.e;
        if (hashSet.remove(vfVar) && hashSet.isEmpty()) {
            ja1Var.b();
        }
    }

    public abstract IntentFilter e();

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof tc1)) {
            return menuItem;
        }
        tc1 tc1Var = (tc1) menuItem;
        if (((j91) this.b) == null) {
            this.b = new j91(0);
        }
        MenuItem menuItem2 = (MenuItem) ((j91) this.b).get(tc1Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        wp0 wp0Var = new wp0((Context) this.a, tc1Var);
        ((j91) this.b).put(tc1Var, wp0Var);
        return wp0Var;
    }

    public abstract void h();

    public void i() {
        c();
        IntentFilter e = e();
        if (e.countActions() == 0) {
            return;
        }
        if (((v7) this.a) == null) {
            this.a = new v7(this, 0);
        }
        ((z7) this.b).z.registerReceiver((v7) this.a, e);
    }

    public w7(Context context) {
        this.a = context;
    }

    public w7(z7 z7Var) {
        this.b = z7Var;
    }
}
