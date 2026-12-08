package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.owner.tapee.TapeeApp;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class t4 extends x4 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ fy0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(Context context, AtomicBoolean atomicBoolean, fy0 fy0Var) {
        super("Rewarded");
        this.b = context;
        this.c = atomicBoolean;
        this.d = fy0Var;
    }

    @Override // defpackage.x4
    public final void d(boolean z) {
        z4.h(this.b);
        if (z) {
            ((SharedPreferences) TapeeApp.v.q).edit().putLong("last_rewarded_time", System.currentTimeMillis()).apply();
        }
        if (z && this.c.get()) {
            io1 io1Var = TapeeApp.v;
            long[] E = io1Var.E();
            StringBuilder sb = new StringBuilder();
            for (int max = Math.max(0, E.length - 2); max < E.length; max++) {
                sb.append(E[max]);
                sb.append(',');
            }
            sb.append(System.currentTimeMillis());
            ((SharedPreferences) io1Var.q).edit().putString("rewarded_earned_times", sb.toString()).apply();
            this.d.run();
        }
    }
}
