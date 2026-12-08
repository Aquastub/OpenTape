package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class z31 implements yc1, xc1 {
    public static final TreeMap x = new TreeMap();
    public final int p;
    public volatile String q;
    public final long[] r;
    public final double[] s;
    public final String[] t;
    public final byte[][] u;
    public final int[] v;
    public int w;

    public z31(int i) {
        this.p = i;
        int i2 = i + 1;
        this.v = new int[i2];
        this.r = new long[i2];
        this.s = new double[i2];
        this.t = new String[i2];
        this.u = new byte[i2][];
    }

    public static final z31 j(int i, String str) {
        TreeMap treeMap = x;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry == null) {
                z31 z31Var = new z31(i);
                z31Var.q = str;
                z31Var.w = i;
                return z31Var;
            }
            treeMap.remove(ceilingEntry.getKey());
            z31 z31Var2 = (z31) ceilingEntry.getValue();
            z31Var2.getClass();
            z31Var2.q = str;
            z31Var2.w = i;
            return z31Var2;
        }
    }

    @Override // defpackage.xc1
    public final void a0(int i, String str) {
        str.getClass();
        this.v[i] = 4;
        this.t[i] = str;
    }

    @Override // defpackage.yc1
    public final String g() {
        String str = this.q;
        if (str != null) {
            return str;
        }
        t0.o("Required value was null.");
        return null;
    }

    @Override // defpackage.yc1
    public final void i(xc1 xc1Var) {
        int i = this.w;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.v[i2];
            if (i3 == 1) {
                xc1Var.y0(i2);
            } else if (i3 == 2) {
                xc1Var.j0(i2, this.r[i2]);
            } else if (i3 == 3) {
                xc1Var.x(i2, this.s[i2]);
            } else if (i3 == 4) {
                String str = this.t[i2];
                if (str == null) {
                    t0.k("Required value was null.");
                    return;
                }
                xc1Var.a0(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.u[i2];
                if (bArr == null) {
                    t0.k("Required value was null.");
                    return;
                }
                xc1Var.l0(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.xc1
    public final void j0(int i, long j) {
        this.v[i] = 2;
        this.r[i] = j;
    }

    public final void k() {
        TreeMap treeMap = x;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.p), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.xc1
    public final void l0(int i, byte[] bArr) {
        this.v[i] = 5;
        this.u[i] = bArr;
    }

    @Override // defpackage.xc1
    public final void x(int i, double d) {
        this.v[i] = 3;
        this.s[i] = d;
    }

    @Override // defpackage.xc1
    public final void y0(int i) {
        this.v[i] = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
