package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class r0 {
    public s0[] p;
    public int q;
    public int r;

    public final s0 c() {
        s0 s0Var;
        synchronized (this) {
            try {
                s0[] s0VarArr = this.p;
                if (s0VarArr == null) {
                    s0VarArr = e();
                    this.p = s0VarArr;
                } else if (this.q >= s0VarArr.length) {
                    Object[] copyOf = Arrays.copyOf(s0VarArr, s0VarArr.length * 2);
                    this.p = (s0[]) copyOf;
                    s0VarArr = (s0[]) copyOf;
                }
                int i = this.r;
                do {
                    s0Var = s0VarArr[i];
                    if (s0Var == null) {
                        s0Var = d();
                        s0VarArr[i] = s0Var;
                    }
                    i++;
                    if (i >= s0VarArr.length) {
                        i = 0;
                    }
                } while (!s0Var.a(this));
                this.r = i;
                this.q++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s0Var;
    }

    public abstract s0 d();

    public abstract s0[] e();

    public final void f(s0 s0Var) {
        int i;
        rn[] b;
        synchronized (this) {
            try {
                int i2 = this.q - 1;
                this.q = i2;
                if (i2 == 0) {
                    this.r = 0;
                }
                s0Var.getClass();
                b = s0Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (rn rnVar : b) {
            if (rnVar != null) {
                rnVar.resumeWith(ak1.a);
            }
        }
    }
}
