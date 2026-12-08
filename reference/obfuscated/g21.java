package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import com.owner.tapee.MainActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class g21 {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public g21(MainActivity mainActivity, zm0 zm0Var, zm0 zm0Var2, zm0 zm0Var3) {
        this.b = false;
        this.a = -1L;
        this.c = zm0Var;
        this.f = zm0Var2;
        this.d = zm0Var3;
        this.e = new f21(this, mainActivity);
    }

    public void a(boolean z) {
        this.b = z;
        this.a = -1L;
        MainActivity mainActivity = ((zm0) this.d).p;
        byte[] bArr = MainActivity.U1;
        mainActivity.h(z);
    }

    public void b() {
        if (this.b) {
            ArrayList arrayList = (ArrayList) this.c;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gn1) obj).b();
            }
            this.b = false;
        }
    }

    public void c() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gn1 gn1Var = (gn1) obj;
            long j = this.a;
            if (j >= 0) {
                gn1Var.c(j);
            }
            Interpolator interpolator = (Interpolator) this.d;
            if (interpolator != null && (view = (View) gn1Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (((hn1) this.e) != null) {
                gn1Var.d((og1) this.f);
            }
            View view2 = (View) gn1Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    public g21() {
        this.a = -1L;
        this.f = new og1(this);
        this.c = new ArrayList();
    }
}
