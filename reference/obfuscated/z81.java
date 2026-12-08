package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class z81 {
    private final v31 database;
    private final AtomicBoolean lock;
    private final dj0 stmt$delegate;

    public z81(v31 v31Var) {
        v31Var.getClass();
        this.database = v31Var;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = new jd1(new i10(this, 6));
    }

    public zc1 acquire() {
        assertNotMainThread();
        if (this.lock.compareAndSet(false, true)) {
            return (zc1) this.stmt$delegate.getValue();
        }
        return this.database.compileStatement(createQuery());
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(zc1 zc1Var) {
        zc1Var.getClass();
        if (zc1Var == ((zc1) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}
