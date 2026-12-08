package defpackage;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ko0 extends lo0 {
    public static final int[][] J = {new int[]{44100, 12, 2}, new int[]{48000, 12, 2}, new int[]{44100, 16, 1}, new int[]{48000, 16, 1}};
    public static final int[] K = {1, 0, 5, 7, 6};
    public final Object B;
    public ve C;
    public int D;
    public int E;
    public int F;
    public vn1 G;
    public volatile long H;
    public volatile long I;

    public ko0(so0 so0Var, u70 u70Var) {
        super(so0Var, u70Var);
        this.B = new Object();
        this.D = 44100;
        this.E = 12;
        this.F = 2;
        this.H = -1L;
    }

    @Override // defpackage.lo0
    public final int a() {
        return this.D * this.F * 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.media.MediaCrypto, android.view.Surface] */
    @Override // defpackage.lo0
    public final void e() {
        boolean z;
        MediaCodecInfo mediaCodecInfo;
        int i;
        AudioRecord audioRecord;
        this.v = -1;
        int i2 = 0;
        this.t = false;
        this.u = false;
        int codecCount = MediaCodecList.getCodecCount();
        int i3 = 0;
        loop0: while (true) {
            z = false;
            if (i3 >= codecCount) {
                mediaCodecInfo = null;
                break;
            }
            mediaCodecInfo = MediaCodecList.getCodecInfoAt(i3);
            if (mediaCodecInfo.isEncoder()) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    if (str.equalsIgnoreCase("audio/mp4a-latm")) {
                        break loop0;
                    }
                }
            }
            i3++;
        }
        if (mediaCodecInfo == null) {
            Log.e("MediaAudioEncoder", "Unable to find an appropriate codec for audio/mp4a-latm");
            return;
        }
        int[][] iArr = J;
        int i4 = 0;
        while (i4 < 4) {
            int[] iArr2 = iArr[i4];
            int minBufferSize = AudioRecord.getMinBufferSize(iArr2[i2], iArr2[1], 2);
            if (minBufferSize > 0) {
                int[] iArr3 = K;
                int i5 = i2;
                AudioRecord audioRecord2 = z;
                while (i5 < 5) {
                    int i6 = iArr3[i5];
                    try {
                        audioRecord = new AudioRecord(i6, iArr2[i2], iArr2[1], 2, minBufferSize * 4);
                        try {
                            try {
                            } catch (Exception e) {
                                e = e;
                                i = i2;
                                Log.w("MediaAudioEncoder", "Formato " + iArr2[i] + "Hz/" + iArr2[2] + "ch non apribile (source " + i6 + "): " + e.getMessage());
                                if (audioRecord != null) {
                                    audioRecord.release();
                                }
                                i5++;
                                i2 = i;
                                audioRecord2 = 0;
                            }
                        } catch (Throwable th) {
                            th = th;
                            audioRecord2 = audioRecord;
                            if (audioRecord2 != 0) {
                                audioRecord2.release();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        i = i2;
                        audioRecord = audioRecord2;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (audioRecord.getState() == 1) {
                        this.D = iArr2[i2];
                        this.E = iArr2[1];
                        this.F = iArr2[2];
                        audioRecord.release();
                        MediaFormat s = oi1.s(this.D, this.E, this.F);
                        MediaCodec createEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
                        this.w = createEncoderByType;
                        createEncoderByType.configure(s, (Surface) audioRecord2, (MediaCrypto) audioRecord2, 1);
                        this.w.start();
                        return;
                    }
                    audioRecord.release();
                    i = i2;
                    i5++;
                    i2 = i;
                    audioRecord2 = 0;
                }
            }
            i4++;
            i2 = i2;
            z = false;
        }
        Log.e("MediaAudioEncoder", "Nessun formato di cattura utilizzabile: microfono non disponibile");
        b20.l("Microphone not available");
    }

    @Override // defpackage.lo0
    public final void f() {
        synchronized (this.B) {
            this.C = null;
        }
        super.f();
    }

    @Override // defpackage.lo0
    public final boolean h() {
        boolean isAlive;
        super.h();
        synchronized (this.B) {
            try {
                if (this.C == null) {
                    ve veVar = new ve(this);
                    this.C = veVar;
                    veVar.start();
                }
                isAlive = this.C.isAlive();
            } catch (Throwable th) {
                throw th;
            }
        }
        return isAlive;
    }
}
