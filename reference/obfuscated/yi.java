package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import com.google.protobuf.DescriptorProtos;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yi {
    public int a;
    public int b;
    public int c = 0;
    public Object d;

    public yi(xi xiVar) {
        Charset charset = df0.a;
        this.d = xiVar;
        xiVar.b = this;
    }

    public void a(int i, int i2) {
        if (i < 0) {
            t0.k("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            t0.k("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.c;
        int i4 = i3 * 2;
        int[] iArr = (int[]) this.d;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.d = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.d = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.d;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.c++;
    }

    public void b(RecyclerView recyclerView, boolean z) {
        this.c = 0;
        int[] iArr = (int[]) this.d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        e eVar = recyclerView.C;
        if (recyclerView.B == null || eVar == null || !eVar.i) {
            return;
        }
        if (z) {
            if (!recyclerView.t.k()) {
                eVar.i(recyclerView.B.getItemCount(), this);
            }
        } else if (!recyclerView.O()) {
            eVar.h(this.a, this.b, recyclerView.v0, this);
        }
        int i = this.c;
        if (i > eVar.j) {
            eVar.j = i;
            eVar.k = z;
            recyclerView.r.m();
        }
    }

    public int c() {
        int i = this.c;
        if (i != 0) {
            this.a = i;
            this.c = 0;
        } else {
            this.a = ((xi) this.d).u();
        }
        int i2 = this.a;
        return (i2 == 0 || i2 == this.b) ? DescriptorProtos.Edition.EDITION_MAX_VALUE : i2 >>> 3;
    }

    public void d(Object obj, r51 r51Var, q00 q00Var) {
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        try {
            r51Var.g(obj, this, q00Var);
            if (this.a == this.b) {
            } else {
                throw new if0("Failed to parse the message.");
            }
        } finally {
            this.b = i;
        }
    }

    public void e(Object obj, r51 r51Var, q00 q00Var) {
        xi xiVar = (xi) this.d;
        int v = xiVar.v();
        if (xiVar.a >= 100) {
            throw new if0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int e = xiVar.e(v);
        xiVar.a++;
        r51Var.g(obj, this, q00Var);
        xiVar.a(0);
        xiVar.a--;
        xiVar.d(e);
    }

    public void f(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Boolean.valueOf(xiVar.f()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Boolean.valueOf(xiVar.f()));
        } while (xiVar.b() < b);
        x(b);
    }

    public wd g() {
        y(2);
        return ((xi) this.d).g();
    }

    public void h(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        if ((this.a & 7) != 2) {
            throw if0.b();
        }
        do {
            ((bz0) cf0Var).add(g());
            if (xiVar.c()) {
                return;
            } else {
                u = xiVar.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public void i(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((bz0) cf0Var).add(Double.valueOf(xiVar.h()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int v = xiVar.v();
        if ((v & 7) != 0) {
            throw new if0("Failed to parse the message.");
        }
        int b = xiVar.b() + v;
        do {
            ((bz0) cf0Var).add(Double.valueOf(xiVar.h()));
        } while (xiVar.b() < b);
    }

    public void j(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Integer.valueOf(xiVar.i()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Integer.valueOf(xiVar.i()));
        } while (xiVar.b() < b);
        x(b);
    }

    public Object k(rq1 rq1Var, Class cls, q00 q00Var) {
        xi xiVar = (xi) this.d;
        switch (rq1Var.ordinal()) {
            case 0:
                y(1);
                return Double.valueOf(xiVar.h());
            case 1:
                y(5);
                return Float.valueOf(xiVar.l());
            case 2:
                y(0);
                return Long.valueOf(xiVar.n());
            case 3:
                y(0);
                return Long.valueOf(xiVar.w());
            case 4:
                y(0);
                return Integer.valueOf(xiVar.m());
            case 5:
                y(1);
                return Long.valueOf(xiVar.k());
            case 6:
                y(5);
                return Integer.valueOf(xiVar.j());
            case 7:
                y(0);
                return Boolean.valueOf(xiVar.f());
            case 8:
                y(2);
                return xiVar.t();
            case 9:
            default:
                t0.k("unsupported field type.");
                return null;
            case 10:
                y(2);
                r51 a = az0.c.a(cls);
                y90 d = a.d();
                e(d, a, q00Var);
                a.b(d);
                return d;
            case 11:
                return g();
            case 12:
                y(0);
                return Integer.valueOf(xiVar.v());
            case 13:
                y(0);
                return Integer.valueOf(xiVar.i());
            case 14:
                y(5);
                return Integer.valueOf(xiVar.o());
            case 15:
                y(1);
                return Long.valueOf(xiVar.p());
            case 16:
                y(0);
                return Integer.valueOf(xiVar.q());
            case 17:
                y(0);
                return Long.valueOf(xiVar.r());
        }
    }

    public void l(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = xiVar.v();
            if ((v & 3) != 0) {
                throw new if0("Failed to parse the message.");
            }
            int b = xiVar.b() + v;
            do {
                ((bz0) cf0Var).add(Integer.valueOf(xiVar.j()));
            } while (xiVar.b() < b);
            return;
        }
        if (i != 5) {
            throw if0.b();
        }
        do {
            ((bz0) cf0Var).add(Integer.valueOf(xiVar.j()));
            if (xiVar.c()) {
                return;
            } else {
                u = xiVar.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public void m(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((bz0) cf0Var).add(Long.valueOf(xiVar.k()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int v = xiVar.v();
        if ((v & 7) != 0) {
            throw new if0("Failed to parse the message.");
        }
        int b = xiVar.b() + v;
        do {
            ((bz0) cf0Var).add(Long.valueOf(xiVar.k()));
        } while (xiVar.b() < b);
    }

    public void n(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = xiVar.v();
            if ((v & 3) != 0) {
                throw new if0("Failed to parse the message.");
            }
            int b = xiVar.b() + v;
            do {
                ((bz0) cf0Var).add(Float.valueOf(xiVar.l()));
            } while (xiVar.b() < b);
            return;
        }
        if (i != 5) {
            throw if0.b();
        }
        do {
            ((bz0) cf0Var).add(Float.valueOf(xiVar.l()));
            if (xiVar.c()) {
                return;
            } else {
                u = xiVar.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public void o(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Integer.valueOf(xiVar.m()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Integer.valueOf(xiVar.m()));
        } while (xiVar.b() < b);
        x(b);
    }

    public void p(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Long.valueOf(xiVar.n()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Long.valueOf(xiVar.n()));
        } while (xiVar.b() < b);
        x(b);
    }

    public void q(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int v = xiVar.v();
            if ((v & 3) != 0) {
                throw new if0("Failed to parse the message.");
            }
            int b = xiVar.b() + v;
            do {
                ((bz0) cf0Var).add(Integer.valueOf(xiVar.o()));
            } while (xiVar.b() < b);
            return;
        }
        if (i != 5) {
            throw if0.b();
        }
        do {
            ((bz0) cf0Var).add(Integer.valueOf(xiVar.o()));
            if (xiVar.c()) {
                return;
            } else {
                u = xiVar.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public void r(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((bz0) cf0Var).add(Long.valueOf(xiVar.p()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int v = xiVar.v();
        if ((v & 7) != 0) {
            throw new if0("Failed to parse the message.");
        }
        int b = xiVar.b() + v;
        do {
            ((bz0) cf0Var).add(Long.valueOf(xiVar.p()));
        } while (xiVar.b() < b);
    }

    public void s(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Integer.valueOf(xiVar.q()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Integer.valueOf(xiVar.q()));
        } while (xiVar.b() < b);
        x(b);
    }

    public void t(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Long.valueOf(xiVar.r()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Long.valueOf(xiVar.r()));
        } while (xiVar.b() < b);
        x(b);
    }

    public void u(cf0 cf0Var, boolean z) {
        String s;
        int u;
        xi xiVar = (xi) this.d;
        if ((this.a & 7) != 2) {
            throw if0.b();
        }
        do {
            if (z) {
                y(2);
                s = xiVar.t();
            } else {
                y(2);
                s = xiVar.s();
            }
            ((bz0) cf0Var).add(s);
            if (xiVar.c()) {
                return;
            } else {
                u = xiVar.u();
            }
        } while (u == this.a);
        this.c = u;
    }

    public void v(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Integer.valueOf(xiVar.v()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Integer.valueOf(xiVar.v()));
        } while (xiVar.b() < b);
        x(b);
    }

    public void w(cf0 cf0Var) {
        int u;
        xi xiVar = (xi) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((bz0) cf0Var).add(Long.valueOf(xiVar.w()));
                if (xiVar.c()) {
                    return;
                } else {
                    u = xiVar.u();
                }
            } while (u == this.a);
            this.c = u;
            return;
        }
        if (i != 2) {
            throw if0.b();
        }
        int b = xiVar.b() + xiVar.v();
        do {
            ((bz0) cf0Var).add(Long.valueOf(xiVar.w()));
        } while (xiVar.b() < b);
        x(b);
    }

    public void x(int i) {
        if (((xi) this.d).b() != i) {
            throw if0.e();
        }
    }

    public void y(int i) {
        if ((this.a & 7) != i) {
            throw if0.b();
        }
    }

    public boolean z() {
        int i;
        xi xiVar = (xi) this.d;
        if (xiVar.c() || (i = this.a) == this.b) {
            return false;
        }
        return xiVar.x(i);
    }
}
