package defpackage;

import android.opengl.GLES20;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class aa0 extends b30 {
    public static final String[] o0 = {"peakAmount", "peakRadius", "peakLight", "peakSkew", "peakSoft"};
    public final int X;
    public volatile float[] Y;
    public volatile float Z;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public final int[] i0 = new int[5];
    public final int[] j0 = new int[2];
    public final int[] k0 = new int[2];
    public int l0;
    public int m0;
    public h21 n0;

    public aa0(int i, float[] fArr) {
        this.X = Math.max(1, i);
        this.Y = (float[]) fArr.clone();
        sp spVar = new sp();
        spVar.a("precision mediump float;\n");
        spVar.a("uniform sampler2D inputImageTexture;\n");
        spVar.a("varying mediump vec2 textureCoordinate;\n");
        String[] strArr = {"fboWidth", "fboHeight", "shortToUvX", "shortToUvY", "genPass", "genPasses", "genCopies"};
        for (int i2 = 0; i2 < 7; i2++) {
            String str = strArr[i2];
            spVar.a("uniform mediump float ");
            spVar.a(str);
            spVar.a(";\n");
        }
        String[] strArr2 = o0;
        for (int i3 = 0; i3 < 5; i3++) {
            String str2 = strArr2[i3];
            spVar.a("uniform mediump float ");
            spVar.a(str2);
            spVar.a(";\n");
        }
        spVar.a("#define fboResolution vec2(fboWidth,fboHeight)\n");
        spVar.a("$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        spVar.a("$E$hryRzqDJjKc0T4/wh1EBbuV9Ixqc06jCo5VyTJBOoe7RN5lVrLTC76MoeLPdDdWvCi1Qa25USvBT29bvAwsJQzjhcIeXJ0BWdWdThFlkC6ZkoU7vGIp6JfQlhj7tGG+2qdG9dgvoZ5Xlh6DCAgeecjEelGz/PbA7BN06jxBZvwfMsm5np1EJZbrCIbl3K+SB5klUBhZLPw3w4E8Nlhw2Y9xXtyDR9xO3SV3YEne361a6payif6MoYyRnj1ij25lJi5POTCSEJes0NWe7MNw0fJ4hwANCZD5ZwrtV2bFoHZknMOOMWZS7Z5MG/VhdfwG1ALaD2n0FzYAbqhZ5Uu0wOq2ydeOfpHD+JcHJ87hZWpHdWdOTs9jMV+ExN4G7vCMDqIlgi8nZnrnnJaLFskmXHoEm3xx+cp7Wjol3bgFXLsDM2rsCM1p+JWaW+ljZPEfhVaaisenWaUPEhfiEw8jcUFlB/QR3WmmrgHdhDXoSkzo75dLhX7EcqJSBnuw0QAaqImh2DU5SyC7HLz6rl+S8sSKs35dSNuruThdN83c2f5w7c/9p91bYVIrH8ck6176s2FL5RYKKYuSeUR6vp89P8yhw4fhoxbY2jd3dQ3p01akk9NDj3wfOVgZxjwwRDIt8UyixUzmJv0OkjY6DZWN0gWjD93NMtwOq+zwPIHgYXC30iPWOfV43HBIiM5DAY82IQ8Hqebn1tEg26L6ZUeg2Pv+nse/NCGYSdMNKQ6d11zgTMd6NYVOgkvpYSHPL07tXozyvwDEiQKII28M+BJL8SHR3vcGkkyr2eApdRlL8R8qnub8a6vcJ9wBWqdW3BelKXgaSRW9g0qzLC+IiIb031w==");
        spVar.a("$E$CcnIuWGW4+2V6ufEdq2oITNRPnq3l7IVWb8R70Zx+KKjwz1B1sTQkJZljhoOi4bUO/1HaOqly5TLni3RSlEUBSF1zOLSvmoYVIdtYId8SSkHzT178d2Yv701GIyNUXb3qzcp7pWB+kLi9jsSOigUJEGsdiH9zDN8vCsLdLj2O7o=");
        spVar.a("\n");
        spVar.a("$E$MlRMJcD0vvp32iFVAl1B7Mju+KS0u7o2ZDYp+2z9N0J5Hy3dq6gUpjITXgP9qGbo7Tiz3QJaXl7RoDWIE1aZI5k3u5iwEgAP6T9ZyM9UQFT7iWnT4XG500dHWZn4J5a/pX+PGTziitSbQbZ17+o+jhcJvIBUrfxZooak3Bt/NFOepDkuPYac4656iRitTZCFBWc+Jbw/eImBWL9RRbMSVCxQ1SoN5ReRysbisFBIQsmOPbVk9ivfTi5qR2ATHTkww1KgkKt8Ynzp349/wZKsguPWHu6jF93DTFcgBeJGPZsLM14zi3XCQaD2ZXx5SYeJI1foC5OR4XXfD0J8sE4+PbzUdU3E0Kkgvwkj0b6nDkBE47G8NKjMmcq1YZg+gbBd1dvwUU4VPLSh1ueIIrf5/6UlRzqI0hKbqKGgsqCTCkdfUfd+IhkKFvf8e5Q6Cp/1gBEBhAGrzGBZntsho+uDCgA7D9rr5uipb7IK7PtevC7t9H4xeE/YKtf7vX+11P/JAJQYf+/6pmdle3ljQ/fO2lJuaFYxr3N556GHkA8dAiDuVIPpF16hAvntwneHB3oUOjGDu7TgBwlfNSCizxpZ5g+eW4g1QXXbjXR0m0o/yifFIeNycez79zB6uvSLLlwVlOnUAqipTBFBnNs/myk8NcqrtOJlpZ5zL+0o4RV/FDU4BwBVLfNh6fD28BivjbLtv5E01czBg0CIyFFlqaxPOD5wMgE03RQ/57NFXIqe8qOALgQtmOHlwo8TD1rUa8eRSSgpfeQPbWinNH/2jue5Nl0IfJaH3LDjgWXc2P803medBeZURswO/5x2CnHsU3uZseoihR979Plec60Ba4qPejED1/DeAawPgy5VedH7xoc/KVpaP0F5JfTRC7awgKd8r1HYI5PGvjdEfW96ZXCGb61ZvGbybLdVyrdhiApYE2I=");
        spVar.a("$E$hJ8Ij3qzkmdhcJiW7V1GWcwkcVzfXaoM3Y5BIwhAI3KEWeOi8bxgKFeeW5mSClC0K0BmnQp7VGh4mOJOL/6LmVBWuWl7/gb58W3kb0+7ExxsQMAt93wVUL0m6yjITYLTTbhQpdpNRShaWrfxGaT3RGmu7zcllnPt4D+NQiyX+a6JjQJUnM0+UhbzFFTRu6Eig/KxTb7C/OzMtrhnox5CghC/0ekVuhmlfLyQ5iI4Rr5nJ++1fPtD08IUg5fpKuQb5keVB/sW6SO+pquC6v8+NpN/zEqXRc3F1BrbIcbIIOE1RGYKlcJTxYoBTTHN1jcMITeuCkCOH9SZosqqrU9r6hjlC/pUIjGp1eNnYYQTgUoFYiagR18qFSxfNuAy2zlJMX//9u+XgMUWfec0yrAgKv8LXw3oLZB2SfrFaMPfIQIEqfzOLkvyGrTaEMzFLVA+BWqCHxfFXJAsczggjS8qDCcCtDtEMQ5pBCSVVX53QG39JWmpRQsPEWTfah9UVBPgLgKOt/VyUsArGX+0eHJJnA==");
        spVar.a("void main() {\n");
        spVar.a("vec2 uv = textureCoordinate.xy;\n");
        spVar.a("vec3 color;\n");
        spVar.a("vec3 texUv;\n");
        spVar.a("$E$gCHPKBoZ7IEGjZ01LXSL04wRAS4+9u0f0o2S/ryC878V1s2js8H/k/PbwUXA008kgPlCpjTmPq2J+i7nYRT8DtSafAVAWrZ7b4S6NICJSQ7PtAaxWEORV1ZjsE+ZZRR88Eu3G+hVTGir7xImW6BVoLFwEyp11nm6DoUcYuLWsIJhkie7YE83bBTQRQFh1Dp5YnJHF/60wpDVDlhM78mQjUZoXtPVjGb16xd3pSL3gWb7cfEop//knjPr+bwwXBJn/h/dL+ccGjxdwxpXUqbhTVy/dN51oaBK5TAGc8/2OJ43SWG3EOu6c57IVHrwJtLsHdcDHNAS+hvrvbJAR3ARYwHf+ynPe51za/GyZXZgs+ZYQLTEeOSw5dCFRrhOA3PCfjVWCFN3NIH6gA3/WgOc5VByii2wZaLpz47ZKoruoWjHvO1+y7+PByfrAHnlutg92J1Ml8vcnOjO0NX7kqDiBKz1kWa+5mtMtTHH6mhBRQlVmUA2GIHfJSQYuN5Fz3EHSO2ssWl+yA73BTb+Wo4AKa6VaPSnsq6XPI8bX8xfFZtKYNGdtY9wQtwYXAKYSCa0R3MRmeYPianiT/gi0ianUOGoyP936PS22wAT67SdsnIyGML/epFJfKU+4nQfpjbgFpx70IxpXPdp917LbBwR3QiLJTM5K/RQ8QHXvkI+/PUxP+d1aIhJjFcBu8Iumnn4PXpZDKlbAz6oSbDY377CE8n/U/YruVxRWwoWmZkGXcWr0eXwBEYXx1SZb57Gq5dEM4PgoZftYjIEH5gg2q2JGl/1FYFCcJRLDalSELNM683yIV6ekSKz63JHdeMbZE2an8cn99huY6hAc+3JZOAWkCAE3n2aHqffm85lmLjZSrk5/xGkTK+N00kLxH/sFrpzcj1zHJ0utbrNVHKcqBFjGENimpL+ey/QNw3b+RMWxJx4KYUdOI2r/PG98r4S0OOUfg/S915CJRdJFmlSrnSoy4gmkKGJGJ59sL18tOlK9pVPFfW2AoXI1Ok+OyXIeIbD9eZjvx+A+Ly0QI2g1baDSS+IGT4/b3TE/6t/O5c4720fK8ZlqJNGrGsOaR9Qfpvxl/mLczt1klmyvkdiUcTHYqfm7ZYkWpkzIbEwDEWBfRfDZVUf4fV8pTdoM1Zhtan+RZMCRea6Rwd7Uu988zcJpjVinM4gF+ybXhTJlW9cTrkyQSMDGyLSzlydSbht6DAH4zhJ2I99+zgSP0RVfQqCAnFcp13h0Krs2SS+06rT9g2MVXGlV+UMoe3N9nk9q/EXkOasEMX1VsR8xXD9FETmUHFAFkE09UVMDmQ7mogBAcBTs2es03RpQQ+ZpHssDlh8LpSZI+38NGCFKJzHLkbJIbrWHUpAg06M1sshJozNd/VPJfqUkYTbw6cfnntmkvUcf2UorEdbiJmiSVFCYeQVskdEKzslj3xFQO5pyhzUv8ftxx1mCCu6GGAh3uCPvbbtaodz8qfar5m1pKTTgg2NJpaBvezxsPdzsCNUM4By5YiU3zZarOTjYD1GTWVMkYIOmnkXJsa25+6dvAGoR2cAtgxoGImuGaG7GcxlUr3rqdLwfZNBAa/Uw7faUSPSNclkEzSZnSD8J0mnWDC16ikzegkSLEaGNxTJ0MFkROdWEwPEAjF8trb84IgdiuHBT9n50XK17m+FLcrTadwhSm67ruAcm9b583naTVb/uKTNVadN6VWTEkhO0JHnbxU0HEOmbzBhu1T//w3L1bU1C/cnTqKlHPWfpO/Q5HnBO5X1RWfn8zFvPrbdnmYk9W/TglRFg3aQiZzyJuDeCIxhffbGNg==");
        spVar.a("if (genPass < 0.5) ");
        spVar.a("$E$2L/1cehvVFn3tzmxJX6THIBqpczgDGRlnmIdPopkTwdYuWQGiEMPjMh7DQj/GyGxRLLOdVVITkQIii03ya8jLoeaj8vvJoF7f5mNMaMqWRSXFPVqp1ReG+gOwRxOh7exyOzKZYUBfblkSK+7OMmNKivnxOBw9Zi9Giuq/yVZiL4alQ094qSioozqNV1C3AYDZ6GL7bG9cWKrfzpndvKfOZcBxI7CkYixGvyKGmgSsdIXuCdJXaRoufNHyJ9zSsldp1bos1tUrYJ5OMIuHQG99HbCwoXNBDQGGAfyKXO3PjKN2usaNrz5N5Zv7T1LgvUWcV9fsmfa72VD0IkThWudaVOP0wrl9nnrzTJfqjedxP+AIUTzuU0IxahS3hhFNnCTPqfkuJh3831vFU+zcmr9qdIO2JLyMxkXZeeB9VI6jtu+w4l9yjZIti5dig2HTXxQLKT08nqYxqtKTlpLgUbt3r5bAuGYxTYVbhpsVTgAlvLQon0pC6drWm0XtJKZtGvMq2TL6JX5d1EJGIa76saDBdFhbPeglLbarUO39Wu+kPmzsHZMFu45FnDw1wI7JsgxVTFhfnktCbsg0Jr/ha+OBaCDFiCSZJCsRgMhA98a3s5fLP/58/yNtDsfHVsAkRfB/+oT6OTVLDx5s/65xf3FhUuMHRSkPPVEFErCvYmahuDLW7ATb0MWNL7ZiiG0NbpefoyxMALy47leh4uP87iEg9IvsfisPuCE75PUiOOrXaI75Zst2zbwYpfM7MsmTStnyc7YzCAmhsWpU+/A1SHBQdslcYLZUw5pKVdV9Zvq0BT+6s7SZoeqrXd+HdDT5R2Hib2Z/vP4Wc7xdGaxDyB+ogthBIrLhqnz9isNgvCYS/obIzBGUj0qX2ahqVtOK/g3GZsCnQ6W6lYHRw7vxHn16IXhQlkAM8d6HVuJ5MtEKP0Zm1q35O/rZPuWNa9JFSTeIkim2BqK8TDf1m3YDx/0QJMkXY0fV53FSehHdFpKEhRI5H2Q3UnV9oRh5PN2Tv2JAq+J5LU13mxGRIMQEDrTu2HKXqASSCjufLkYbIjkrPS9Fw+w3+aoq5JU1HYCYM8M0bMeTReNbab9IhdJ3FBiVZ312bUTuY58Wvg7uvg0F+zwvTxe+DcjkcZYuSoilF2+NiLFbI5yze8IUNMSkC2Rr+qPEcwA4AR5JMqflVzZVBYfsOxVcrjPSeNYmpJFqfaQxgjtr9xPKNdFW3Ct5gu2llWHf7vYPpl7mqlwlWkgDNSXnC0dLLoXW4vO7csa3tAJ4Z3JgYyZs9Ukhq8C4YZA60LJo7l217HUnQ2lakuAfcNAl+VybmgFLUNWkpR1VasmIOACwkY0HAiwBo04UfEyo7T4Vll4PHbTPZAntSOEA3wZcATAYL/r06Bm+SX7Ly0B0Jap+/9iISTn20NdR5un/tR74NpGXZHoP+rfM1HWcdLqKTEqgV1j2nMBBdRFalrWTZmX7SarWtqM/MkVYIXqh1qK3KdQ6sqY4xX+3c5CzxVoNM/6sWb/NGAmQMbT/wTCX20DhwkIlTxtOKlnk++X/rkPsDwZ8XTM86+vbd8LdvMvNh8TFuIKe26PEH7GJHPqfqdMjy2vuZhifMU2I4LA1w==");
        spVar.a("$E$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");
        spVar.a("gl_FragColor = vec4(color, 1.0);\n");
        spVar.a("}\n");
        this.q = spVar.a.toString();
    }

    public final void C() {
        int[] iArr = this.j0;
        if (iArr[0] != 0) {
            GLES20.glDeleteTextures(2, iArr, 0);
            iArr[0] = 0;
            iArr[1] = 0;
        }
        int[] iArr2 = this.k0;
        if (iArr2[0] != 0) {
            GLES20.glDeleteFramebuffers(2, iArr2, 0);
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        this.l0 = 0;
        this.m0 = 0;
    }

    @Override // defpackage.g90
    public final void b() {
        super.b();
        GLES20.glUniform1f(this.b0, this.B);
        GLES20.glUniform1f(this.c0, this.C);
        int i = this.d0;
        h21 h21Var = this.n0;
        GLES20.glUniform1f(i, j20.o(h21Var != null ? h21Var.g() : this.B, this.n0 != null ? r2.f() : this.C));
        int i2 = this.e0;
        h21 h21Var2 = this.n0;
        GLES20.glUniform1f(i2, j20.p(h21Var2 != null ? h21Var2.g() : this.B, this.n0 != null ? r2.f() : this.C));
        GLES20.glUniform1f(this.f0, this.a0);
        GLES20.glUniform1f(this.g0, this.X);
        GLES20.glUniform1f(this.h0, this.Z);
        float[] fArr = this.Y;
        for (int i3 = 0; i3 < 5; i3++) {
            GLES20.glUniform1f(this.i0[i3], fArr[i3]);
        }
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        C();
        super.d();
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.b0 = GLES20.glGetUniformLocation(this.u, "fboWidth");
        this.c0 = GLES20.glGetUniformLocation(this.u, "fboHeight");
        this.d0 = GLES20.glGetUniformLocation(this.u, "shortToUvX");
        this.e0 = GLES20.glGetUniformLocation(this.u, "shortToUvY");
        this.f0 = GLES20.glGetUniformLocation(this.u, "genPass");
        this.g0 = GLES20.glGetUniformLocation(this.u, "genPasses");
        this.h0 = GLES20.glGetUniformLocation(this.u, "genCopies");
        for (int i = 0; i < 5; i++) {
            this.i0[i] = GLES20.glGetUniformLocation(this.u, o0[i]);
        }
    }

    @Override // defpackage.t00
    public final void y() {
        int i = this.Z > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? this.X : 1;
        if (i > 1) {
            int[] iArr = this.k0;
            int[] iArr2 = this.j0;
            int i2 = this.B;
            int i3 = this.C;
            if (i2 <= 0 || i3 <= 0) {
                i = 1;
            } else if (iArr2[0] == 0 || i2 != this.l0 || i3 != this.m0) {
                C();
                GLES20.glGenTextures(2, iArr2, 0);
                GLES20.glGenFramebuffers(2, iArr, 0);
                GLES20.glActiveTexture(33984);
                int i4 = 0;
                for (int i5 = 2; i4 < i5; i5 = i5) {
                    GLES20.glBindTexture(3553, iArr2[i4]);
                    GLES20.glTexParameteri(3553, 10240, 9729);
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glTexParameteri(3553, 10242, 33071);
                    GLES20.glTexParameteri(3553, 10243, 33071);
                    int i6 = i4;
                    GLES20.glTexImage2D(3553, 0, 6407, i2, i3, 0, 6407, 5121, null);
                    GLES20.glBindFramebuffer(36160, iArr[i6]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[i6], 0);
                    t00.s(6407, i2, i3);
                    i4 = i6 + 1;
                }
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glBindTexture(3553, 0);
                this.l0 = i2;
                this.m0 = i3;
            }
        }
        int i7 = this.A;
        int i8 = i7;
        int i9 = 0;
        while (i9 < i) {
            boolean z = i9 == i + (-1);
            if (!z) {
                GLES20.glBindFramebuffer(36160, this.k0[i9 & 1]);
                GLES20.glClear(16384);
            } else if (i > 1) {
                GLES20.glBindFramebuffer(36160, this.L[0]);
                GLES20.glClear(16384);
            }
            this.a0 = i9;
            this.A = i8;
            super.y();
            if (!z) {
                i8 = this.j0[i9 & 1];
            }
            i9++;
        }
        this.A = i7;
        this.a0 = 0;
    }
}
