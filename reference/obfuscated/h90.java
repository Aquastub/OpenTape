package defpackage;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class h90 implements j90 {
    public final int[] a;
    public final /* synthetic */ r90 b;
    public final int[] c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final /* synthetic */ r90 j;

    public h90(r90 r90Var, int i, int i2, int i3, int i4, int i5, int i6) {
        this.j = r90Var;
        int[] iArr = {12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344};
        this.b = r90Var;
        int i7 = r90Var.y;
        if (i7 == 2 || i7 == 3) {
            int[] iArr2 = new int[15];
            System.arraycopy(iArr, 0, iArr2, 0, 12);
            iArr2[12] = 12352;
            if (r90Var.y == 2) {
                iArr2[13] = 4;
            } else {
                iArr2[13] = 64;
            }
            iArr2[14] = 12344;
            iArr = iArr2;
        }
        this.a = iArr;
        this.c = new int[1];
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    @Override // defpackage.j90
    public final EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        int[] iArr = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplay, this.a, null, 0, iArr)) {
            t0.k("eglChooseConfig failed");
            return null;
        }
        int i = 0;
        int i2 = iArr[0];
        if (i2 <= 0) {
            t0.k("No configs match configSpec");
            return null;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i2];
        if (!egl10.eglChooseConfig(eGLDisplay, this.a, eGLConfigArr, i2, iArr)) {
            t0.k("eglChooseConfig#2 failed");
            return null;
        }
        while (true) {
            if (i >= i2) {
                eGLConfig = null;
                break;
            }
            eGLConfig = eGLConfigArr[i];
            int b = b(egl10, eGLDisplay, eGLConfig, 12325);
            int b2 = b(egl10, eGLDisplay, eGLConfig, 12326);
            if (b >= this.h && b2 >= this.i) {
                int b3 = b(egl10, eGLDisplay, eGLConfig, 12324);
                int b4 = b(egl10, eGLDisplay, eGLConfig, 12323);
                int b5 = b(egl10, eGLDisplay, eGLConfig, 12322);
                int b6 = b(egl10, eGLDisplay, eGLConfig, 12321);
                if (b3 == this.d && b4 == this.e && b5 == this.f && b6 == this.g) {
                    break;
                }
            }
            i++;
        }
        if (eGLConfig != null) {
            return eGLConfig;
        }
        t0.k("No config chosen");
        return null;
    }

    public final int b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr = this.c;
        if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, iArr)) {
            return iArr[0];
        }
        return 0;
    }
}
