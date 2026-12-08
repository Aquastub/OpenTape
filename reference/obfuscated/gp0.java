package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.unity3d.services.core.device.MimeTypes;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gp0 extends lo0 {
    public static final int[] G = {2130708361};
    public final int B;
    public final int C;
    public final int D;
    public volatile e21 E;
    public Surface F;

    public gp0(so0 so0Var, u70 u70Var, int i, int i2, int i3) {
        super(so0Var, u70Var);
        this.B = i;
        this.C = i2;
        this.D = i3 <= 0 ? 30 : i3;
        String str = "MediaVideoEncoder";
        e21 e21Var = new e21();
        synchronized (e21Var.p) {
            if (TextUtils.isEmpty("MediaVideoEncoder")) {
                str = "RenderHandler";
            }
            new Thread(e21Var, str).start();
            try {
                e21Var.p.wait();
            } catch (InterruptedException unused) {
            }
        }
        this.E = e21Var;
        this.E.H = new o4(this, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lo0
    public final void e() {
        int i;
        MediaCodecInfo mediaCodecInfo;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodec mediaCodec;
        int i2;
        int i3 = this.D;
        int i4 = this.C;
        int i5 = this.B;
        this.v = -1;
        int i6 = 0;
        this.t = false;
        this.u = false;
        int codecCount = MediaCodecList.getCodecCount();
        int i7 = 0;
        loop0: while (true) {
            if (i7 >= codecCount) {
                i = i6;
                mediaCodecInfo = null;
                break;
            }
            mediaCodecInfo = MediaCodecList.getCodecInfoAt(i7);
            if (mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                int length = supportedTypes.length;
                int i8 = i6;
                while (i8 < length) {
                    if (supportedTypes[i8].equalsIgnoreCase(MimeTypes.VIDEO_H264)) {
                        try {
                            Thread.currentThread().setPriority(10);
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(MimeTypes.VIDEO_H264);
                            Thread.currentThread().setPriority(5);
                            int[] iArr = capabilitiesForType.colorFormats;
                            int length2 = iArr.length;
                            int i9 = i6;
                            while (true) {
                                if (i9 >= length2) {
                                    i2 = codecCount;
                                    i = i6;
                                    break;
                                }
                                i = i6;
                                i6 = iArr[i9];
                                i2 = codecCount;
                                if (G[i] == i6) {
                                    break;
                                }
                                i9++;
                                i6 = i;
                                codecCount = i2;
                            }
                            if (i6 == 0) {
                                Log.e("MediaVideoEncoder", "couldn't find a good color format for " + mediaCodecInfo.getName() + " / video/avc");
                            }
                            if (i6 > 0) {
                                break loop0;
                            }
                        } catch (Throwable th) {
                            Thread.currentThread().setPriority(5);
                            throw th;
                        }
                    } else {
                        i2 = codecCount;
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                    codecCount = i2;
                }
            }
            i7++;
            i6 = i6;
            codecCount = codecCount;
        }
        if (mediaCodecInfo == null) {
            Log.e("MediaVideoEncoder", "Unable to find an appropriate codec for video/avc");
            return;
        }
        MediaCodec createEncoderByType = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
        this.w = createEncoderByType;
        try {
            codecCapabilities = createEncoderByType.getCodecInfo().getCapabilitiesForType(MimeTypes.VIDEO_H264);
        } catch (Exception e) {
            Log.w("MediaVideoEncoder", "Codec capabilities not readable", e);
            codecCapabilities = null;
        }
        MediaFormat t = oi1.t(i5, i4, i3, codecCapabilities, true);
        boolean z = i;
        MediaFormat t2 = oi1.t(i5, i4, i3, codecCapabilities, z);
        if (i3 <= 0) {
            i3 = 30;
        }
        int d = oi1.d(i5);
        int d2 = oi1.d(i4);
        int max = (int) Math.max(i3 * 0.4f * i5 * i4, i5 * 25 * i4);
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, d, d2);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", max);
        createVideoFormat.setInteger("frame-rate", i3);
        createVideoFormat.setInteger("i-frame-interval", 2);
        MediaFormat[] mediaFormatArr = {t, t2, createVideoFormat};
        MediaFormat mediaFormat = null;
        int i10 = z;
        while (true) {
            if (i10 >= 3) {
                break;
            }
            MediaFormat mediaFormat2 = mediaFormatArr[i10];
            try {
                if (this.w == null) {
                    this.w = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
                }
                this.w.configure(mediaFormat2, (Surface) null, (MediaCrypto) null, 1);
                this.F = this.w.createInputSurface();
                this.w.start();
                mediaFormat = mediaFormat2;
                break;
            } catch (Exception e2) {
                StringBuilder sb = new StringBuilder("encoder setup ");
                sb.append(mediaFormat2);
                sb.append(" failed (");
                int i11 = i10 + 1;
                sb.append(i11);
                sb.append("/3)");
                Log.w("MediaVideoEncoder", sb.toString(), e2);
                Surface surface = this.F;
                if (surface != null) {
                    surface.release();
                    mediaCodec = null;
                    this.F = null;
                } else {
                    mediaCodec = null;
                }
                MediaCodec mediaCodec2 = this.w;
                if (mediaCodec2 != null) {
                    try {
                        mediaCodec2.release();
                    } catch (Exception unused) {
                    }
                    this.w = mediaCodec;
                }
                if (i10 == 2) {
                    throw new IllegalStateException("No video encoder configuration accepted", e2);
                }
                mediaFormat = mediaFormat2;
                i10 = i11;
            }
        }
        Log.d("MediaVideoEncoder", "Video encoder " + this.w.getName() + ": " + mediaFormat);
        u70 u70Var = this.z;
        if (u70Var != null) {
            try {
                ((o01) u70Var.q).W = this;
            } catch (Exception e3) {
                Log.e("MediaVideoEncoder", "prepare:", e3);
            }
        }
    }

    @Override // defpackage.lo0
    public final void f() {
        e21 e21Var = this.E;
        this.E = null;
        if (e21Var != null) {
            synchronized (e21Var.p) {
                try {
                    if (!e21Var.w) {
                        e21Var.w = true;
                        e21Var.p.notifyAll();
                        try {
                            e21Var.p.wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                } finally {
                }
            }
        }
        Surface surface = this.F;
        if (surface != null) {
            surface.release();
            this.F = null;
        }
        super.f();
    }

    @Override // defpackage.lo0
    public final void g() {
        int i;
        e21 e21Var = this.E;
        if (e21Var != null) {
            long currentTimeMillis = System.currentTimeMillis() + 400;
            loop0: while (true) {
                long currentTimeMillis2 = System.currentTimeMillis() + 15;
                synchronized (e21Var.p) {
                    while (!e21Var.w && (e21Var.C > 0 || e21Var.D)) {
                        try {
                            long currentTimeMillis3 = currentTimeMillis2 - System.currentTimeMillis();
                            if (currentTimeMillis3 > 0) {
                                try {
                                    e21Var.p.wait(currentTimeMillis3);
                                } catch (InterruptedException unused) {
                                }
                            }
                            if (System.currentTimeMillis() > currentTimeMillis) {
                                StringBuilder sb = new StringBuilder("EOS con ");
                                synchronized (e21Var.p) {
                                    i = e21Var.C;
                                }
                                sb.append(i);
                                sb.append(" frame ancora in coda");
                                Log.w("MediaVideoEncoder", sb.toString());
                                break;
                            }
                            b();
                        } finally {
                        }
                    }
                }
            }
        }
        try {
            this.w.signalEndOfInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.t = true;
    }

    public final boolean j(int i, long j, boolean z, n8 n8Var) {
        e21 e21Var = this.E;
        boolean z2 = e21Var != null && d();
        if (!z2) {
            if (n8Var != null) {
                n8Var.R();
            }
            return z2;
        }
        synchronized (e21Var.p) {
            try {
                if (e21Var.w) {
                    if (n8Var != null) {
                        n8Var.R();
                    }
                    return z2;
                }
                int i2 = e21Var.C;
                long[] jArr = e21Var.y;
                if (i2 == jArr.length) {
                    int length = jArr.length;
                    int i3 = length * 2;
                    int[] iArr = new int[i3];
                    long[] jArr2 = new long[i3];
                    boolean[] zArr = new boolean[i3];
                    n8[] n8VarArr = new n8[i3];
                    for (int i4 = 0; i4 < e21Var.C; i4++) {
                        int i5 = (e21Var.B + i4) % length;
                        iArr[i4] = e21Var.x[i5];
                        jArr2[i4] = e21Var.y[i5];
                        zArr[i4] = e21Var.z[i5];
                        n8VarArr[i4] = e21Var.A[i5];
                    }
                    e21Var.x = iArr;
                    e21Var.y = jArr2;
                    e21Var.z = zArr;
                    e21Var.A = n8VarArr;
                    e21Var.B = 0;
                }
                int i6 = e21Var.B;
                int i7 = e21Var.C;
                long[] jArr3 = e21Var.y;
                int length2 = (i6 + i7) % jArr3.length;
                e21Var.x[length2] = i;
                jArr3[length2] = j;
                e21Var.z[length2] = z;
                e21Var.A[length2] = n8Var;
                e21Var.C = i7 + 1;
                e21Var.p.notifyAll();
                return z2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(int i) {
        e21 e21Var = this.E;
        Surface surface = this.F;
        if (e21Var == null || surface == null) {
            return;
        }
        synchronized (e21Var.p) {
            try {
                if (e21Var.w) {
                    return;
                }
                EGLContext eglGetCurrentContext = EGL14.eglGetCurrentContext();
                e21Var.s = i;
                if (eglGetCurrentContext.equals(e21Var.u) && surface == e21Var.v) {
                    return;
                }
                e21Var.u = eglGetCurrentContext;
                e21Var.v = surface;
                e21Var.q = eglGetCurrentContext;
                e21Var.r = surface;
                e21Var.t = true;
                e21Var.p.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
