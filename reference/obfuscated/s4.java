package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class s4 extends x4 {
    public final /* synthetic */ io1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ fn0 f;
    public final /* synthetic */ Activity g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(io1 io1Var, int i, int i2, Context context, fn0 fn0Var, Activity activity) {
        super("Interstitial");
        this.b = io1Var;
        this.c = i;
        this.d = i2;
        this.e = context;
        this.f = fn0Var;
        this.g = activity;
    }

    @Override // defpackage.x4
    public final void d(boolean z) {
        z4.g(this.e);
        fn0 fn0Var = this.f;
        if (z) {
            z4.h.postDelayed(new p4(1, this.g, fn0Var), 450L);
        } else {
            fn0Var.run();
        }
    }

    @Override // defpackage.x4
    public final void e() {
        ((SharedPreferences) this.b.q).edit().putInt("ad_actions_last_interstitial", this.c).putInt("last_interstitial_session", this.d).putLong("last_interstitial_time", System.currentTimeMillis()).apply();
    }
}
