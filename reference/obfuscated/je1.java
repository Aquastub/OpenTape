package defpackage;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class je1 {
    public final ke1 a;
    public final String b;
    public boolean c;
    public fe1 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public je1(ke1 ke1Var, String str) {
        this.a = ke1Var;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = cl1.a;
        synchronized (this.a) {
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final boolean b() {
        fe1 fe1Var = this.d;
        if (fe1Var != null && fe1Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((fe1) arrayList.get(size)).b) {
                fe1 fe1Var2 = (fe1) arrayList.get(size);
                ke1 ke1Var = ke1.h;
                if (ke1.i.isLoggable(Level.FINE)) {
                    us1.e(fe1Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(fe1 fe1Var, long j) {
        fe1Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (d(fe1Var, j, false)) {
                    this.a.d(this);
                }
            } else if (fe1Var.b) {
                ke1 ke1Var = ke1.h;
                if (ke1.i.isLoggable(Level.FINE)) {
                    us1.e(fe1Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                ke1 ke1Var2 = ke1.h;
                if (ke1.i.isLoggable(Level.FINE)) {
                    us1.e(fe1Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(fe1 fe1Var, long j, boolean z) {
        fe1Var.getClass();
        je1 je1Var = fe1Var.c;
        if (je1Var != this) {
            if (je1Var != null) {
                t0.o("task is in multiple queues");
                return false;
            }
            fe1Var.c = this;
        }
        long nanoTime = System.nanoTime();
        long j2 = nanoTime + j;
        ArrayList arrayList = this.e;
        int indexOf = arrayList.indexOf(fe1Var);
        if (indexOf != -1) {
            if (fe1Var.d <= j2) {
                ke1 ke1Var = ke1.h;
                if (ke1.i.isLoggable(Level.FINE)) {
                    us1.e(fe1Var, this, "already scheduled");
                    return false;
                }
            }
            arrayList.remove(indexOf);
        }
        fe1Var.d = j2;
        ke1 ke1Var2 = ke1.h;
        if (ke1.i.isLoggable(Level.FINE)) {
            us1.e(fe1Var, this, z ? "run again after ".concat(us1.z(j2 - nanoTime)) : "scheduled after ".concat(us1.z(j2 - nanoTime)));
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (((fe1) obj).d - nanoTime > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = arrayList.size();
        }
        arrayList.add(i, fe1Var);
        return i == 0;
    }

    public final void e() {
        byte[] bArr = cl1.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
