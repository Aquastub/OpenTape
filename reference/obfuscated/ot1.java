package defpackage;

import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: classes2.dex */
public final class ot1 implements ht1 {
    public static ot1 e;
    public float a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public final hz0 b;
    public kt1 c;
    public gt1 d;

    public ot1(hz0 hz0Var, hz0 hz0Var2) {
        this.b = hz0Var2;
    }

    public static ot1 b() {
        if (e == null) {
            e = new ot1(new hz0(27), new hz0(26));
        }
        return e;
    }

    @Override // defpackage.ht1
    public final void a(boolean z) {
        if (z) {
            vh1.f.getClass();
            vh1.b();
            return;
        }
        vh1.f.getClass();
        Handler handler = vh1.h;
        if (handler != null) {
            handler.removeCallbacks(vh1.j);
            vh1.h = null;
        }
    }
}
