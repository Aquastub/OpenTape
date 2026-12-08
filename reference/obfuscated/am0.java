package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class am0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(am0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(am0.class, "_state$volatile");
    public static final my g = new my("REMOVE_FROZEN", 2);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    public am0(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            t0.o("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        t0.o("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.b;
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                am0 am0Var = this;
                if (f.compareAndSet(am0Var, j, ((-1152921503533105153L) & j) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    am0 am0Var2 = am0Var;
                    while ((atomicLongFieldUpdater.get(am0Var2) & 1152921504606846976L) != 0) {
                        am0Var2 = am0Var2.c();
                        AtomicReferenceArray atomicReferenceArray2 = am0Var2.d;
                        int i4 = am0Var2.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof zl0) && ((zl0) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            am0Var2 = null;
                        }
                        if (am0Var2 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = am0Var;
            } else {
                int i5 = this.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            am0 am0Var = this;
            if (atomicLongFieldUpdater.compareAndSet(am0Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = am0Var;
        }
    }

    public final am0 c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        am0 am0Var;
        while (true) {
            atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                am0Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            am0Var = this;
            if (atomicLongFieldUpdater.compareAndSet(am0Var, j, j2)) {
                j = j2;
                break;
            }
            this = am0Var;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            am0 am0Var2 = (am0) atomicReferenceFieldUpdater.get(am0Var);
            if (am0Var2 != null) {
                return am0Var2;
            }
            am0 am0Var3 = new am0(am0Var.a * 2, am0Var.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = am0Var.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = am0Var.d.get(i4);
                if (obj == null) {
                    obj = new zl0(i);
                }
                am0Var3.d.set(am0Var3.c & i, obj);
                i++;
            }
            atomicLongFieldUpdater.set(am0Var3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(am0Var, null, am0Var3) && atomicReferenceFieldUpdater.get(am0Var) == null) {
            }
        }
    }

    public final Object d() {
        am0 am0Var = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(am0Var);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = am0Var.c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) == i3) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = am0Var.d;
            Object obj = atomicReferenceArray.get(i3);
            boolean z = am0Var.b;
            if (obj == null) {
                if (z) {
                    break;
                }
            } else {
                if (obj instanceof zl0) {
                    break;
                }
                long j2 = (i + 1) & 1073741823;
                if (f.compareAndSet(am0Var, j, (j & (-1073741824)) | j2)) {
                    atomicReferenceArray.set(i3, null);
                    return obj;
                }
                am0Var = this;
                if (z) {
                    while (true) {
                        long j3 = atomicLongFieldUpdater.get(am0Var);
                        int i4 = (int) (j3 & 1073741823);
                        if ((j3 & 1152921504606846976L) != 0) {
                            am0Var = am0Var.c();
                        } else {
                            am0 am0Var2 = am0Var;
                            if (f.compareAndSet(am0Var2, j3, (j3 & (-1073741824)) | j2)) {
                                am0Var2.d.set(i4 & am0Var2.c, null);
                                am0Var = null;
                            } else {
                                am0Var = am0Var2;
                            }
                        }
                        if (am0Var == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
