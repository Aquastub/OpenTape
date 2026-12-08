package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jc extends kx {
    public Bitmap f;
    public kc g;
    public int h;
    public int i;

    @Override // defpackage.kx
    public final float a(SurfaceFitView surfaceFitView) {
        int i;
        Bitmap bitmap = this.f;
        int i2 = this.h;
        return (i2 <= 0 || (i = this.i) <= 0) ? (bitmap.getWidth() * 1.0f) / bitmap.getHeight() : (i2 * 1.0f) / i;
    }

    @Override // defpackage.kx
    public final t00 b(SurfaceFitView surfaceFitView) {
        int i;
        if (this.g == null) {
            Bitmap bitmap = this.f;
            kc kcVar = new kc();
            kcVar.Y = -1;
            kcVar.Z = -1;
            kcVar.b0 = 1.0f;
            kcVar.c0 = 1.0f;
            kcVar.p = "attribute vec4 position;\nattribute vec2 inputTextureCoordinate;\nuniform vec2 u_CropScale;\nvarying vec2 textureCoordinate;\nvoid main() {\n  textureCoordinate = (inputTextureCoordinate - vec2(0.5)) * u_CropScale + vec2(0.5);\n   gl_Position = position;\n}\n";
            kcVar.W = bitmap;
            kcVar.X = true;
            this.g = kcVar;
            if (this.h > 0 && this.i > 0) {
                Log.e("Bitmap import", "Resized TRUE");
                kc kcVar2 = this.g;
                int i2 = this.h;
                int i3 = this.i;
                kcVar2.Y = i2;
                kcVar2.Z = i3;
                Log.e("Bitmap import", kcVar2.Y + " " + kcVar2.Z);
                int i4 = kcVar2.Y;
                if (i4 <= 0 || (i = kcVar2.Z) <= 0) {
                    kcVar2.m(kcVar2.W.getWidth(), kcVar2.W.getHeight());
                    Log.e("Bitmap import", "Resized FALSE");
                } else {
                    kcVar2.m(i4, i);
                    Log.e("Bitmap import", "Resized TRUE");
                }
            }
        }
        return this.g;
    }
}
