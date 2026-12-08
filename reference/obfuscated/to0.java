package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ xo0 q;

    public /* synthetic */ to0(xo0 xo0Var, int i) {
        this.p = i;
        this.q = xo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        int i = this.p;
        xo0 xo0Var = this.q;
        switch (i) {
            case 0:
                xo0Var.b.setVisibility(8);
                TextureView textureView = xo0Var.c;
                ImageView imageView = xo0Var.d;
                View[] viewArr = {textureView, imageView};
                for (int i2 = 0; i2 < 2; i2++) {
                    View view = viewArr[i2];
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                imageView.setImageDrawable(null);
                break;
            default:
                if (xo0Var.c() && (bitmap = xo0Var.i) != null) {
                    xo0Var.b(bitmap);
                    break;
                }
                break;
        }
    }
}
