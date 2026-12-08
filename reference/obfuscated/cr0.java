package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class cr0 extends b30 {
    public static final int[] d0 = new int[1];
    public int[] X;
    public int[] Y;
    public Bitmap[] Z;
    public int a0;
    public Context b0;
    public br0[] c0;

    public static String D(br0 br0Var) {
        if (br0Var == null) {
            return null;
        }
        String str = br0Var.a;
        if (!TextUtils.isEmpty("lut")) {
            return "lut";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int max = Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
        if (max >= 0) {
            str = str.substring(max + 1);
        }
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf >= 0 ? str.substring(0, lastIndexOf) : str;
    }

    public static Bitmap E(Context context, String str, boolean z) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        if (str.contains("://")) {
            return ef0.r0(context, str);
        }
        String substring = str.startsWith("assets/") ? str.substring(7) : str;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (z) {
            options.inScaled = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        try {
            InputStream open = context.getAssets().open(substring);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(open, null, options);
                if (open != null) {
                    open.close();
                }
                return decodeStream;
            } finally {
            }
        } catch (IOException unused) {
            return ef0.r0(context, str);
        }
    }

    public final void C() {
        if (this.Y == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.Y;
            if (i >= iArr.length) {
                return;
            }
            int i2 = iArr[i];
            if (i2 != 0) {
                int[] iArr2 = d0;
                iArr2[0] = i2;
                GLES20.glDeleteTextures(1, iArr2, 0);
                this.Y[i] = 0;
            }
            i++;
        }
    }

    @Override // defpackage.g90
    public void a() {
        super.a();
        int i = 0;
        while (i < this.a0 - 1) {
            GLES20.glActiveTexture(33985 + i);
            GLES20.glBindTexture(3553, this.Y[i]);
            int i2 = this.X[i];
            i++;
            GLES20.glUniform1i(i2, i);
        }
    }

    @Override // defpackage.t00, defpackage.g90
    public void d() {
        super.d();
        C();
    }

    @Override // defpackage.g90
    public void g() {
        String str;
        br0 br0Var;
        super.g();
        for (int i = 0; i < this.a0 - 1; i++) {
            br0[] br0VarArr = this.c0;
            if (br0VarArr != null && (br0Var = br0VarArr[i]) != null) {
                str = D(br0Var);
                if (!TextUtils.isEmpty(str)) {
                    this.X[i] = GLES20.glGetUniformLocation(this.u, str);
                }
            }
            str = "inputImageTexture" + (i + 2);
            this.X[i] = GLES20.glGetUniformLocation(this.u, str);
        }
    }

    @Override // defpackage.g90
    public final void k(int i, t00 t00Var) {
        Bitmap bitmap;
        this.A = i;
        if (this.a0 > 1) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.Y;
                if (i2 >= iArr.length) {
                    break;
                }
                if (iArr[i2] == 0) {
                    br0[] br0VarArr = this.c0;
                    String str = br0VarArr != null ? br0VarArr[i2].a : "";
                    boolean z = (br0VarArr == null || i2 >= br0VarArr.length || br0VarArr[i2] == null) ? false : true;
                    Bitmap bitmap2 = this.Z[i2];
                    if (bitmap2 == null || bitmap2.isRecycled()) {
                        om0 om0Var = this.W;
                        if (om0Var != null) {
                            nm0 nm0Var = om0Var.a;
                            Bitmap bitmap3 = (Bitmap) nm0Var.get(str);
                            if (bitmap3 == null || bitmap3.isRecycled()) {
                                this.Z[i2] = E(this.b0, str, z);
                                if (!TextUtils.isEmpty(str) && (bitmap = this.Z[i2]) != null && !bitmap.isRecycled()) {
                                    nm0Var.put(str, this.Z[i2]);
                                }
                            } else {
                                this.Z[i2] = bitmap3;
                            }
                        } else {
                            this.Z[i2] = E(this.b0, str, z);
                        }
                    }
                    Bitmap bitmap4 = this.Z[i2];
                    if (bitmap4 != null && !bitmap4.isRecycled()) {
                        this.Y[i2] = ef0.K(this.Z[i2], !z);
                    }
                }
                i2++;
            }
        }
        int i3 = t00Var.B;
        boolean z2 = this.D;
        if (!z2 && this.B != i3) {
            this.B = i3;
            this.F = true;
        }
        int i4 = t00Var.C;
        if (!z2 && this.C != i4) {
            this.C = i4;
            this.F = true;
        }
        i();
    }
}
