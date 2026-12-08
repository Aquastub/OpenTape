package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.util.Log;
import java.nio.IntBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class t00 extends g90 {
    public int[] L;
    public int[] M;
    public int[] Q;
    public int[] R;
    public final ArrayList N = new ArrayList();
    public int O = 1;
    public volatile int P = 1;
    public int S = -1;
    public int T = 0;
    public boolean U = false;
    public volatile boolean V = false;

    public static void s(int i, int i2, int i3) {
        int i4;
        int i5;
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus == 36053 || i != 6407) {
            i4 = i2;
            i5 = i3;
        } else {
            Log.w("FBORender", "FBO RGB incompleto (0x" + Integer.toHexString(glCheckFramebufferStatus) + "): riprovo in RGBA");
            i4 = i2;
            i5 = i3;
            GLES20.glTexImage2D(3553, 0, 6408, i4, i5, 0, 6408, 5121, null);
            glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        }
        if (glCheckFramebufferStatus != 36053) {
            Log.e("FBORender", "FBO incompleto: 0x" + Integer.toHexString(glCheckFramebufferStatus) + " (" + i4 + "x" + i5 + ")");
        }
        if (GLES20.glGetError() == 1285) {
            Log.e("FBORender", "GL_OUT_OF_MEMORY creando un FBO " + i4 + "x" + i5);
        }
    }

    public final void A() {
        if (v()) {
            int[] iArr = this.R;
            if (iArr != null) {
                GLES20.glDeleteFramebuffers(iArr.length, iArr, 0);
                this.R = null;
            }
            int[] iArr2 = this.Q;
            if (iArr2 != null) {
                GLES20.glDeleteTextures(iArr2.length, iArr2, 0);
                this.Q = null;
            }
        } else {
            int[] iArr3 = this.L;
            if (iArr3 != null) {
                GLES20.glDeleteFramebuffers(1, iArr3, 0);
            }
            int[] iArr4 = this.M;
            if (iArr4 != null) {
                GLES20.glDeleteTextures(1, iArr4, 0);
            }
        }
        this.M = null;
        this.L = null;
    }

    public final void B(g90 g90Var) {
        synchronized (this.N) {
            this.N.remove(g90Var);
        }
    }

    @Override // defpackage.g90
    public void d() {
        super.d();
        A();
    }

    @Override // defpackage.g90
    public void e() {
        int[] iArr;
        int i;
        int i2 = this.P;
        if (i2 > this.O) {
            A();
            this.O = i2;
            this.S = -1;
            this.T = 0;
        }
        if (this.M == null || (v() && this.Q == null)) {
            if (this.B == 0 || this.C == 0) {
                return;
            } else {
                u();
            }
        }
        if (v()) {
            boolean z = this.V;
            int i3 = this.S;
            if (!z) {
                this.S = (i3 + 1) % this.O;
            } else if (i3 < 0) {
                this.S = 0;
            }
            int[] iArr2 = this.M;
            int[] iArr3 = this.Q;
            int i4 = this.S;
            iArr2[0] = iArr3[i4];
            this.L[0] = this.R[i4];
        }
        GLES20.glBindFramebuffer(36160, this.L[0]);
        GLES20.glClear(16384);
        this.U = v() && !this.V;
        try {
            y();
            this.U = false;
            GLES20.glBindFramebuffer(36160, 0);
            if (v() && !this.V && (i = this.T) < this.O) {
                this.T = i + 1;
            }
            if (this.N.isEmpty() || (iArr = this.M) == null || iArr.length <= 0) {
                return;
            }
            synchronized (this.N) {
                try {
                    int size = this.N.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        g90 g90Var = (g90) this.N.get(i5);
                        if (g90Var != null) {
                            g90Var.k(this.M[0], this);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            this.U = false;
            throw th2;
        }
    }

    @Override // defpackage.g90
    public void j() {
        u();
    }

    public final void o(g90 g90Var) {
        synchronized (this.N) {
            try {
                if (!this.N.contains(g90Var) && g90Var != null) {
                    this.N.add(g90Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p() {
        synchronized (this.N) {
            this.N.clear();
        }
    }

    public final int[] q() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, iArr[0]);
        int i = x() ? 9728 : 9729;
        GLES20.glTexParameteri(3553, 10240, i);
        GLES20.glTexParameteri(3553, 10241, i);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        int i2 = w() ? 6408 : 6407;
        GLES20.glTexImage2D(3553, 0, i2, this.B, this.C, 0, i2, 5121, null);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        GLES20.glBindFramebuffer(36160, iArr2[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr[0], 0);
        s(i2, this.B, this.C);
        GLES20.glClear(16384);
        GLES20.glBindFramebuffer(36160, 0);
        return new int[]{iArr[0], iArr2[0]};
    }

    public final void r(int i) {
        int max = Math.max(2, i + 1);
        synchronized (this) {
            try {
                if (max > this.P) {
                    this.P = max;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int t(int i) {
        int[] iArr;
        int i2;
        if (!v() || (iArr = this.Q) == null || (i2 = this.S) < 0) {
            int[] iArr2 = this.M;
            if (iArr2 == null || iArr2.length <= 0) {
                return 0;
            }
            return iArr2[0];
        }
        if (i < 0) {
            i = 0;
        }
        int i3 = this.O;
        int i4 = i3 - 1;
        if (i > i4) {
            i = i4;
        }
        boolean z = this.U;
        int i5 = this.T;
        if (z) {
            if (i5 == 0) {
                return iArr[(i2 + 1) % i3];
            }
            int max = this.S - Math.max(1, Math.min(i, i5));
            int i6 = this.O;
            return this.Q[((max % i6) + i6) % i6];
        }
        if (i >= i5) {
            i = Math.max(0, i5 - 1);
        }
        int i7 = this.S - i;
        int i8 = this.O;
        return this.Q[((i7 % i8) + i8) % i8];
    }

    @Override // defpackage.g90
    public final String toString() {
        return super.toString() + " Targets:" + this.N.size();
    }

    public final void u() {
        if (!v()) {
            int[] iArr = this.M;
            if (iArr != null) {
                GLES20.glDeleteTextures(1, iArr, 0);
                this.M = null;
            }
            int[] iArr2 = this.L;
            if (iArr2 != null) {
                GLES20.glDeleteFramebuffers(1, iArr2, 0);
                this.L = null;
            }
            int[] q = q();
            this.M = new int[]{q[0]};
            this.L = new int[]{q[1]};
            return;
        }
        int[] iArr3 = this.R;
        if (iArr3 != null) {
            GLES20.glDeleteFramebuffers(iArr3.length, iArr3, 0);
            this.R = null;
        }
        int[] iArr4 = this.Q;
        if (iArr4 != null) {
            GLES20.glDeleteTextures(iArr4.length, iArr4, 0);
            this.Q = null;
        }
        int i = this.O;
        this.Q = new int[i];
        this.R = new int[i];
        for (int i2 = 0; i2 < this.O; i2++) {
            int[] q2 = q();
            this.Q[i2] = q2[0];
            this.R[i2] = q2[1];
        }
        this.S = -1;
        this.T = 0;
        this.M = new int[]{this.Q[0]};
        this.L = new int[]{this.R[0]};
    }

    public final boolean v() {
        return this.O > 1;
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return this instanceof o01;
    }

    public void y() {
        super.e();
    }

    public final Bitmap z() {
        if (this.L != null && this.M != null) {
            int i = this.B;
            int i2 = this.C;
            if (i > 0 && i2 > 0) {
                int i3 = i * i2;
                int[] iArr = new int[i3];
                IntBuffer wrap = IntBuffer.wrap(iArr);
                wrap.position(0);
                GLES20.glBindFramebuffer(36160, this.L[0]);
                GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, wrap);
                GLES20.glBindFramebuffer(36160, 0);
                int[] iArr2 = new int[i3];
                for (int i4 = 0; i4 < i2; i4++) {
                    System.arraycopy(iArr, i4 * i, iArr2, ((i2 - 1) - i4) * i, i);
                }
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(IntBuffer.wrap(iArr2));
                return createBitmap;
            }
        }
        return null;
    }
}
