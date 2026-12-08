package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class h61 {
    public static final f61 a = new f61(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(f61 f61Var) {
        f61Var.getClass();
        if (f61Var.f != null || f61Var.g != null) {
            t0.k("Failed requirement.");
            return;
        }
        if (f61Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        f61 f61Var2 = a;
        f61 f61Var3 = (f61) atomicReference.getAndSet(f61Var2);
        if (f61Var3 == f61Var2) {
            return;
        }
        int i = f61Var3 != null ? f61Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(f61Var3);
            return;
        }
        f61Var.f = f61Var3;
        f61Var.b = 0;
        f61Var.c = i + 8192;
        atomicReference.set(f61Var);
    }

    public static final f61 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        f61 f61Var = a;
        f61 f61Var2 = (f61) atomicReference.getAndSet(f61Var);
        if (f61Var2 == f61Var) {
            return new f61();
        }
        if (f61Var2 == null) {
            atomicReference.set(null);
            return new f61();
        }
        atomicReference.set(f61Var2.f);
        f61Var2.f = null;
        f61Var2.c = 0;
        return f61Var2;
    }
}
