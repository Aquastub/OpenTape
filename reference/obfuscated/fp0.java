package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.util.Log;
import android.view.Surface;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fp0 extends lo0 {
    public final Context B;
    public final Uri C;
    public MediaExtractor D;
    public int E;
    public ep0 F;
    public MediaFormat G;
    public final long H;
    public vn1 I;
    public MediaCodec J;
    public final cn0 K;
    public final Object L;
    public volatile long M;
    public long N;
    public volatile int O;

    public fp0(so0 so0Var, u70 u70Var, Context context, Uri uri, long j, cn0 cn0Var) {
        super(so0Var, u70Var);
        this.E = -1;
        this.H = 0L;
        this.L = new Object();
        this.M = -1L;
        this.N = 0L;
        this.O = 0;
        this.B = context;
        this.C = uri;
        this.H = j;
        this.K = cn0Var;
    }

    public static short j(float f) {
        if (f > 32767.0f) {
            return Short.MAX_VALUE;
        }
        if (f < -32768.0f) {
            return Short.MIN_VALUE;
        }
        return (short) f;
    }

    public static int l(ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        int max = Math.max(1, i2);
        if (max == i3 && i4 == 1) {
            return i;
        }
        ByteBuffer order = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i5 = (i / (max * 2)) / i4;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float f2 = 0.0f;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = ((i7 * i4) + i8) * max * 2;
                if (max == 1) {
                    float f3 = order.getShort(i9);
                    f += f3;
                    f2 += f3;
                } else {
                    float f4 = order.getShort(i9);
                    float f5 = order.getShort(i9 + 2);
                    if (max >= 6) {
                        float f6 = order.getShort(i9 + 4) * 0.7071f;
                        f5 = ((order.getShort(i9 + 10) * 0.7071f) + f6 + f5) * 0.5858f;
                        f4 = ((order.getShort(i9 + 8) * 0.7071f) + f6 + f4) * 0.5858f;
                    }
                    f += f4;
                    f2 += f5;
                }
            }
            float f7 = i4;
            float f8 = f / f7;
            float f9 = f2 / f7;
            if (i3 == 1) {
                order.putShort(i6, j((f8 + f9) * 0.5f));
                i6 += 2;
            } else {
                order.putShort(i6, j(f8));
                order.putShort(i6 + 2, j(f9));
                i6 += 4;
            }
        }
        return i6;
    }

    @Override // defpackage.lo0
    public final int a() {
        return this.O;
    }

    @Override // defpackage.lo0
    public final void e() {
        Context context;
        this.v = -1;
        this.t = false;
        this.u = false;
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.D = mediaExtractor;
        Uri uri = this.C;
        if (uri == null || (context = this.B) == null) {
            b20.l("No video source provided");
            return;
        }
        mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
        int i = 0;
        while (true) {
            if (i < this.D.getTrackCount()) {
                MediaFormat trackFormat = this.D.getTrackFormat(i);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("audio/")) {
                    this.E = i;
                    this.G = trackFormat;
                    this.D.selectTrack(i);
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        if (this.E < 0) {
            b20.l("No audio track found in source video");
            return;
        }
        String string2 = this.G.getString("mime");
        vn1 vn1Var = this.I;
        if ((vn1Var == null || vn1Var.a == 1) && "audio/mp4a-latm".equals(string2)) {
            this.w = null;
            return;
        }
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
            this.J = createDecoderByType;
            createDecoderByType.configure(this.G, (Surface) null, (MediaCrypto) null, 0);
            this.J.start();
            this.w = null;
            StringBuilder v = fo.v("Transcode ", string2, " -> AAC (vintage: ");
            vn1 vn1Var2 = this.I;
            v.append((vn1Var2 == null || vn1Var2.a == 1) ? "NONE" : tg1.B(this.I.a));
            v.append(")");
            Log.d("MediaVideoAudioEncoder", v.toString());
        } catch (Exception e) {
            MediaCodec mediaCodec = this.J;
            if (mediaCodec != null) {
                try {
                    mediaCodec.release();
                } catch (Exception unused) {
                }
                this.J = null;
            }
            throw new IOException(fo.l("No decoder for source audio ", string2), e);
        }
    }

    @Override // defpackage.lo0
    public final void f() {
        k();
        this.F = null;
        MediaCodec mediaCodec = this.J;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.J.release();
            } catch (Exception e) {
                Log.e("MediaVideoAudioEncoder", "decoder release", e);
            }
            this.J = null;
        }
        MediaExtractor mediaExtractor = this.D;
        if (mediaExtractor != null) {
            mediaExtractor.release();
            this.D = null;
        }
        super.f();
    }

    @Override // defpackage.lo0
    public final void g() {
        k();
        if (this.w != null) {
            c(0, this.N, null);
        } else {
            this.t = true;
        }
    }

    @Override // defpackage.lo0
    public final boolean h() {
        super.h();
        if (this.F != null) {
            return false;
        }
        ep0 ep0Var = new ep0(this);
        this.F = ep0Var;
        ep0Var.start();
        return true;
    }

    @Override // defpackage.lo0
    public final void i() {
        super.i();
        synchronized (this.L) {
            this.L.notifyAll();
        }
    }

    public final void k() {
        ep0 ep0Var = this.F;
        if (ep0Var == null || ep0Var == Thread.currentThread()) {
            return;
        }
        synchronized (this.L) {
            this.L.notifyAll();
        }
        try {
            ep0Var.join(500L);
        } catch (InterruptedException unused) {
        }
    }
}
