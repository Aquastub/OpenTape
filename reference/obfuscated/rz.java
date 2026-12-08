package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rz implements Runnable, Comparable, gw {
    private volatile Object _heap;
    public long p;
    public int q = -1;

    public rz(long j) {
        this.p = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.p - ((rz) obj).p;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // defpackage.gw
    public final void e() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                my myVar = kr1.b;
                if (obj == myVar) {
                    return;
                }
                sz szVar = obj instanceof sz ? (sz) obj : null;
                if (szVar != null) {
                    synchronized (szVar) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof jf1 ? (jf1) obj2 : null) != null) {
                            szVar.b(this.q);
                        }
                    }
                }
                this._heap = myVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int g(long j, sz szVar, tz tzVar) {
        synchronized (this) {
            if (this._heap == kr1.b) {
                return 2;
            }
            synchronized (szVar) {
                try {
                    rz[] rzVarArr = szVar.a;
                    rz rzVar = rzVarArr != null ? rzVarArr[0] : null;
                    if (tz.w.get(tzVar) == 1) {
                        return 1;
                    }
                    if (rzVar == null) {
                        szVar.c = j;
                    } else {
                        long j2 = rzVar.p;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - szVar.c > 0) {
                            szVar.c = j;
                        }
                    }
                    long j3 = this.p;
                    long j4 = szVar.c;
                    if (j3 - j4 < 0) {
                        this.p = j4;
                    }
                    szVar.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void h(sz szVar) {
        if (this._heap != kr1.b) {
            this._heap = szVar;
        } else {
            t0.k("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.p + ']';
    }
}
