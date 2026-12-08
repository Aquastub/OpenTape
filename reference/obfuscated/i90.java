package defpackage;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i90 implements k90, j90 {
    public final /* synthetic */ r90 a;

    public /* synthetic */ i90(r90 r90Var) {
        this.a = r90Var;
    }

    @Override // defpackage.j90
    public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[][] iArr = {new int[]{8, 8, 8, 0, 16, 0}, new int[]{8, 8, 8, 0, 0, 0}, new int[]{8, 8, 8, 8, 0, 0}, new int[]{5, 6, 5, 0, 0, 0}};
        IllegalArgumentException e = null;
        for (int i = 0; i < 4; i++) {
            int[] iArr2 = iArr[i];
            try {
                return new h90(this.a, iArr2[0], iArr2[1], iArr2[2], iArr2[3], iArr2[4], iArr2[5]).a(egl10, eGLDisplay);
            } catch (IllegalArgumentException e2) {
                e = e2;
            }
        }
        throw e;
    }
}
