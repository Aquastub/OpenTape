package com.owner.tapee.Onboarding;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import com.owner.tapee.Onboarding.LoopingVideoView;
import com.unity3d.services.UnityAdsConstants;
import defpackage.km0;
import defpackage.mm0;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class LoopingVideoView extends TextureView implements TextureView.SurfaceTextureListener {
    public static final /* synthetic */ int x = 0;
    public int p;
    public boolean q;
    public MediaPlayer r;
    public Surface s;
    public Runnable t;
    public int u;
    public int v;
    public boolean w;

    public LoopingVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setSurfaceTextureListener(this);
        setOpaque(false);
    }

    public final void a() {
        int i;
        int i2;
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0 || (i = this.u) == 0 || (i2 = this.v) == 0) {
            return;
        }
        float f = width;
        float f2 = height;
        float max = Math.max(f / i, f2 / i2);
        float f3 = (this.u * max) / f;
        float f4 = (this.v * max) / f2;
        Matrix matrix = new Matrix();
        matrix.setScale(f3, f4, f / 2.0f, f2 / 2.0f);
        setTransform(matrix);
    }

    public final void b() {
        this.q = false;
        MediaPlayer mediaPlayer = this.r;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.r.pause();
    }

    public final void c() {
        this.w = false;
        MediaPlayer mediaPlayer = this.r;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.reset();
                this.r.release();
            } catch (Exception unused) {
            }
            this.r = null;
        }
    }

    public final void d() {
        c();
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.r = mediaPlayer;
            mediaPlayer.setDataSource(getContext(), Uri.parse("android.resource://" + getContext().getPackageName() + "/" + this.p));
            mediaPlayer.setSurface(this.s);
            mediaPlayer.setLooping(true);
            mediaPlayer.setVolume(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: jm0
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                    LoopingVideoView loopingVideoView = LoopingVideoView.this;
                    loopingVideoView.u = i;
                    loopingVideoView.v = i2;
                    loopingVideoView.a();
                }
            });
            mediaPlayer.setOnInfoListener(new km0(this, 0));
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: lm0
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    if (LoopingVideoView.this.q) {
                        mediaPlayer2.start();
                    }
                }
            });
            mediaPlayer.setOnErrorListener(new mm0(this, 0));
            mediaPlayer.prepareAsync();
        } catch (Exception e) {
            Log.w("OnboardingVideo", "video non avviato: " + e.getMessage());
            c();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.q = false;
        c();
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.s = new Surface(surfaceTexture);
        if (!this.q || this.p == 0) {
            return;
        }
        d();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        c();
        Surface surface = this.s;
        if (surface == null) {
            return true;
        }
        surface.release();
        this.s = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
