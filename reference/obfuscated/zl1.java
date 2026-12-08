package defpackage;

import android.content.Context;
import android.net.Uri;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zl1 extends kx {
    public Uri f;
    public boolean g;
    public float h;
    public yt i;
    public boolean j;
    public am1 k;
    public int l;
    public int m;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: all -> 0x002e, Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:11:0x0017, B:13:0x001d, B:15:0x0025, B:18:0x0032, B:19:0x0046, B:21:0x0062, B:25:0x0077, B:29:0x003f), top: B:10:0x0017, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077 A[Catch: all -> 0x002e, Exception -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:11:0x0017, B:13:0x001d, B:15:0x0025, B:18:0x0032, B:19:0x0046, B:21:0x0062, B:25:0x0077, B:29:0x003f), top: B:10:0x0017, outer: #1 }] */
    @Override // defpackage.kx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView r6) {
        /*
            r5 = this;
            android.net.Uri r0 = r5.f
            int r1 = r5.l
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto L11
            int r5 = r5.m
            if (r5 <= 0) goto L11
            float r6 = (float) r1
            float r6 = r6 * r2
            float r5 = (float) r5
            float r6 = r6 / r5
            return r6
        L11:
            android.media.MediaMetadataRetriever r5 = new android.media.MediaMetadataRetriever
            r5.<init>()
            r1 = 0
            java.lang.String r3 = r0.getScheme()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r3 == 0) goto L3f
            java.lang.String r4 = "http"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r4 != 0) goto L32
            java.lang.String r4 = "https"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            if (r3 == 0) goto L3f
            goto L32
        L2e:
            r6 = move-exception
            goto L8e
        L30:
            r6 = move-exception
            goto L87
        L32:
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r0.<init>()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.setDataSource(r6, r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            goto L46
        L3f:
            android.content.Context r6 = r6.getContext()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r5.setDataSource(r6, r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
        L46:
            r6 = 18
            java.lang.String r6 = r5.extractMetadata(r6)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r0 = 19
            java.lang.String r0 = r5.extractMetadata(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            r3 = 24
            java.lang.String r3 = r5.extractMetadata(r3)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            int r3 = defpackage.sc.P(r3)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            int r3 = r3 / 90
            int r3 = r3 % 2
            if (r3 == 0) goto L77
            int r0 = defpackage.sc.P(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            float r0 = r0 * r2
            int r6 = defpackage.sc.P(r6)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            float r6 = (float) r6
            float r0 = r0 / r6
            r5.release()     // Catch: java.io.IOException -> L72
            return r0
        L72:
            r5 = move-exception
            defpackage.b20.i(r5)
            return r1
        L77:
            int r6 = defpackage.sc.P(r6)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            float r6 = r6 * r2
            int r0 = defpackage.sc.P(r0)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L30
            float r0 = (float) r0
            float r6 = r6 / r0
            r5.release()     // Catch: java.io.IOException -> L72
            return r6
        L87:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L2e
            r5.release()     // Catch: java.io.IOException -> L72
            return r2
        L8e:
            r5.release()     // Catch: java.io.IOException -> L72
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl1.a(cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView):float");
    }

    @Override // defpackage.kx
    public final t00 b(SurfaceFitView surfaceFitView) {
        int i;
        if (this.k == null) {
            Context context = surfaceFitView.getContext();
            Uri uri = this.f;
            yt ytVar = this.i;
            am1 am1Var = new am1();
            am1Var.c0 = new float[16];
            am1Var.e0 = 1.0f;
            am1Var.f0 = 1.0f;
            am1Var.h0 = true;
            am1Var.j0 = 1.0f;
            am1Var.k0 = 1.0f;
            am1Var.p0 = -1;
            am1Var.q0 = -1;
            am1Var.g0 = surfaceFitView;
            am1Var.p = "uniform mat4 u_Matrix;\nuniform vec2 u_CropScale;\nattribute vec4 position;\nattribute vec2 inputTextureCoordinate;\nvarying vec2 textureCoordinate;\nvoid main() {\n   vec2 cropped = (inputTextureCoordinate - vec2(0.5)) * u_CropScale + vec2(0.5);\n   vec4 texPos = u_Matrix * vec4(cropped, 1, 1);\n   textureCoordinate = texPos.xy;\n   gl_Position = position;\n}\n";
            am1Var.q = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES inputImageTexture;\nvarying vec2 textureCoordinate;\nvoid main() {\n   gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}\n";
            if (uri != null) {
                try {
                    am1Var.Z = null;
                    yt ytVar2 = am1Var.W;
                    if (ytVar2 != null) {
                        ytVar2.release();
                        am1Var.W = null;
                        am1Var.i0 = false;
                    }
                    am1Var.Z = uri;
                    am1Var.a0 = context.getApplicationContext();
                    am1Var.W = ytVar;
                    ytVar.setDataSource(context, am1Var.Z);
                    am1Var.C();
                    am1Var.E = false;
                    surfaceFitView.c();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            this.k = am1Var;
            am1Var.h0 = this.j;
            boolean z = this.g;
            am1Var.l0 = z;
            yt ytVar3 = am1Var.W;
            if (ytVar3 != null) {
                ytVar3.setLooping(z);
            }
            am1 am1Var2 = this.k;
            float f = this.h;
            am1Var2.j0 = f;
            am1Var2.k0 = f;
            yt ytVar4 = am1Var2.W;
            if (ytVar4 != null) {
                ytVar4.setVolume(f, f);
            }
            am1 am1Var3 = this.k;
            am1Var3.m0 = null;
            am1Var3.n0 = null;
            am1Var3.o0 = null;
            int i2 = this.l;
            if (i2 > 0 && (i = this.m) > 0) {
                am1Var3.p0 = i2;
                am1Var3.q0 = i;
            }
        }
        return this.k;
    }
}
