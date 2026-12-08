package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class v31 {
    public static final u31 Companion = new u31();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private xa autoCloser;
    private final Map<String, Object> backingFieldMap;
    private wc1 internalOpenHelper;
    private Executor internalQueryExecutor;
    private Executor internalTransactionExecutor;
    protected List<? extends oi> mCallbacks;
    protected volatile uc1 mDatabase;
    private final Map<Class<?>, Object> typeConverters;
    private boolean writeAheadLoggingEnabled;
    private final lf0 invalidationTracker = createInvalidationTracker();
    private Map<Class<Object>, Object> autoMigrationSpecs = new LinkedHashMap();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    public v31() {
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        synchronizedMap.getClass();
        this.backingFieldMap = synchronizedMap;
        this.typeConverters = new LinkedHashMap();
    }

    public static /* synthetic */ Cursor query$default(v31 v31Var, yc1 yc1Var, CancellationSignal cancellationSignal, int i, Object obj) {
        if (obj != null) {
            b20.h("Super calls with default arguments not supported in this target, function: query");
            return null;
        }
        if ((i & 2) != 0) {
            cancellationSignal = null;
        }
        return v31Var.query(yc1Var, cancellationSignal);
    }

    public final void a() {
        assertNotMainThread();
        uc1 g = ((y70) getOpenHelper()).g();
        getInvalidationTracker().c(g);
        if (g.F0()) {
            g.E();
        } else {
            g.r();
        }
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime_release()) {
            t0.o("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inTransaction() || this.suspendingTransactionId.get() == null) {
            return;
        }
        t0.o("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void b() {
        ((y70) getOpenHelper()).g().H();
        if (inTransaction()) {
            return;
        }
        lf0 invalidationTracker = getInvalidationTracker();
        if (invalidationTracker.e.compareAndSet(false, true)) {
            invalidationTracker.a.getQueryExecutor().execute(invalidationTracker.l);
        }
    }

    public void beginTransaction() {
        assertNotMainThread();
        a();
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
            writeLock.getClass();
            writeLock.lock();
            try {
                getInvalidationTracker().getClass();
                ((y70) getOpenHelper()).close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public zc1 compileStatement(String str) {
        str.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return ((y70) getOpenHelper()).g().d0(str);
    }

    public abstract lf0 createInvalidationTracker();

    public abstract wc1 createOpenHelper(sr srVar);

    public void endTransaction() {
        b();
    }

    public final Map<Class<Object>, Object> getAutoMigrationSpecs() {
        return this.autoMigrationSpecs;
    }

    public List<rq0> getAutoMigrations(Map<Class<Object>, Object> map) {
        map.getClass();
        return xy.p;
    }

    public final Map<String, Object> getBackingFieldMap() {
        return this.backingFieldMap;
    }

    public final Lock getCloseLock$room_runtime_release() {
        ReentrantReadWriteLock.ReadLock readLock = this.readWriteLock.readLock();
        readLock.getClass();
        return readLock;
    }

    public lf0 getInvalidationTracker() {
        return this.invalidationTracker;
    }

    public wc1 getOpenHelper() {
        wc1 wc1Var = this.internalOpenHelper;
        if (wc1Var != null) {
            return wc1Var;
        }
        ef0.J0("internalOpenHelper");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        ef0.J0("internalQueryExecutor");
        throw null;
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return az.p;
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return yy.p;
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        ef0.J0("internalTransactionExecutor");
        throw null;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        cls.getClass();
        return (T) this.typeConverters.get(cls);
    }

    public boolean inTransaction() {
        return ((y70) getOpenHelper()).g().A0();
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0181 A[LOOP:5: B:63:0x014d->B:77:0x0181, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void init(defpackage.sr r12) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v31.init(sr):void");
    }

    public void internalInitInvalidationTracker(uc1 uc1Var) {
        uc1Var.getClass();
        lf0 invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        synchronized (invalidationTracker.k) {
            if (invalidationTracker.f) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            uc1Var.u("PRAGMA temp_store = MEMORY;");
            uc1Var.u("PRAGMA recursive_triggers='ON';");
            uc1Var.u("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            invalidationTracker.c(uc1Var);
            invalidationTracker.g = uc1Var.d0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            invalidationTracker.f = true;
        }
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        uc1 uc1Var = this.mDatabase;
        return ef0.J(uc1Var != null ? Boolean.valueOf(uc1Var.isOpen()) : null, Boolean.TRUE);
    }

    public final boolean isOpenInternal() {
        uc1 uc1Var = this.mDatabase;
        return uc1Var != null && uc1Var.isOpen();
    }

    public Cursor query(yc1 yc1Var, CancellationSignal cancellationSignal) {
        yc1Var.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return cancellationSignal != null ? ((y70) getOpenHelper()).g().k0(yc1Var, cancellationSignal) : ((y70) getOpenHelper()).g().t(yc1Var);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        callable.getClass();
        beginTransaction();
        try {
            V call = callable.call();
            setTransactionSuccessful();
            return call;
        } finally {
            endTransaction();
        }
    }

    public final void setAutoMigrationSpecs(Map<Class<Object>, Object> map) {
        map.getClass();
        this.autoMigrationSpecs = map;
    }

    public void setTransactionSuccessful() {
        ((y70) getOpenHelper()).g().D();
    }

    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    public static /* synthetic */ void getMDatabase$annotations() {
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isOpenInternal$annotations() {
    }

    public void runInTransaction(Runnable runnable) {
        runnable.getClass();
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public Cursor query(String str, Object[] objArr) {
        str.getClass();
        return ((y70) getOpenHelper()).g().t(new n8(24, str, objArr));
    }

    public final Cursor query(yc1 yc1Var) {
        yc1Var.getClass();
        return query$default(this, yc1Var, null, 2, null);
    }
}
