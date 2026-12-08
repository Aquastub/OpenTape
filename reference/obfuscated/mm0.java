package defpackage;

import android.media.MediaPlayer;
import android.util.Log;
import com.owner.tapee.Onboarding.LoopingVideoView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm0 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ mm0(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = this.p;
        Object obj = this.q;
        switch (i3) {
            case 0:
                int i4 = LoopingVideoView.x;
                Log.w("OnboardingVideo", "video error what=" + i + " extra=" + i2);
                ((LoopingVideoView) obj).c();
                break;
            default:
                Log.w("ExportPlayer", "Riproduzione fallita (what=" + i + ", extra=" + i2 + ")");
                ((xo0) obj).a();
                break;
        }
        return true;
    }
}
