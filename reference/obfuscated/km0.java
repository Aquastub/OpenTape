package defpackage;

import android.media.MediaPlayer;
import com.owner.tapee.Onboarding.LoopingVideoView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km0 implements MediaPlayer.OnInfoListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ km0(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = this.p;
        Object obj = this.q;
        switch (i3) {
            case 0:
                LoopingVideoView loopingVideoView = (LoopingVideoView) obj;
                if (i != 3) {
                    int i4 = LoopingVideoView.x;
                    break;
                } else {
                    loopingVideoView.w = true;
                    Runnable runnable = loopingVideoView.t;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            default:
                xo0 xo0Var = (xo0) obj;
                if (i == 3) {
                    xo0Var.d.setVisibility(8);
                    break;
                }
                break;
        }
        return false;
    }
}
