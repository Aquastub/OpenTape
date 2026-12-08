package defpackage;

import android.opengl.GLES20;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class oc extends b30 {
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public int b0;
    public int c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public h21 h0;
    public boolean i0;

    public static String C(String str) {
        boolean z = str != null;
        StringBuilder sb = new StringBuilder("precision mediump float;\nuniform sampler2D inputImageTexture;\nuniform mediump float shortToUvX;\nuniform mediump float shortToUvY;\nuniform mediump float blurSpacingX;\nuniform mediump float blurSpacingY;\nuniform mediump float blurTapsX;\nuniform mediump float blurTapsY;\nvarying mediump vec2 textureCoordinate;\n");
        if (!z) {
            str = "";
        }
        sb.append(str);
        sb.append("void main() {\nvec2 uv = textureCoordinate.xy;\nvec2 s = vec2(blurSpacingX * shortToUvX, blurSpacingY * shortToUvY);\nvec3 c0 = texture2D(inputImageTexture, uv).rgb;\nvec3 acc = c0;\nfloat w = 1.0;\nfor (int k = 1; k <= 16; k++) {\nfloat fk = float(k);\nif (fk > blurTapsX) break;\nacc += texture2D(inputImageTexture, vec2(uv.x + fk * s.x, uv.y)).rgb\n     + texture2D(inputImageTexture, vec2(uv.x - fk * s.x, uv.y)).rgb;\nw += 2.0;\n}\nfor (int k = 1; k <= 16; k++) {\nfloat fk = float(k);\nif (fk > blurTapsY) break;\nacc += texture2D(inputImageTexture, vec2(uv.x, uv.y + fk * s.y)).rgb\n     + texture2D(inputImageTexture, vec2(uv.x, uv.y - fk * s.y)).rgb;\nw += 2.0;\n}\n");
        sb.append(z ? "vec2 r1 = GLOW_R1 * vec2(shortToUvX, shortToUvY);\nfloat glowMask = 2.0 * glowW(c0);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2( 0.924,  0.383)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2( 0.383,  0.924)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2(-0.383,  0.924)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2(-0.924,  0.383)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2(-0.924, -0.383)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2(-0.383, -0.924)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2( 0.383, -0.924)).rgb);\nglowMask += glowW(texture2D(inputImageTexture, uv + r1 * vec2( 0.924, -0.383)).rgb);\nglowMask *= 0.1;\n" : "");
        sb.append("gl_FragColor = vec4(acc / w, ");
        return fo.s(sb, z ? "glowMask" : "1.0", ");\n}\n");
    }

    @Override // defpackage.g90
    public final void b() {
        super.b();
        GLES20.glUniform1f(this.X, this.d0);
        GLES20.glUniform1f(this.Y, this.e0);
        GLES20.glUniform1f(this.Z, this.f0);
        GLES20.glUniform1f(this.a0, this.g0);
        int i = this.b0;
        h21 h21Var = this.h0;
        GLES20.glUniform1f(i, j20.o(h21Var != null ? h21Var.g() : this.B, this.h0 != null ? r2.f() : this.C));
        int i2 = this.c0;
        h21 h21Var2 = this.h0;
        GLES20.glUniform1f(i2, j20.p(h21Var2 != null ? h21Var2.g() : this.B, this.h0 != null ? r2.f() : this.C));
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.X = GLES20.glGetUniformLocation(this.u, "blurSpacingX");
        this.Y = GLES20.glGetUniformLocation(this.u, "blurSpacingY");
        this.Z = GLES20.glGetUniformLocation(this.u, "blurTapsX");
        this.a0 = GLES20.glGetUniformLocation(this.u, "blurTapsY");
        this.b0 = GLES20.glGetUniformLocation(this.u, "shortToUvX");
        this.c0 = GLES20.glGetUniformLocation(this.u, "shortToUvY");
    }

    @Override // defpackage.t00
    public final boolean w() {
        return this.i0;
    }
}
