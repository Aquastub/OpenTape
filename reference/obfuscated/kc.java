package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kc extends t00 {
    public Bitmap W;
    public boolean X;
    public int Y;
    public int Z;
    public int a0;
    public float b0;
    public float c0;

    @Override // defpackage.g90
    public final void b() {
        super.b();
        GLES20.glUniform2f(this.a0, this.b0, this.c0);
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        super.d();
        int i = this.A;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.A = 0;
        }
        this.X = true;
    }

    @Override // defpackage.t00, defpackage.g90
    public final void e() {
        if (this.X) {
            int i = this.A;
            if (i != 0) {
                GLES20.glDeleteTextures(1, new int[]{i}, 0);
                this.A = 0;
            }
            this.A = ef0.K(this.W, false);
            this.X = false;
        }
        super.e();
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.a0 = GLES20.glGetUniformLocation(this.u, "u_CropScale");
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
}
