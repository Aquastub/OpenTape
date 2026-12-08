package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class uv implements Executor {
    public static final uv p;
    public static final /* synthetic */ uv[] q;

    static {
        uv uvVar = new uv("INSTANCE", 0);
        p = uvVar;
        q = new uv[]{uvVar};
    }

    public static uv valueOf(String str) {
        return (uv) Enum.valueOf(uv.class, str);
    }

    public static uv[] values() {
        return (uv[]) q.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
