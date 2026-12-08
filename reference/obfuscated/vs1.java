package defpackage;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class vs1 implements ht1 {
    public static final vs1 f;
    public hz0 a;
    public Date b;
    public boolean c;
    public it1 d;
    public boolean e;

    static {
        it1 it1Var = new it1();
        vs1 vs1Var = new vs1();
        vs1Var.a = new hz0(28);
        vs1Var.d = it1Var;
        f = vs1Var;
    }

    @Override // defpackage.ht1
    public final void a(boolean z) {
        if (!this.e && z) {
            this.a.getClass();
            Date date = new Date();
            Date date2 = this.b;
            if (date2 == null || date.after(date2)) {
                this.b = date;
                if (this.c) {
                    Iterator it = Collections.unmodifiableCollection(gt1.c.b).iterator();
                    while (it.hasNext()) {
                        a4 a4Var = ((zs1) it.next()).e;
                        Date date3 = this.b;
                        a4Var.c(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.e = z;
    }
}
