package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ke1 {
    public static final ke1 h = new ke1(new u70(new bl1(fo.s(new StringBuilder(), cl1.f, " TaskRunner"), true)));
    public static final Logger i;
    public final u70 a;
    public boolean c;
    public long d;
    public int b = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ab g = new ab(this, 13);

    static {
        Logger logger = Logger.getLogger(ke1.class.getName());
        logger.getClass();
        i = logger;
    }

    public ke1(u70 u70Var) {
        this.a = u70Var;
    }

    public static final void a(ke1 ke1Var, fe1 fe1Var) {
        byte[] bArr = cl1.a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(fe1Var.a);
        try {
            long a = fe1Var.a();
            synchronized (ke1Var) {
                ke1Var.b(fe1Var, a);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (ke1Var) {
                ke1Var.b(fe1Var, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(fe1 fe1Var, long j) {
        byte[] bArr = cl1.a;
        je1 je1Var = fe1Var.c;
        je1Var.getClass();
        if (je1Var.d != fe1Var) {
            t0.o("Check failed.");
            return;
        }
        boolean z = je1Var.f;
        je1Var.f = false;
        je1Var.d = null;
        this.e.remove(je1Var);
        if (j != -1 && !z && !je1Var.c) {
            je1Var.d(fe1Var, j, true);
        }
        if (je1Var.e.isEmpty()) {
            return;
        }
        this.f.add(je1Var);
    }

    public final fe1 c() {
        long j;
        fe1 fe1Var;
        boolean z;
        byte[] bArr = cl1.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long nanoTime = System.nanoTime();
            int size = arrayList.size();
            long j2 = Long.MAX_VALUE;
            int i2 = 0;
            fe1 fe1Var2 = null;
            while (true) {
                if (i2 >= size) {
                    j = nanoTime;
                    fe1Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                fe1 fe1Var3 = (fe1) ((je1) obj).e.get(0);
                j = nanoTime;
                fe1Var = null;
                long max = Math.max(0L, fe1Var3.d - j);
                if (max > 0) {
                    j2 = Math.min(max, j2);
                } else {
                    if (fe1Var2 != null) {
                        z = true;
                        break;
                    }
                    fe1Var2 = fe1Var3;
                }
                nanoTime = j;
            }
            ArrayList arrayList2 = this.e;
            if (fe1Var2 != null) {
                byte[] bArr2 = cl1.a;
                fe1Var2.d = -1L;
                je1 je1Var = fe1Var2.c;
                je1Var.getClass();
                je1Var.e.remove(fe1Var2);
                arrayList.remove(je1Var);
                je1Var.d = fe1Var2;
                arrayList2.add(je1Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    ab abVar = this.g;
                    abVar.getClass();
                    ((ThreadPoolExecutor) this.a.q).execute(abVar);
                }
                return fe1Var2;
            }
            if (this.c) {
                if (j2 >= this.d - j) {
                    return fe1Var;
                }
                notify();
                return fe1Var;
            }
            this.c = true;
            this.d = j + j2;
            try {
                try {
                    long j3 = j2 / 1000000;
                    long j4 = j2 - (1000000 * j3);
                    if (j3 > 0 || j2 > 0) {
                        wait(j3, (int) j4);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((je1) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        je1 je1Var2 = (je1) arrayList.get(size3);
                        je1Var2.b();
                        if (je1Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
            } finally {
                this.c = false;
            }
        }
    }

    public final void d(je1 je1Var) {
        je1Var.getClass();
        byte[] bArr = cl1.a;
        if (je1Var.d == null) {
            boolean isEmpty = je1Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (isEmpty) {
                arrayList.remove(je1Var);
            } else {
                arrayList.getClass();
                if (!arrayList.contains(je1Var)) {
                    arrayList.add(je1Var);
                }
            }
        }
        if (this.c) {
            notify();
            return;
        }
        ab abVar = this.g;
        abVar.getClass();
        ((ThreadPoolExecutor) this.a.q).execute(abVar);
    }

    public final je1 e() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new je1(this, ev.m(i2, "Q"));
    }
}
