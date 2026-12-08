package defpackage;

import android.content.Context;
import android.media.AudioTrack;
import android.net.Uri;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class tn1 {
    public final Context a;
    public final Uri b;
    public final vn1 c;
    public volatile boolean d;
    public Thread e;
    public volatile AudioTrack f;

    public tn1(Context context, Uri uri, vn1 vn1Var) {
        this.a = context.getApplicationContext();
        this.b = uri;
        this.c = vn1Var;
    }

    public static long a(AudioTrack audioTrack, long j, int i) {
        if (audioTrack != null && i > 0) {
            try {
                long playbackHeadPosition = j - (audioTrack.getPlaybackHeadPosition() & 4294967295L);
                if (playbackHeadPosition > 0) {
                    return (playbackHeadPosition * 1000000) / i;
                }
            } catch (IllegalStateException unused) {
            }
        }
        return 0L;
    }
}
