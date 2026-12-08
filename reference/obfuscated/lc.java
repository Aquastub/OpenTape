package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lc extends t00 {
    public IntBuffer W;
    public j4 X;
    public Bitmap.Config Y;

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        super.d();
        IntBuffer intBuffer = this.W;
        if (intBuffer != null) {
            intBuffer.clear();
            this.W = null;
        }
    }

    @Override // defpackage.g90
    public final void h() {
        FloatBuffer[] floatBufferArr = new FloatBuffer[4];
        this.t = floatBufferArr;
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        floatBufferArr[0] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[0].put(fArr).position(0);
        float[] fArr2 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f};
        this.t[1] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[1].put(fArr2).position(0);
        float[] fArr3 = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
        this.t[2] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[2].put(fArr3).position(0);
        float[] fArr4 = {1.0f, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.t[3] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[3].put(fArr4).position(0);
    }

    @Override // defpackage.t00
    public final void y() {
        super.y();
        if (this.W == null || this.F) {
            IntBuffer wrap = IntBuffer.wrap(new int[this.B * this.C]);
            wrap.position(0);
            this.W = wrap;
        }
        GLES20.glReadPixels(0, 0, this.B, this.C, 6408, 5121, this.W);
        IntBuffer intBuffer = this.W;
        int i = this.B;
        int i2 = this.C;
        if (i <= 0 || i2 <= 0) {
            j4 j4Var = this.X;
            if (j4Var != null) {
                j4Var.a(null);
                return;
            }
            return;
        }
        try {
            int[] array = intBuffer.array();
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, this.Y);
            createBitmap.copyPixelsFromBuffer(IntBuffer.wrap(array));
            j4 j4Var2 = this.X;
            if (j4Var2 != null) {
                j4Var2.a(createBitmap);
            }
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            j4 j4Var3 = this.X;
            if (j4Var3 != null) {
                j4Var3.a(null);
            }
        }
    }
}
