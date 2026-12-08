package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class sv implements Executor {
    public static final sv p;
    public static final /* synthetic */ sv[] q;

    static {
        sv svVar = new sv("INSTANCE", 0);
        p = svVar;
        q = new sv[]{svVar};
    }

    public static sv valueOf(String str) {
        return (sv) Enum.valueOf(sv.class, str);
    }

    public static sv[] values() {
        return (sv[]) q.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
