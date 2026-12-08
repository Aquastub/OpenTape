package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class kt1 extends ContentObserver {
    public final Context a;
    public final AudioManager b;
    public final hz0 c;
    public final ot1 d;
    public float e;

    public kt1(Handler handler, Context context, hz0 hz0Var, ot1 ot1Var) {
        super(handler);
        this.a = context;
        this.b = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.c = hz0Var;
        this.d = ot1Var;
    }

    public final float a() {
        AudioManager audioManager = this.b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        this.c.getClass();
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = streamVolume / streamMaxVolume;
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public final void b() {
        float f = this.e;
        ot1 ot1Var = this.d;
        ot1Var.a = f;
        if (ot1Var.d == null) {
            ot1Var.d = gt1.c;
        }
        Iterator it = Collections.unmodifiableCollection(ot1Var.d.b).iterator();
        while (it.hasNext()) {
            a4 a4Var = ((zs1) it.next()).e;
            wa.F.f(a4Var.e(), "setDeviceVolume", Float.valueOf(f), a4Var.a);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        float a = a();
        if (a != this.e) {
            this.e = a;
            b();
        }
    }
}
