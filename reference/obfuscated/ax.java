package defpackage;

import android.opengl.GLES20;
import com.unity3d.services.UnityAdsConstants;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ax {
    public static final float[] t = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
    public static final String[] u = {"PARTICLE_COUNT", "HORIZONTAL_LINES", "DOTS_COUNT", "LINE_ZONE", "BOTTOM_FOCUS", "dropoutColor"};
    public static final String[] v = {"width", "height", "fboWidth", "fboHeight", "tapeField", "tapeEpoch"};
    public final float[] a;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public float q;
    public float r;
    public final int[] b = new int[6];
    public final int[] c = new int[6];
    public final int[] d = new int[2];
    public final long o = System.currentTimeMillis();
    public long p = -1;
    public final int s = 2;

    public ax(float f, float f2, float f3, float f4, float f5) {
        this.a = new float[]{f, f2, 6.0f, f3, f4, f5};
    }

    public static void b(FloatBuffer floatBuffer, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            float f = i3;
            float f2 = i;
            floatBuffer.put(f).put(f2).put(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).put(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            floatBuffer.put(f).put(f2).put(1.0f).put(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            floatBuffer.put(f).put(f2).put(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).put(1.0f);
            floatBuffer.put(f).put(f2).put(1.0f).put(1.0f);
        }
    }

    public final void a(float f, float f2, int i, int i2) {
        GLES20.glUseProgram(this.e);
        int i3 = 0;
        while (true) {
            int[] iArr = this.b;
            if (i3 >= iArr.length) {
                int[] iArr2 = this.c;
                GLES20.glUniform1f(iArr2[0], f);
                GLES20.glUniform1f(iArr2[1], f2);
                GLES20.glUniform1f(iArr2[2], i);
                GLES20.glUniform1f(iArr2[3], i2);
                GLES20.glUniform1f(iArr2[4], this.q);
                GLES20.glUniform1f(iArr2[5], this.r);
                GLES20.glBindBuffer(34962, this.d[0]);
                GLES20.glVertexAttribPointer(this.h, 4, 5126, false, 16, 0);
                GLES20.glEnableVertexAttribArray(this.h);
                GLES20.glEnable(3042);
                return;
            }
            GLES20.glUniform1f(iArr[i3], this.a[i3]);
            i3++;
        }
    }

    public final void c() {
        GLES20.glBlendEquation(32779);
        GLES20.glBlendFunc(1, 1);
        GLES20.glUniform1f(this.m, 1.0f);
        GLES20.glDrawElements(4, this.l, 5123, this.k * 2);
        GLES20.glBlendEquation(32774);
    }
}
