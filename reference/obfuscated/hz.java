package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class hz extends z81 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz(v31 v31Var) {
        super(v31Var);
        v31Var.getClass();
    }

    public abstract void bind(zc1 zc1Var, Object obj);

    public final void insert(Iterable<Object> iterable) {
        iterable.getClass();
        zc1 acquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                bind(acquire, it.next());
                acquire.X();
            }
        } finally {
            release(acquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        zc1 acquire = acquire();
        try {
            bind(acquire, obj);
            return acquire.X();
        } finally {
            release(acquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> collection) {
        collection.getClass();
        zc1 acquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    gj.u0();
                    throw null;
                }
                bind(acquire, obj);
                jArr[i] = acquire.X();
                i = i2;
            }
            release(acquire);
            return jArr;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] objArr) {
        objArr.getClass();
        zc1 acquire = acquire();
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                try {
                    bind(acquire, objArr[i2]);
                    lArr[i] = Long.valueOf(acquire.X());
                    i++;
                    i2 = i3;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
            release(acquire);
            return lArr;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> collection) {
        collection.getClass();
        zc1 acquire = acquire();
        try {
            rk0 p = xc.p();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(acquire, it.next());
                p.add(Long.valueOf(acquire.X()));
            }
            rk0 k = xc.k(p);
            release(acquire);
            return k;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final void insert(Object[] objArr) {
        objArr.getClass();
        zc1 acquire = acquire();
        try {
            for (Object obj : objArr) {
                bind(acquire, obj);
                acquire.X();
            }
        } finally {
            release(acquire);
        }
    }

    public final void insert(Object obj) {
        zc1 acquire = acquire();
        try {
            bind(acquire, obj);
            acquire.X();
        } finally {
            release(acquire);
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] objArr) {
        objArr.getClass();
        zc1 acquire = acquire();
        try {
            rk0 p = xc.p();
            for (Object obj : objArr) {
                bind(acquire, obj);
                p.add(Long.valueOf(acquire.X()));
            }
            rk0 k = xc.k(p);
            release(acquire);
            return k;
        } catch (Throwable th) {
            release(acquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> collection) {
        collection.getClass();
        zc1 acquire = acquire();
        Iterator<Object> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i = 0; i < size; i++) {
                bind(acquire, it.next());
                lArr[i] = Long.valueOf(acquire.X());
            }
            return lArr;
        } finally {
            release(acquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] objArr) {
        objArr.getClass();
        zc1 acquire = acquire();
        try {
            long[] jArr = new long[objArr.length];
            int length = objArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                bind(acquire, objArr[i]);
                jArr[i2] = acquire.X();
                i++;
                i2 = i3;
            }
            return jArr;
        } finally {
            release(acquire);
        }
    }
}
