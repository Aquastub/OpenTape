package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cc0 extends fe1 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc0(Object obj, String str, int i, Object obj2) {
        super(str, true);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.fe1
    public final long a() {
        int i;
        long a;
        qc0[] qc0VarArr;
        switch (this.e) {
            case 0:
                jc0 jc0Var = (jc0) this.f;
                jc0Var.p.a(jc0Var, (g81) ((w11) this.g).p);
                return -1L;
            case 1:
                try {
                    ((jc0) this.f).p.b((qc0) this.g);
                } catch (IOException e) {
                    mw0 mw0Var = mw0.a;
                    mw0 mw0Var2 = mw0.a;
                    String str = "Http2Connection.Listener failure for " + ((jc0) this.f).r;
                    mw0Var2.getClass();
                    mw0.i(4, str, e);
                    try {
                        ((qc0) this.g).c(2, e);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                ec0 ec0Var = (ec0) this.f;
                g81 g81Var = (g81) this.g;
                w11 w11Var = new w11();
                jc0 jc0Var2 = ec0Var.q;
                synchronized (jc0Var2.L) {
                    synchronized (jc0Var2) {
                        try {
                            g81 g81Var2 = jc0Var2.F;
                            g81 g81Var3 = new g81();
                            g81Var2.getClass();
                            i = 0;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & g81Var2.a) != 0) {
                                    g81Var3.b(i2, g81Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & g81Var.a) != 0) {
                                    g81Var3.b(i3, g81Var.b[i3]);
                                }
                            }
                            w11Var.p = g81Var3;
                            a = g81Var3.a() - g81Var2.a();
                            if (a != 0 && !jc0Var2.q.isEmpty()) {
                                qc0VarArr = (qc0[]) jc0Var2.q.values().toArray(new qc0[0]);
                                g81 g81Var4 = (g81) w11Var.p;
                                g81Var4.getClass();
                                jc0Var2.F = g81Var4;
                                jc0Var2.y.c(new cc0(jc0Var2, jc0Var2.r + " onSettings", i, w11Var), 0L);
                            }
                            qc0VarArr = null;
                            g81 g81Var42 = (g81) w11Var.p;
                            g81Var42.getClass();
                            jc0Var2.F = g81Var42;
                            jc0Var2.y.c(new cc0(jc0Var2, jc0Var2.r + " onSettings", i, w11Var), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        jc0Var2.L.g((g81) w11Var.p);
                    } catch (IOException e2) {
                        jc0Var2.g(2, 2, e2);
                    }
                }
                if (qc0VarArr != null) {
                    int length = qc0VarArr.length;
                    while (i < length) {
                        qc0 qc0Var = qc0VarArr[i];
                        synchronized (qc0Var) {
                            qc0Var.f += a;
                            if (a > 0) {
                                qc0Var.notifyAll();
                            }
                        }
                        i++;
                    }
                }
                return -1L;
        }
    }
}
