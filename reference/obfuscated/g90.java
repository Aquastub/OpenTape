package defpackage;

import android.opengl.GLES20;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.LinkedList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class g90 {
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final LinkedList G;
    public final LinkedList H;
    public long I;
    public int J;
    public long K;
    public String p = "attribute vec4 position;\nattribute vec2 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main() {\n  textureCoordinate = inputTextureCoordinate;\n   gl_Position = position;\n}\n";
    public String q = "precision mediump float;\nuniform sampler2D inputImageTexture;\nvarying vec2 textureCoordinate;\nvoid main(){\n   gl_FragColor = texture2D(inputImageTexture,textureCoordinate);\n}\n";
    public int r;
    public final FloatBuffer s;
    public FloatBuffer[] t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public g90() {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.s = asFloatBuffer;
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
        h();
        this.G = new LinkedList();
        this.H = new LinkedList();
    }

    public static void l(LinkedList linkedList) {
        if (linkedList.isEmpty()) {
            return;
        }
        synchronized (linkedList) {
            while (!linkedList.isEmpty()) {
                try {
                    ((Runnable) linkedList.poll()).run();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.A);
        GLES20.glUniform1i(this.x, 0);
    }

    public void b() {
        c();
        a();
    }

    public final void c() {
        this.s.position(0);
        GLES20.glVertexAttribPointer(this.y, 2, 5126, false, 8, (Buffer) this.s);
        GLES20.glEnableVertexAttribArray(this.y);
        this.t[this.r].position(0);
        GLES20.glVertexAttribPointer(this.z, 2, 5126, false, 8, (Buffer) this.t[this.r]);
        GLES20.glEnableVertexAttribArray(this.z);
    }

    public void d() {
        this.E = false;
        int i = this.u;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.u = 0;
        }
        int i2 = this.v;
        if (i2 != 0) {
            GLES20.glDeleteShader(i2);
            this.v = 0;
        }
        int i3 = this.w;
        if (i3 != 0) {
            GLES20.glDeleteShader(i3);
            this.w = 0;
        }
    }

    public void e() {
        int i;
        if (this.A == 0) {
            return;
        }
        int i2 = this.B;
        if (i2 != 0 && (i = this.C) != 0) {
            GLES20.glViewport(0, 0, i2, i);
        }
        GLES20.glUseProgram(this.u);
        b();
        GLES20.glDrawArrays(5, 0, 4);
    }

    public void f() {
        String str = this.p;
        String str2 = this.q;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.v = kr1.m(35633, str);
            int m = kr1.m(35632, str2);
            this.w = m;
            this.u = kr1.C(new String[]{"position", "inputTextureCoordinate"}, this.v, m);
        }
        g();
        GLES20.glClearColor(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public void g() {
        this.y = GLES20.glGetAttribLocation(this.u, "position");
        this.z = GLES20.glGetAttribLocation(this.u, "inputTextureCoordinate");
        this.x = GLES20.glGetUniformLocation(this.u, "inputImageTexture");
    }

    public void h() {
        FloatBuffer[] floatBufferArr = new FloatBuffer[4];
        this.t = floatBufferArr;
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, 1.0f};
        floatBufferArr[0] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[0].put(fArr).position(0);
        float[] fArr2 = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
        this.t[1] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[1].put(fArr2).position(0);
        float[] fArr3 = {1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.t[2] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[2].put(fArr3).position(0);
        float[] fArr4 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.t[3] = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t[3].put(fArr4).position(0);
    }

    public final void i() {
        if (!this.E) {
            f();
            this.E = true;
        }
        if (this.F) {
            j();
        }
        l(this.G);
        e();
        this.K++;
        l(this.H);
        this.F = false;
        if (this.I == 0) {
            this.I = System.currentTimeMillis();
        }
        int i = this.J + 1;
        this.J = i;
        if ((i & 15) == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.I;
            if (j >= 1000) {
                Math.round((this.J * 1000.0f) / j);
                this.J = 0;
                this.I = currentTimeMillis;
            }
        }
    }

    public void k(int i, t00 t00Var) {
        this.A = i;
        int i2 = t00Var.B;
        boolean z = this.D;
        if (!z && this.B != i2) {
            this.B = i2;
            this.F = true;
        }
        int i3 = t00Var.C;
        if (!z && this.C != i3) {
            this.C = i3;
            this.F = true;
        }
        i();
    }

    public final void m(int i, int i2) {
        this.D = true;
        if (this.B == i && this.C == i2) {
            return;
        }
        this.B = i;
        this.C = i2;
        this.F = true;
    }

    public void n(int i) {
        while (i < 0) {
            i += 4;
        }
        this.r = (this.r + i) % 4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[");
        sb.append(this.B);
        sb.append("x");
        return fo.p(sb, this.C, "]");
    }

    public void j() {
    }
}
