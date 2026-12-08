package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class am1 extends t00 implements SurfaceTexture.OnFrameAvailableListener {
    public yt W;
    public SurfaceTexture X;
    public Surface Y;
    public Uri Z;
    public Context a0;
    public int b0;
    public float[] c0;
    public int d0;
    public float e0;
    public float f0;
    public SurfaceFitView g0;
    public boolean h0;
    public boolean i0;
    public float j0;
    public float k0;
    public boolean l0;
    public n8 m0;
    public u70 n0;
    public n4 o0;
    public int p0;
    public int q0;
    public volatile long r0;

    public final void C() {
        this.W.setLooping(this.l0);
        this.W.setVolume(this.j0, this.k0);
        final yt ytVar = this.W;
        final cn0 cn0Var = new cn0(this, 4);
        ytVar.getClass();
        ytVar.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: vt
            /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
            @Override // android.media.MediaPlayer.OnPreparedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPrepared(android.media.MediaPlayer r4) {
                /*
                    r3 = this;
                    yt r4 = defpackage.yt.this
                    cn0 r3 = r2
                    r4.getClass()
                    am1 r3 = r3.b
                    r0 = 1
                    r3.i0 = r0
                    boolean r1 = r3.h0
                    if (r1 == 0) goto L13
                    r4.start()
                L13:
                    int r4 = r3.p0
                    if (r4 <= 0) goto L1f
                    int r1 = r3.q0
                    if (r1 <= 0) goto L1f
                    r3.m(r4, r1)
                    goto L2e
                L1f:
                    yt r4 = r3.W
                    int r4 = r4.getVideoWidth()
                    yt r1 = r3.W
                    int r1 = r1.getVideoHeight()
                    r3.m(r4, r1)
                L2e:
                    n8 r3 = r3.m0
                    if (r3 == 0) goto L95
                    java.lang.String r4 = "VideoImport"
                    java.lang.String r1 = "Video prepared"
                    android.util.Log.d(r4, r1)
                    java.lang.Object r4 = r3.r
                    ro0 r4 = (defpackage.ro0) r4
                    r4.d = r0
                    java.lang.Object r4 = r3.q
                    am1 r4 = (defpackage.am1) r4
                    yt r1 = r4.W     // Catch: java.lang.Exception -> L4b
                    if (r1 == 0) goto L51
                    r1.pause()     // Catch: java.lang.Exception -> L4b java.lang.IllegalStateException -> L4d
                    goto L51
                L4b:
                    r4 = move-exception
                    goto L73
                L4d:
                    r1 = move-exception
                    r1.printStackTrace()     // Catch: java.lang.Exception -> L4b
                L51:
                    yt r1 = r4.W     // Catch: java.lang.Exception -> L4b
                    r2 = 0
                    if (r1 == 0) goto L5f
                    int r1 = r1.getDuration()     // Catch: java.lang.Exception -> L4b java.lang.IllegalStateException -> L5b
                    goto L60
                L5b:
                    r1 = move-exception
                    r1.printStackTrace()     // Catch: java.lang.Exception -> L4b
                L5f:
                    r1 = r2
                L60:
                    if (r1 <= 0) goto L63
                    goto L64
                L63:
                    r0 = r2
                L64:
                    if (r0 == 0) goto L8a
                    yt r4 = r4.W     // Catch: java.lang.Exception -> L4b
                    if (r4 == 0) goto L8a
                    r4.seekTo(r2)     // Catch: java.lang.Exception -> L4b java.lang.IllegalStateException -> L6e
                    goto L8a
                L6e:
                    r4 = move-exception
                    r4.printStackTrace()     // Catch: java.lang.Exception -> L4b
                    goto L8a
                L73:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Video not ready for pause/seek: "
                    r0.<init>(r1)
                    java.lang.String r4 = r4.getMessage()
                    r0.append(r4)
                    java.lang.String r4 = r0.toString()
                    java.lang.String r0 = "VideoControl"
                    android.util.Log.d(r0, r4)
                L8a:
                    java.lang.Object r3 = r3.r
                    ro0 r3 = (defpackage.ro0) r3
                    com.owner.tapee.MainActivity r3 = r3.a
                    cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView r3 = r3.p
                    r3.c()
                L95:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vt.onPrepared(android.media.MediaPlayer):void");
            }
        });
        final yt ytVar2 = this.W;
        final cn0 cn0Var2 = new cn0(this, 5);
        ytVar2.getClass();
        ytVar2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: xt
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                yt.this.getClass();
                u70 u70Var = cn0Var2.b.n0;
                if (u70Var != null) {
                    ((ro0) u70Var.q).a.runOnUiThread(new ab(u70Var, 10));
                }
            }
        });
        final yt ytVar3 = this.W;
        final cn0 cn0Var3 = new cn0(this, 6);
        ytVar3.getClass();
        ytVar3.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: wt
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                yt.this.getClass();
                n4 n4Var = cn0Var3.b.o0;
                int i3 = 1;
                if (n4Var != null) {
                    ro0 ro0Var = (ro0) n4Var.q;
                    Log.e("VideoImport", "MediaPlayer error what=" + i + " extra=" + i2);
                    p5.b("MediaPlayer error " + i + "/" + i2);
                    ro0Var.a.runOnUiThread(new oo0(ro0Var, i3));
                }
                return true;
            }
        });
    }

    public final int D() {
        yt ytVar = this.W;
        if (ytVar == null) {
            return 0;
        }
        try {
            return ytVar.getCurrentPosition();
        } catch (RuntimeException unused) {
            return 0;
        }
    }

    public final boolean E() {
        yt ytVar = this.W;
        if (ytVar != null && this.i0 && this.a0 != null && this.Z != null && this.Y != null) {
            try {
                this.i0 = false;
                ytVar.reset();
                this.W.setDataSource(this.a0, this.Z);
                this.k0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                this.j0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                C();
                this.W.setSurface(this.Y);
                this.W.prepareAsync();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override // defpackage.g90
    public final void b() {
        c();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.A);
        GLES20.glUniform1i(this.x, 0);
        SurfaceTexture surfaceTexture = this.X;
        float[] fArr = this.c0;
        surfaceTexture.getTransformMatrix(fArr);
        GLES20.glUniformMatrix4fv(this.b0, 1, false, fArr, 0);
        GLES20.glUniform2f(this.d0, this.e0, this.f0);
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        super.d();
        SurfaceTexture surfaceTexture = this.X;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.X = null;
        }
        Surface surface = this.Y;
        if (surface != null) {
            surface.release();
            this.Y = null;
        }
        int i = this.A;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.A = 0;
        }
        this.Z = null;
        yt ytVar = this.W;
        if (ytVar != null) {
            ytVar.release();
            this.W = null;
            this.i0 = false;
        }
    }

    @Override // defpackage.t00, defpackage.g90
    public final void e() {
        try {
            this.X.updateTexImage();
            this.r0 = this.X.getTimestamp();
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.e();
    }

    @Override // defpackage.g90
    public final void f() {
        super.f();
        this.i0 = false;
        int i = this.A;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.A = 0;
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        this.A = iArr[0];
        SurfaceTexture surfaceTexture = this.X;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.X = null;
        }
        this.X = new SurfaceTexture(this.A);
        yt ytVar = this.W;
        if (ytVar != null && ytVar.getVideoWidth() > 0 && this.W.getVideoHeight() > 0) {
            this.X.setDefaultBufferSize(this.W.getVideoWidth(), this.W.getVideoHeight());
        }
        this.X.setOnFrameAvailableListener(this);
        Surface surface = new Surface(this.X);
        this.Y = surface;
        this.W.setSurface(surface);
        new Handler(Looper.getMainLooper()).post(new df1(this, 4));
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.b0 = GLES20.glGetUniformLocation(this.u, "u_Matrix");
        this.d0 = GLES20.glGetUniformLocation(this.u, "u_CropScale");
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceFitView surfaceFitView = this.g0;
        if (surfaceFitView.getRenderMode() == 0) {
            surfaceFitView.c();
        }
    }
}
