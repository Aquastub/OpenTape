package defpackage;

import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xo0 {
    public final MainActivity a;
    public final View b;
    public final TextureView c;
    public final ImageView d;
    public MediaPlayer e;
    public Surface f;
    public long g;
    public String h;
    public Bitmap i;
    public boolean j;
    public int k;

    public xo0(MainActivity mainActivity) {
        this.a = mainActivity;
        View findViewById = mainActivity.findViewById(R.id.video_player);
        this.b = findViewById;
        TextureView textureView = (TextureView) mainActivity.findViewById(R.id.video_texture);
        this.c = textureView;
        this.d = (ImageView) mainActivity.findViewById(R.id.video_poster);
        final int i = 0;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: uo0
            public final /* synthetic */ xo0 q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                xo0 xo0Var = this.q;
                switch (i2) {
                    case 0:
                        if (System.currentTimeMillis() - xo0Var.g >= 350) {
                            xo0Var.a();
                            break;
                        }
                        break;
                    default:
                        xo0Var.a();
                        break;
                }
            }
        });
        final int i2 = 1;
        mainActivity.findViewById(R.id.video_close).setOnClickListener(new View.OnClickListener(this) { // from class: uo0
            public final /* synthetic */ xo0 q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                xo0 xo0Var = this.q;
                switch (i22) {
                    case 0:
                        if (System.currentTimeMillis() - xo0Var.g >= 350) {
                            xo0Var.a();
                            break;
                        }
                        break;
                    default:
                        xo0Var.a();
                        break;
                }
            }
        });
        kr1.t(mainActivity.findViewById(R.id.video_close));
        findViewById.addOnLayoutChangeListener(new yf(this, 2));
        textureView.setSurfaceTextureListener(new wo0(this));
    }

    public final void a() {
        if (c()) {
            this.k++;
            d();
            this.b.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(220L).withEndAction(new to0(this, 0)).start();
            this.a.h0(false);
        }
    }

    public final int[] b(Bitmap bitmap) {
        View view = this.b;
        int width = view.getWidth();
        int height = view.getHeight();
        float width2 = bitmap.getWidth() / bitmap.getHeight();
        int round = Math.round(width / width2);
        if (round > height) {
            width = Math.round(height * width2);
        } else {
            height = round;
        }
        View[] viewArr = {this.c, this.d};
        for (int i = 0; i < 2; i++) {
            View view2 = viewArr[i];
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams.width != width || layoutParams.height != height) {
                layoutParams.width = width;
                layoutParams.height = height;
                view2.setLayoutParams(layoutParams);
            }
        }
        return new int[]{width, height};
    }

    public final boolean c() {
        return this.b.getVisibility() == 0;
    }

    public final void d() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.reset();
                this.e.release();
            } catch (Exception unused) {
            }
            this.e = null;
        }
    }

    public final void e() {
        d();
        if (this.h == null || this.f == null) {
            return;
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.e = mediaPlayer;
            mediaPlayer.setSurface(this.f);
            this.e.setDataSource(this.h);
            this.e.setLooping(true);
            this.e.setOnPreparedListener(new vo0());
            this.e.setOnInfoListener(new km0(this, 1));
            this.e.setOnErrorListener(new mm0(this, 1));
            this.e.prepareAsync();
        } catch (Exception e) {
            Log.w("ExportPlayer", "MediaPlayer non avviato: " + e.getMessage());
            d();
            a();
        }
    }
}
