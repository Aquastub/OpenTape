package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wz {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wz(MainActivity mainActivity) {
        this.b = mainActivity;
        RecyclerView recyclerView = (RecyclerView) mainActivity.findViewById(R.id.lut_list);
        this.c = recyclerView;
        wm0 wm0Var = new wm0(mainActivity, new sm0(this));
        this.d = wm0Var;
        rm0 rm0Var = new rm0(mainActivity, wm0Var, new sm0(this));
        this.e = rm0Var;
        recyclerView.setLayoutManager(new GridLayoutManager());
        recyclerView.setAdapter(rm0Var);
    }

    public IOException a(boolean z, boolean z2, IOException iOException) {
        h01 h01Var = (h01) this.b;
        if (iOException != null) {
            f(iOException);
        }
        return h01Var.i(this, z2, z, iOException);
    }

    public boolean b() {
        c30 c30Var = ((MainActivity) this.b).b1;
        return c30Var != null && c30Var.Z0;
    }

    public f31 c(boolean z) {
        try {
            f31 f = ((xz) this.d).f(z);
            if (f == null) {
                return f;
            }
            f.m = this;
            return f;
        } catch (IOException e) {
            f(e);
            throw e;
        }
    }

    public void d() {
        MainActivity mainActivity = (MainActivity) this.b;
        if (!b()) {
            wm0 wm0Var = (wm0) this.d;
            wm0Var.g = false;
            wm0Var.c.removeCallbacks(wm0Var.k);
            this.a = false;
            return;
        }
        rm0 rm0Var = (rm0) this.e;
        c30 c30Var = mainActivity.b1;
        n8 n8Var = c30Var.c1;
        if (n8Var == null) {
            n8Var = xm0.a(c30Var.E0, c30Var.a1);
        }
        n8 n8Var2 = mainActivity.b1.a1;
        String str = mainActivity.V0;
        rm0Var.getClass();
        n8 n8Var3 = xm0.a;
        rm0Var.e = n8Var;
        if (n8Var2 == null) {
            n8Var2 = n8Var3;
        }
        rm0Var.f = n8Var2;
        rm0Var.g = str;
        rm0Var.notifyDataSetChanged();
    }

    public void e() {
        RecyclerView recyclerView = (RecyclerView) this.c;
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager) || (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            return;
        }
        n8 n8Var = ((rm0) this.e).e;
        for (int i = 0; i < 30; i++) {
            if (xm0.m[i] == n8Var) {
                recyclerView.g0(i);
                return;
            }
        }
    }

    public void f(IOException iOException) {
        this.a = true;
        ((yz) this.c).b(iOException);
        k01 b = ((xz) this.d).b();
        h01 h01Var = (h01) this.b;
        synchronized (b) {
            try {
                if (!(iOException instanceof hb1)) {
                    if (!(b.g != null) || (iOException instanceof ml)) {
                        b.j = true;
                        if (b.m == 0) {
                            k01.d(h01Var.p, b.b, iOException);
                            b.l++;
                        }
                    }
                } else if (((hb1) iOException).p == 8) {
                    int i = b.n + 1;
                    b.n = i;
                    if (i > 1) {
                        b.j = true;
                        b.l++;
                    }
                } else if (((hb1) iOException).p != 9 || !h01Var.B) {
                    b.j = true;
                    b.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wz(h01 h01Var, yz yzVar, xz xzVar) {
        yzVar.getClass();
        this.b = h01Var;
        this.c = yzVar;
        this.d = xzVar;
        this.e = xzVar.b();
    }
}
