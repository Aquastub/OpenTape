package defpackage;

import android.hardware.camera2.CameraDevice;
import android.util.Range;
import android.util.Size;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class se extends kx {
    public CameraDevice f;
    public Size g;
    public Range h;
    public Size i;
    public af j;

    @Override // defpackage.kx
    public final float a(SurfaceFitView surfaceFitView) {
        return ((af) b(surfaceFitView)).g0;
    }

    @Override // defpackage.kx
    public final t00 b(SurfaceFitView surfaceFitView) {
        if (this.j == null) {
            af afVar = new af(surfaceFitView, this.f, this.g, this.h);
            this.j = afVar;
            Size size = this.i;
            if (size != null) {
                afVar.L0 = size.getWidth();
                afVar.M0 = size.getHeight();
                afVar.F();
            }
        }
        return this.j;
    }
}
