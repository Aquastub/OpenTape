package defpackage;

import android.opengl.GLES20;
import android.util.Log;
import android.util.SizeF;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fl1 extends b30 {
    public static final String[] e1 = {"trackAmount", "trkSlipAmount", "trkSlipPx", "trkHeightMin", "trkHeightMax", "trkCount", "trkModAmp", "trkSparkle", "trkDriftMin", "trkDriftMax", "trkBreathMin", "trkBreathMax", "trkBottom", "trkBottomDepth"};
    public static final FloatBuffer f1 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer().put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    public static final String[] g1 = {"trackingLineCount", "trackingLineSpeed"};
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int H0;
    public int[] J0;
    public int K0;
    public int L0;
    public int M0;
    public int N0;
    public int R0;
    public boolean S0;
    public boolean T0;
    public int U0;
    public float V0;
    public int W0;
    public h21 X;
    public float X0;
    public int a1;
    public float b1;
    public aa0 c1;
    public ax d1;
    public int[] f0;
    public float[] g0;
    public int[] h0;
    public boolean[] i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public float q0;
    public long r0;
    public final y4 t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public int[] z0;
    public long s0 = System.currentTimeMillis();
    public int y0 = -1;
    public final int[] E0 = new int[18];
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public int I0 = -1;
    public final int[] O0 = new int[g1.length + 2];
    public final int[] P0 = new int[2];
    public final int[] Q0 = new int[2];
    public final long Y0 = System.currentTimeMillis();
    public long Z0 = -1;
    public final sp Y = new sp();
    public final sp Z = new sp();
    public final HashSet a0 = new HashSet();
    public final ArrayList b0 = new ArrayList();
    public final ArrayList c0 = new ArrayList();
    public final ArrayList d0 = new ArrayList();
    public final ArrayList e0 = new ArrayList();

    public fl1(String str) {
        this.t0 = new y4(str);
        this.Z.a("vec2 uv = textureCoordinate.xy;\n");
        this.Z.a("vec3 color;\n");
        this.Z.a("vec3 texUv;\n");
        this.r0 = System.currentTimeMillis();
    }

    public final void C(float f, float f2) {
        J("cam_yiq", "$E$t45K/IgyRzAV8dKcK5v20lWi6RxnDaCpT/kIU47kxi6o/0d0neQ5yI+wHN9ILj+uVs0DX4StiyKHh9SRlOB8EF0Kg8MOO5dFBcF/J69XAzch7431TVE7SjKEPKqTZhnx+xiYo4fCrhbhM/QQtCU53m9Q7lk8dLW662g09L6cUIyHrccQc5v8SyPkaMe/BQTNZLTtKdWftNOKy3XXDnzXZB1xTH/p/a3YjOF+0ASjxwJtuHVHpz8asfTxyu02cCyaMXHAKgfi8LoWA8XCrQTCPg==");
        V("shadowsToBlack", f);
        V("highlightsToWhite", f2);
        V("shadowsBase", f);
        V("highlightsBase", f2);
        k20 a = k20.a("blacks", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f, f);
        y4 y4Var = this.t0;
        y4Var.h(a);
        y4Var.h(k20.a("whites", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f, f2));
        V("blacksUser", y4Var.D("blacks", "blacksUser"));
        V("whitesUser", y4Var.D("whites", "whitesUser"));
        this.Z.a("$E$laTIk/qy80XXEN3wN6/CAPtTTCbNr3DRcdNl7A+dN0v2hI1cg/j3082Y5OTCxHIG91unNONXBtmAcwUxZLqgkmuM1REwEIXsNSfZRwwKwq7MB5Q6JRxuc1Qvu9yaV0KOCZFMGrgkG9yrGxq/sFjtPysbljPPQ/AB6jCMW3T0hYCDHn9t2HyGHX500LWBqn7hjELa5xcdoIpxmCX42r1MOzOecd7j4inFsULY/v1wKo2DDLN7vDKwKh7r1jGtvx+ckZg+Cx/FoxJYLyVIddLB70OEWOFIYGPf+w9SJsnZ8/7ZqhE/vXXRnZSXKKwLPqgKZCh0hMwktb4pyHrJF/cyCKptKPPXNoQDGoXFSXcbe94W/nV0a6006UKVKNhNISF46UljkxjlfH4No5jf3lHG5pdGOpUvilnGd9OB9r1fRwBJ8iRGzYz3mgqRtueJ20m5ADvIn7FYHFw2WjQy0yQeJkaPyEjfw+C8jmSpOKDc8/ifXBm/ZSzdMaiNRh0zqUe1wVtXdfc4qIdkE+hGQfqOOcMBpF+fCOzeFzeHi659bkI=");
    }

    public final void D() {
        J("luma", "$E$CcnIuWGW4+2V6ufEdq2oITNRPnq3l7IVWb8R70Zx+KKjwz1B1sTQkJZljhoOi4bUO/1HaOqly5TLni3RSlEUBSF1zOLSvmoYVIdtYId8SSkHzT178d2Yv701GIyNUXb3qzcp7pWB+kLi9jsSOigUJEGsdiH9zDN8vCsLdLj2O7o=");
        V("apertureAmount", 2.2f);
        V("apertureOutline", 1.0f);
        V("apertureDist", 0.0065f);
        V("apertureCore", 0.01f);
        V("apertureLight", 0.25f);
    }

    public final void E(float f, float f2, int i) {
        J("cam_yiq", "$E$t45K/IgyRzAV8dKcK5v20lWi6RxnDaCpT/kIU47kxi6o/0d0neQ5yI+wHN9ILj+uVs0DX4StiyKHh9SRlOB8EF0Kg8MOO5dFBcF/J69XAzch7431TVE7SjKEPKqTZhnx+xiYo4fCrhbhM/QQtCU53m9Q7lk8dLW662g09L6cUIyHrccQc5v8SyPkaMe/BQTNZLTtKdWftNOKy3XXDnzXZB1xTH/p/a3YjOF+0ASjxwJtuHVHpz8asfTxyu02cCyaMXHAKgfi8LoWA8XCrQTCPg==");
        J("gauss_row", "$E$MlRMJcD0vvp32iFVAl1B7Mju+KS0u7o2ZDYp+2z9N0J5Hy3dq6gUpjITXgP9qGbo7Tiz3QJaXl7RoDWIE1aZI5k3u5iwEgAP6T9ZyM9UQFT7iWnT4XG500dHWZn4J5a/pX+PGTziitSbQbZ17+o+jhcJvIBUrfxZooak3Bt/NFOepDkuPYac4656iRitTZCFBWc+Jbw/eImBWL9RRbMSVCxQ1SoN5ReRysbisFBIQsmOPbVk9ivfTi5qR2ATHTkww1KgkKt8Ynzp349/wZKsguPWHu6jF93DTFcgBeJGPZsLM14zi3XCQaD2ZXx5SYeJI1foC5OR4XXfD0J8sE4+PbzUdU3E0Kkgvwkj0b6nDkBE47G8NKjMmcq1YZg+gbBd1dvwUU4VPLSh1ueIIrf5/6UlRzqI0hKbqKGgsqCTCkdfUfd+IhkKFvf8e5Q6Cp/1gBEBhAGrzGBZntsho+uDCgA7D9rr5uipb7IK7PtevC7t9H4xeE/YKtf7vX+11P/JAJQYf+/6pmdle3ljQ/fO2lJuaFYxr3N556GHkA8dAiDuVIPpF16hAvntwneHB3oUOjGDu7TgBwlfNSCizxpZ5g+eW4g1QXXbjXR0m0o/yifFIeNycez79zB6uvSLLlwVlOnUAqipTBFBnNs/myk8NcqrtOJlpZ5zL+0o4RV/FDU4BwBVLfNh6fD28BivjbLtv5E01czBg0CIyFFlqaxPOD5wMgE03RQ/57NFXIqe8qOALgQtmOHlwo8TD1rUa8eRSSgpfeQPbWinNH/2jue5Nl0IfJaH3LDjgWXc2P803medBeZURswO/5x2CnHsU3uZseoihR979Plec60Ba4qPejED1/DeAawPgy5VedH7xoc/KVpaP0F5JfTRC7awgKd8r1HYI5PGvjdEfW96ZXCGb61ZvGbybLdVyrdhiApYE2I=");
        V("chromaBleed", f);
        V("chromaDelay", f2);
        V("chromaTaps", i);
        sp spVar = this.Z;
        spVar.a("{\n");
        boolean z = this.T0;
        StringBuilder sb = new StringBuilder("float ccN = max(floor(min(fboResolution.x, fboResolution.y) / 240.0 + 0.52), 1.0);\nfloat ccY = uv.y - ");
        sb.append(z ? "0.5 * ccN" : "0.5");
        sb.append(" / fboResolution.y;\n");
        spVar.a(sb.toString());
        spVar.a("float cbY = ccY;\n");
        spVar.a("$E$mVLOeZuIg93gLUgIxEV1AHkBvKJTiNX//1hhdWTgITmxjVkAge7Juhoq0bvGhiGvqLHtbWJTx0LrHZSZ7MtzncIadNrCoE5QUVwNRyzhJn6Je+GIyTjeRX9YPzpD8N/I0Y8w3SJvonShl3ZQxwA3yNIcBI7IUqcnYM1JIpl8A4DLEqTzzo0/FDAzp3nppLWkjHipgU/7/VpLh/KrsL8oq7Bmq4IrXcG3DBdI2evpmU3zebXh9ogQIEgPxZfi7xOOngV94AWQ3l0dUvT4sSexV7P8PXG2oBMcq0XdWBbzE4ebHZaIFh+lYG7CjQK2058oSZOfI2aWCeOGfczAENHUES6kvsss+FMt+XFeotS2KqVoU+3jFJD+s6aii7C1ON1TtwI9U0xj7vM73n+cGDXSdDpROQOYF4HO+P3/kL/94dLTaVtI7Dx8cdoNpBBp9Yiqxj6U2yYC0vo0MVr5L9d96QYXy6vSsBkdk55fVHsdAUysynq4+YWQHtYj4uQ8iVswTNe22drs2ouF2Gr8nro04hAiWOf9Ql6gnDJMARnqZ8VG+CPVS3PM+p7W+NE/HDBrGcXEMUvHc7ga8GlExG6a4bFQs2vnfSWsvq/YOZpItkiWMKQ5fLZQtJKQyfzZHDPUX6su6Z3Q2elhV/LtZycV0oFaJDz2cNgVp1yPPMsc4DE1ueR1OhTSVyo7ztsUMI2bVQmhJqiFL3IeYAOl4XQOx/Jv//NGUdSIi6Traskfq6Z7w/g2akoqd0ZZF/Y0SRmN283rdlU7+eacGeLgl5haGAV2HKM8Nffniq4KVE7+lR2RXe+BdHLQn03kA3FRlV57eMpwTWd8Lsc9jwLAwPCXa76d5CShNegmT9G0NnlWImu2tOKNGQNIRo3nozNzcV9beUx67tCcLIzuOU8y+cOjgkY3lJcihVD3KCOG5GrlGbRaawN7zEXhrs6zwfKuNAz3dAg5GzLJXxvkXM41TwRHrdQmJh4zRAY9lqP+/JwLqERyy8QVL1A1p+Zz8w5EbzuqGUtNZ/yMXdwyWlQtPo72jQMD4Lrava/E5qXBYLL0+uXzDcxdmW424B9F82A8pWtNtFUtWTcgJJUHhpIqjW5uge3x+kYB9fULlC/Sc5J0WaZTrtYGKnIebz6vbVr7kviu");
        spVar.a("}\n");
    }

    public final void F(float f, float f2, float f3) {
        if (this.t0.E("chroma_noise")) {
            J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
            J("cam_yiq", "$E$t45K/IgyRzAV8dKcK5v20lWi6RxnDaCpT/kIU47kxi6o/0d0neQ5yI+wHN9ILj+uVs0DX4StiyKHh9SRlOB8EF0Kg8MOO5dFBcF/J69XAzch7431TVE7SjKEPKqTZhnx+xiYo4fCrhbhM/QQtCU53m9Q7lk8dLW662g09L6cUIyHrccQc5v8SyPkaMe/BQTNZLTtKdWftNOKy3XXDnzXZB1xTH/p/a3YjOF+0ASjxwJtuHVHpz8asfTxyu02cCyaMXHAKgfi8LoWA8XCrQTCPg==");
            J("chroma_noise", "$E$JWB8XcGryFF+sIM8EI5teqD3DwTP1NHGWcY7tQwq7NV+fA8Y+5R6oFMOAoy24iTGB9SF/Xt5EuCKbzQI7uTc8Gh0dnd+/sgfAqNO0zYA+DEoPFW3cQQwQ+l0jXoMlPX4QUBBIzoVUYw73kWklRI6Tj374C7B/vRMAu+rYNhaJMTU4x5IOlLCtncbIR036456Bz2N3WwKDv/lwzmv72xDCDHnPmb/Gpdnq1OREbTwtjnUkhNKHBp1heqvhdbk4JN2XI8nv9F+ZOFfYmHNq5Gu/JrpItqSQmYVXo1V2vv6UgovEOwNQK6Io1BErVanigkBB5oA0E4Qs5aCDuaTAFoDMU37WHkA2FDowh1R9NLEmXGELZbiZ9E2PFsvKacF9KiVJ9CogPpXOoAaf0z1O9Ylu0JT3P81Pu5hOb0a+Ct2jgcFTkGaw7oj1aNWvW/Ka/hkLlzJnG64Vj+3nzBsEubUuA==");
            this.S0 = true;
            V("chromaNoiseAmount", f);
            V("chromaNoiseLength", f2);
            V("chromaNoiseHeight", f3);
            this.Z.a("$E$aL1vOdhHn1j6Y5bc88O2pfv7rs+u06PnSOQncl6YVNvu4fQEvH7nh5K/AtLvRxKkJdLwWLcIlHvgZGT/WXOnw5ou02jK9Y6m2cmG5aXvj4X/XvErGh9OYmIQ8RjUwwmavSlIX2kRt248J0V/OQxCa96oFvKqpdWSpGzJPm04DWef/mCYUvBJbYQz9u/DxxzT5X/+nVPdp/VZ+xoxGNLzNpmfZeg6n35FWQqBjKAUBYC3uM+HHbr3J21BR7YKBmJjoOt1vAmG/oucy5X2CvPJQHMUxzr6FEkfgG1ojG/z4+ktHGI+2Mf/CV5GAEZrPWzkAdz5+EQJGBhARhoSMqctEomZCRu7T+UR8ul0hvfJgjkD+YJot+snidwRVa2uYidZMtEPmVMF/w2fCCL4g8ciUFlSC/CamlTJEAAhevqY7bugKNR1iLI1tSZVNLMi1dn693Ib72JdfyZJJAUeDO+CRdVv5HGBQ6KL6rfHflW/o08pzCWq9cyvakRzofbq5EQi6QdoTuKavvARDxYZdVlPxaZPrKcUfddpqase3YtCKtjobqB3F/U0zUEhQ5TB1Li9Gnr3ofk1D4kaRXAHmWRmS87/iEH8hcs+m97zFozWX8z2ejbBPUEy+2VKUlS0r1yMEcHR6ePlcdP2RIstoKamaQeoWsuZXE62r9S5pnZ+fpNFoH1OUlYBwvp1TW4WrCQN/NK4JhNnSZKnw5TgUiP94Y0nabwipwHMW3aqNe7iu8HxuNHa69IHfYUg1/mCR+IF9I3GPZMm7PWsI+DIF5Tr6hGkrhGaF9sr1WPQvjYXSGSKTRk7j7H3eTYsnJZit3RbemulrNjfWd/wBXeucljnbJYq5KoVAo/gIp7vdqBBkvXOlTP0/1faxYAai36sSQGx");
        }
    }

    public final void G() {
        if (this.t0.E("chroma_phase")) {
            R();
            J("cam_yiq", "$E$t45K/IgyRzAV8dKcK5v20lWi6RxnDaCpT/kIU47kxi6o/0d0neQ5yI+wHN9ILj+uVs0DX4StiyKHh9SRlOB8EF0Kg8MOO5dFBcF/J69XAzch7431TVE7SjKEPKqTZhnx+xiYo4fCrhbhM/QQtCU53m9Q7lk8dLW662g09L6cUIyHrccQc5v8SyPkaMe/BQTNZLTtKdWftNOKy3XXDnzXZB1xTH/p/a3YjOF+0ASjxwJtuHVHpz8asfTxyu02cCyaMXHAKgfi8LoWA8XCrQTCPg==");
            J("chroma_phase", "$E$p1fa80Am50+k53IR3kxdzl7A7dLxyKipGNXk3Lu2ibWSboeFXOHPjU1g+c2hIgDxzLvAoJSb6lTmab0MAUwjqZsDwt/oiUtjOkjB1Hrs/b0nLxhYUKZVdcckvraRf0SVEnCmsZyiFlBbvcnW+5/MJqGAkMkiUNGvtYcICYRRPzWle0vBoTySdIZltKxlrniFJKSnspjZqqOX9uirqG7qsQfxKjyS/Om7zCQApnrAjC7F2AYdHSj0s0636ZZhGi9wk5THVVBe1qgpnQZcvGufS3BR5NOmtrtB2yiQs3gtwprgxqRziHEwEErzZAMGSWDGrvVsgRNvjzI8VwYhtDF9N0Gb2Wtp0FpDL8T4/5b6K3cIytaCP5ucFylzWkRXM31O9x7iIZ2SycwFxD3CONjXtUyBq2lN9TQ+c5Ny6naEmVk5Prm2ByufYvGWkOYK9S5GFvcL5cz/Cjm0y/LxqE7uyqTpY/9atxcjmudLU1L+bSWd40t47Dx10SPK/DhrFdOmSYHBm5Hdh3uz/7GBbm5tuo+IbFoQtsJIw0chr1Gz6UQnOPoPPSLp070CI+QKdVykX5Zf2QuO2rbtdHbiGiB+8GjrMdwcImQGs23v60ed2zKI5VJ4aavPT/zO6MfFe7DwxtYLvnci/cmc5W1hcnbbOaSQ4IBM0BRUeo2iCfu/GYuPZUQ1JZPFWRkyMlSIxPp8qj08/gaVA7iktt48quwTNCZ6Lt8jdXuYQDkRGCDycO7N1qq+/oNNwr/7UiVfRIGG");
            V("chromaPhaseAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            this.Z.a("$E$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");
        }
    }

    public final void H(float f) {
        J("contrastMatrix", "$E$fJTGh1BhjMLK9iBl2YDdKztUrANrGBbEmtFLArhBF0ZIc4dJ+55CSumnrRvEtMRWTTRatnbLydSjEGVSG6+xjRXKHoRhpgRfvfqR7n0OrebXwZAC3VcMC1qZ3Pq/ACqCrYAfB240sN/7VMiDMhMVz6Osg2yLYBe87PLNeKQU2tAkcU0J+g70GJBIHDfgGkOzEh7Or/j+egMQuWUwNWYmQUXxHi4aLCWWi7ZgM7ugtjg=");
        V("contrastAmount", f);
        this.Z.a("{\ncolor = ( contrastMatrix(contrastAmount) * vec4(color, 1.0) ).rgb;\n}\n");
    }

    public final void I(SizeF sizeF, float f) {
        float width = sizeF.getWidth();
        float height = sizeF.getHeight();
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || width == height) {
            H(width);
            return;
        }
        J("v2random", "$E$O0WMRVQFfDp48diC3n0s+3f96IWLLeY1jwagU7nIX3PuxVhIIAMoXezp1DHHpoCt5fNLxCki9TNUqOKaGwUSKwoR/8iDbmqUzWGAX7zObHBT62g0NT/gfZ9RXmlsF3xl7zhGs7tqWp2R35G9ilC2Drz7Qle9XhADhsKpdBj+YEK69JZDu6dAfxU29Ahu2qWLbZZKOqa1onBgYSL1il8qV6pzmdHscXTkLBQ5HuDVwh4kB2QLT2VUnZ1RvYCR56/MmLLEqOWuHe/K+SlMGgwQIVS+tZ1cH5f2CqpjLgTuQ5Zb5myOkKlDK/ZLgf5pgZpDoUBP1+UMlMlY2lXUgMqMY+ULokhoiOiRQ6OpIYd0SLRHj/UrE/blpyodT6PpXyz6NTo9TiwWVAXR28vvJRZKKQdHF2hhOAkr4k0eSHaG4BB2t42nCiQGHlSEyL1EoOT4EoP8bQvpqTD+83S+7+iDJAavybEnWbaAcdeOPeWz5ofm1op27b/GGsuCAXMNuRzAf9PbYufsVg58oh4DQfa1bx3qNmiYSAOinx+D9VC2VBb4BDbG5iRt+NRBiq5tkR4Rpl2+3pE67RDKaKIHcprxmA9Q+KB8S7CkvpF0g4IjiM0=");
        J("contrastMatrix", "$E$fJTGh1BhjMLK9iBl2YDdKztUrANrGBbEmtFLArhBF0ZIc4dJ+55CSumnrRvEtMRWTTRatnbLydSjEGVSG6+xjRXKHoRhpgRfvfqR7n0OrebXwZAC3VcMC1qZ3Pq/ACqCrYAfB240sN/7VMiDMhMVz6Osg2yLYBe87PLNeKQU2tAkcU0J+g70GJBIHDfgGkOzEh7Or/j+egMQuWUwNWYmQUXxHi4aLCWWi7ZgM7ugtjg=");
        V("contrastMin", width);
        V("contrastMax", height);
        V("contrastSpeed", f);
        this.Z.a("$E$oE8073afh0/EiB2VAe6Lu40QdlqsSciMxQ/nykxVP3+KClKIH0slmfS0YoDI9Fv75mUXPQB+ynhTwRQMLgepUnTwgIB+DEx66QGlG+yTIweWid2DXan2RRIQSnfrFGhllGFqUVXEcnhow7p1FYM+imFyVEJcMp0AU9tdQCWSUoqK8yMUBOUCjdzqPEkLJg0NI1d91PqsnE2OWek06knLgA5a/rvCkeZ2zYP5AbE5WMrqFJyGhDEwv4nhHE4VnimCHcH8aatnrFHTQT3znwCmqxv1VhPiLpr15lhGPbnlVKeKK9sZlMwopsnItG+Uz52S");
    }

    public final void J(String str, String str2) {
        HashSet hashSet = this.a0;
        if (hashSet.contains(str)) {
            return;
        }
        this.Y.a(str2);
        hashSet.add(str);
    }

    public final void K() {
        this.S0 = true;
        J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        J("tape_wobble", "$E$hryRzqDJjKc0T4/wh1EBbuV9Ixqc06jCo5VyTJBOoe7RN5lVrLTC76MoeLPdDdWvCi1Qa25USvBT29bvAwsJQzjhcIeXJ0BWdWdThFlkC6ZkoU7vGIp6JfQlhj7tGG+2qdG9dgvoZ5Xlh6DCAgeecjEelGz/PbA7BN06jxBZvwfMsm5np1EJZbrCIbl3K+SB5klUBhZLPw3w4E8Nlhw2Y9xXtyDR9xO3SV3YEne361a6payif6MoYyRnj1ij25lJi5POTCSEJes0NWe7MNw0fJ4hwANCZD5ZwrtV2bFoHZknMOOMWZS7Z5MG/VhdfwG1ALaD2n0FzYAbqhZ5Uu0wOq2ydeOfpHD+JcHJ87hZWpHdWdOTs9jMV+ExN4G7vCMDqIlgi8nZnrnnJaLFskmXHoEm3xx+cp7Wjol3bgFXLsDM2rsCM1p+JWaW+ljZPEfhVaaisenWaUPEhfiEw8jcUFlB/QR3WmmrgHdhDXoSkzo75dLhX7EcqJSBnuw0QAaqImh2DU5SyC7HLz6rl+S8sSKs35dSNuruThdN83c2f5w7c/9p91bYVIrH8ck6176s2FL5RYKKYuSeUR6vp89P8yhw4fhoxbY2jd3dQ3p01akk9NDj3wfOVgZxjwwRDIt8UyixUzmJv0OkjY6DZWN0gWjD93NMtwOq+zwPIHgYXC30iPWOfV43HBIiM5DAY82IQ8Hqebn1tEg26L6ZUeg2Pv+nse/NCGYSdMNKQ6d11zgTMd6NYVOgkvpYSHPL07tXozyvwDEiQKII28M+BJL8SHR3vcGkkyr2eApdRlL8R8qnub8a6vcJ9wBWqdW3BelKXgaSRW9g0qzLC+IiIb031w==");
        V("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.Z.a("$E$HNKmFonwjPHXe7FQFq3XDgDl9PaYKNjj1vcj4mD39ldHhfMAivNW1gy6KntF+G4FzNi/lm+BuqUTpbMPWA0YcUcilaR6cLN9u8BUVOxvBpir+nNDCcbQOXi5JWYBLxMbeFsa9St6e7mYpFl2H7h4iC5EMP/gOksQHtHzyPym+S6qYGOpcK31IAzRuHRzt2JsIP6nxPnYi3EL+bxGLRozOTZHiPWrfIuWhFgMaWG4D6hDmRVkr7QIRMTExir0viE526oyny7tgokb2c6/JNhE//f6wbovV0NEvnhYtK5c3qQWcOz+wwaI2FqrRxdqZqaVyWILCD39OzxIq0AFBXkWYdgXaJa25uDpgcavgJLpcjr/xQ6X+VxjFApgnW3TNJp3KK5Xfy9HPPql0tTLTn+a9yz0vESw4JcgULkxUDiuXBXu5Z3+OAjKsf4PAWCsOUUkNZgNK074XfUoTZfGZHwPbTzo5CQAAKkk5xirJCh1bP20uimELoQrPyHIj7nVb5iCcHqwPIsg/4BDtZvx7b09eFFB+wEx3Ip/JayygvSrrswOrB0FjruvA66XQqtybMJO5cl2HC3T862+/2bd7nF1O4ICrFV223qlJ4oJxO/Nh0ncOHV2oHg7+Ieak7ivR7gP/QeCC5ZVbaN43tyF2epWho9K0ES0WYBk7PMRt5PIfUbNEDItMItvD4to2aBMaCmkkYl3mNqY+2XPV6P14Oqrf1QJVc98KXPB1xfm2Qu1O0GsV3Rd06coMYFAx4ZnXMewN+1lWWQMGkfqp6p/B2Xr7R374UD65+OKD5apS4A0NDXjSqJhHfp2Y3eoRV1V+pDXL86M4cHG9Vvd2xm1mjuFPTZ1WlOWbZVtetudme6OXmhkGUWJbR7KEY0HYKUvBoYvl2cXlGJDyEs6mP5HihGCYpfxCUe3GzXH+cQoRtRkgYND3KNW6Q0vy4WCggxpgKcCs8tOJDVltchFScI9SSQIqqJ4RdBXKegsPpVJGsBvRAN19fmUEeUIkA1EydHg4qtE009iuqjyBMvBWcBo5Jxf3UibY9kY+SA5T9fhzvhHfrzv8hYnQYB0WUM8kzbndTpmzBz40iJazPsZTa/aQCyaK05U5M4qnkQBJfN/roDekJYuJ0f3xrytwDDenNEML/kAJDGzFQcCfGdxMdjCxpCa1J8PezqJvL/7eXHuO+vJ1qWy0w0vbeZsE4LJtadJbEeSY3zj/EFYZFbGPbBFM1TQGZ0yMzgMB73uoAkUF1L60680+0cipmOpz3YBj7AkxdQ4qoX43Ss9huPjlCZm67P5rlsJ6qLgkfPKzKXDtgG9tSRsoWh7+JbcQtevn0BC5LXzEdfx7rXaIQ/Tq/ipqZMC99gCRq38qQzVAYJIdTN6l8jtfMwRUBCSg90sbbbYrEx77IBgYwKBNPOwmC6MYrLyUzf0YrHft5cT2vL8xp/6TLLF+1M54PUeVxj8DAmE0Jv+VRaBUqEguchwii8JrDWD6nD3OhbsPO8pDHoh/3gjPhDpLWJn9istxPHrq95xibfch24GZ54nDt1BdlgU+P8OVXW1bkR1hP4f3k1H9ynq7qRihAoCiiqUEcf02jvyzePdkF0b/oALYYTQP8PiPrW1WJJFUV5mXf9clKAkkZHOriw=");
        this.u0 = true;
    }

    public final void L() {
        if (!this.u0) {
            Log.e("VHS_Pass", "addHeadSwitchDamage() senza addHeadSwitch() prima: ignorato");
            return;
        }
        J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        J("cam_yiq", "$E$t45K/IgyRzAV8dKcK5v20lWi6RxnDaCpT/kIU47kxi6o/0d0neQ5yI+wHN9ILj+uVs0DX4StiyKHh9SRlOB8EF0Kg8MOO5dFBcF/J69XAzch7431TVE7SjKEPKqTZhnx+xiYo4fCrhbhM/QQtCU53m9Q7lk8dLW662g09L6cUIyHrccQc5v8SyPkaMe/BQTNZLTtKdWftNOKy3XXDnzXZB1xTH/p/a3YjOF+0ASjxwJtuHVHpz8asfTxyu02cCyaMXHAKgfi8LoWA8XCrQTCPg==");
        V("headSwitchColorLoss", 0.5f);
        V("headSwitchTintDrift", 0.9f);
        V("headSwitchGrain", 0.3f);
        V("headSwitchGrainHeight", 0.08f);
        this.Z.a("$E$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");
    }

    public final void M(float f, float f2) {
        y4 y4Var = this.t0;
        if (y4Var.E("tape_noise")) {
            J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
            J("chroma_noise", "$E$JWB8XcGryFF+sIM8EI5teqD3DwTP1NHGWcY7tQwq7NV+fA8Y+5R6oFMOAoy24iTGB9SF/Xt5EuCKbzQI7uTc8Gh0dnd+/sgfAqNO0zYA+DEoPFW3cQQwQ+l0jXoMlPX4QUBBIzoVUYw73kWklRI6Tj374C7B/vRMAu+rYNhaJMTU4x5IOlLCtncbIR036456Bz2N3WwKDv/lwzmv72xDCDHnPmb/Gpdnq1OREbTwtjnUkhNKHBp1heqvhdbk4JN2XI8nv9F+ZOFfYmHNq5Gu/JrpItqSQmYVXo1V2vv6UgovEOwNQK6Io1BErVanigkBB5oA0E4Qs5aCDuaTAFoDMU37WHkA2FDowh1R9NLEmXGELZbiZ9E2PFsvKacF9KiVJ9CogPpXOoAaf0z1O9Ylu0JT3P81Pu5hOb0a+Ct2jgcFTkGaw7oj1aNWvW/Ka/hkLlzJnG64Vj+3nzBsEubUuA==");
            this.S0 = true;
            V("lumaNoiseAmount", f);
            V("lumaNoiseLength", f2);
            V("lumaNoiseHeight", 0.003704f);
            y4Var.h(k20.a("luma_noise_strength", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.0f));
            V("lumaNoiseUser", y4Var.D("luma_noise_strength", "lumaNoiseUser"));
            this.Z.a("$E$OlrY5QG7bHMKXTZrirHGHZd57M7ct6L5cfG9fK9MGkA50Jpb3PzcafMi/GrfbQVlBTIjHYO6k4JUoYo+wmJm10ifku1L/Iwaimk0RsIZ9/gBComvAiFjquPLLiM5SZyj+4GCmd13vdtZUdUQ/gMQAWbzgCpiA3Rv72awBskoTGKoE2OuDzsHEFkPgKhw1qMxJTZj/jNwDuLUeNiisbh3HPDhmmkU7Kag3L8SVYlHX1Uy61Qst2A/F6kEQMTG89CnDIYKld6t2NIeKp+3qFhgSEqFOZ3s0MW1bmjPwH+MrZfHgEt9x2OyCom/PKNSWjO0hIqK4kQ1ShV8kmX/KwA7icz10E0iKAuPufgR5o9krNbVaa9eRyyqM2C1IUEH1gqvmRyRtEfRtBUQPKaw4IlWETGktOqjlGX4ZgIK/9ysu4oSifCcGIwfHY8odZHXZDcwaIF7WZh0HrKtWnjdQ3X5ohjzX0I4Qkca6ruyGVfyPcHOSKjAFwcn751XPuVoiEyrHiKDpy9kaFvUXdeJD7HHUk2fcfCMcyqcXREUDB7kDmvhUQlIWG7w2uYZOIHSFVeJhP5Zx7e5ArsIuqVi2iDO0Zj7GHLbTFFbyypIPhxV/QhWUZtwnGefT1c4CFNcjCPN/XH62AQL3H6mlSnkf95sFIGt/s8Xqnwu9TUUdFGqwnVjpx6T9HzsT2BsLR/F4B2lgc4Hpwly0nQN2SsIcRjBug==");
        }
    }

    public final void N() {
        J("luma", "$E$CcnIuWGW4+2V6ufEdq2oITNRPnq3l7IVWb8R70Zx+KKjwz1B1sTQkJZljhoOi4bUO/1HaOqly5TLni3RSlEUBSF1zOLSvmoYVIdtYId8SSkHzT178d2Yv701GIyNUXb3qzcp7pWB+kLi9jsSOigUJEGsdiH9zDN8vCsLdLj2O7o=");
        J("gauss_row", "$E$MlRMJcD0vvp32iFVAl1B7Mju+KS0u7o2ZDYp+2z9N0J5Hy3dq6gUpjITXgP9qGbo7Tiz3QJaXl7RoDWIE1aZI5k3u5iwEgAP6T9ZyM9UQFT7iWnT4XG500dHWZn4J5a/pX+PGTziitSbQbZ17+o+jhcJvIBUrfxZooak3Bt/NFOepDkuPYac4656iRitTZCFBWc+Jbw/eImBWL9RRbMSVCxQ1SoN5ReRysbisFBIQsmOPbVk9ivfTi5qR2ATHTkww1KgkKt8Ynzp349/wZKsguPWHu6jF93DTFcgBeJGPZsLM14zi3XCQaD2ZXx5SYeJI1foC5OR4XXfD0J8sE4+PbzUdU3E0Kkgvwkj0b6nDkBE47G8NKjMmcq1YZg+gbBd1dvwUU4VPLSh1ueIIrf5/6UlRzqI0hKbqKGgsqCTCkdfUfd+IhkKFvf8e5Q6Cp/1gBEBhAGrzGBZntsho+uDCgA7D9rr5uipb7IK7PtevC7t9H4xeE/YKtf7vX+11P/JAJQYf+/6pmdle3ljQ/fO2lJuaFYxr3N556GHkA8dAiDuVIPpF16hAvntwneHB3oUOjGDu7TgBwlfNSCizxpZ5g+eW4g1QXXbjXR0m0o/yifFIeNycez79zB6uvSLLlwVlOnUAqipTBFBnNs/myk8NcqrtOJlpZ5zL+0o4RV/FDU4BwBVLfNh6fD28BivjbLtv5E01czBg0CIyFFlqaxPOD5wMgE03RQ/57NFXIqe8qOALgQtmOHlwo8TD1rUa8eRSSgpfeQPbWinNH/2jue5Nl0IfJaH3LDjgWXc2P803medBeZURswO/5x2CnHsU3uZseoihR979Plec60Ba4qPejED1/DeAawPgy5VedH7xoc/KVpaP0F5JfTRC7awgKd8r1HYI5PGvjdEfW96ZXCGb61ZvGbybLdVyrdhiApYE2I=");
        V("peakAmount", 1.6f);
        V("peakRadius", 0.006111f);
        V("peakLight", 0.3f);
        V("peakSkew", 0.002778f);
        V("peakSoft", 0.003333f);
        this.Z.a("$E$2L/1cehvVFn3tzmxJX6THIBqpczgDGRlnmIdPopkTwdYuWQGiEMPjMh7DQj/GyGxRLLOdVVITkQIii03ya8jLoeaj8vvJoF7f5mNMaMqWRSXFPVqp1ReG+gOwRxOh7exyOzKZYUBfblkSK+7OMmNKivnxOBw9Zi9Giuq/yVZiL4alQ094qSioozqNV1C3AYDZ6GL7bG9cWKrfzpndvKfOZcBxI7CkYixGvyKGmgSsdIXuCdJXaRoufNHyJ9zSsldp1bos1tUrYJ5OMIuHQG99HbCwoXNBDQGGAfyKXO3PjKN2usaNrz5N5Zv7T1LgvUWcV9fsmfa72VD0IkThWudaVOP0wrl9nnrzTJfqjedxP+AIUTzuU0IxahS3hhFNnCTPqfkuJh3831vFU+zcmr9qdIO2JLyMxkXZeeB9VI6jtu+w4l9yjZIti5dig2HTXxQLKT08nqYxqtKTlpLgUbt3r5bAuGYxTYVbhpsVTgAlvLQon0pC6drWm0XtJKZtGvMq2TL6JX5d1EJGIa76saDBdFhbPeglLbarUO39Wu+kPmzsHZMFu45FnDw1wI7JsgxVTFhfnktCbsg0Jr/ha+OBaCDFiCSZJCsRgMhA98a3s5fLP/58/yNtDsfHVsAkRfB/+oT6OTVLDx5s/65xf3FhUuMHRSkPPVEFErCvYmahuDLW7ATb0MWNL7ZiiG0NbpefoyxMALy47leh4uP87iEg9IvsfisPuCE75PUiOOrXaI75Zst2zbwYpfM7MsmTStnyc7YzCAmhsWpU+/A1SHBQdslcYLZUw5pKVdV9Zvq0BT+6s7SZoeqrXd+HdDT5R2Hib2Z/vP4Wc7xdGaxDyB+ogthBIrLhqnz9isNgvCYS/obIzBGUj0qX2ahqVtOK/g3GZsCnQ6W6lYHRw7vxHn16IXhQlkAM8d6HVuJ5MtEKP0Zm1q35O/rZPuWNa9JFSTeIkim2BqK8TDf1m3YDx/0QJMkXY0fV53FSehHdFpKEhRI5H2Q3UnV9oRh5PN2Tv2JAq+J5LU13mxGRIMQEDrTu2HKXqASSCjufLkYbIjkrPS9Fw+w3+aoq5JU1HYCYM8M0bMeTReNbab9IhdJ3FBiVZ312bUTuY58Wvg7uvg0F+zwvTxe+DcjkcZYuSoilF2+NiLFbI5yze8IUNMSkC2Rr+qPEcwA4AR5JMqflVzZVBYfsOxVcrjPSeNYmpJFqfaQxgjtr9xPKNdFW3Ct5gu2llWHf7vYPpl7mqlwlWkgDNSXnC0dLLoXW4vO7csa3tAJ4Z3JgYyZs9Ukhq8C4YZA60LJo7l217HUnQ2lakuAfcNAl+VybmgFLUNWkpR1VasmIOACwkY0HAiwBo04UfEyo7T4Vll4PHbTPZAntSOEA3wZcATAYL/r06Bm+SX7Ly0B0Jap+/9iISTn20NdR5un/tR74NpGXZHoP+rfM1HWcdLqKTEqgV1j2nMBBdRFalrWTZmX7SarWtqM/MkVYIXqh1qK3KdQ6sqY4xX+3c5CzxVoNM/6sWb/NGAmQMbT/wTCX20DhwkIlTxtOKlnk++X/rkPsDwZ8XTM86+vbd8LdvMvNh8TFuIKe26PEH7GJHPqfqdMjy2vuZhifMU2I4LA1w==");
    }

    public final void O(float f) {
        if (this.t0.E("rainbow_banding")) {
            J("rainbow_banding", "$E$xK9MtnTnVE+5oz6V597mLrqPveczxOsw3IUiO3AOt3ens8pS5KoFAuzO6/lPSJU97e9tc/gNkurzS84iqg/6DZENTeVOtrX3AxP6QJXtFbgcdM8F8LZKdikcE1Ovwy5voUMM1ddozBqTUxG8jTOXu382KPLkATDlSR5QevZBd9hEgQ0uzpBJwEL0NUTf0qpg36c9ddY+KKHT6GELZmduDfDAjCO2j7KfAXCvkf93A2APwmu8ETg7qGqMS8RDw0kPBqefe3SfmCSwOrrgzhSQxivTxlTaUW3ch2VsWgvqZkC0OqOHc8zVw8h8L1ouHzW7GqjvpEc+cYd9AX6QrlJjgtSgzChfwHME/9X2SY/MpoBJ3Pf1clFJeBOX+9v1FYoShqfLcnSdkyIpiDdLZGQa1snb3JlCfxSj4sgWvJChT7r5OlHybhxkHd2ixpWiijuonavjgiVdq7OB7L+uB+mj9sR+XR5ZWXdv4K2qZavJ18KXx6HLtV1hhYcvhGePlgqxFAuL6Tn20vUL4+4jO9mloAasLlgInVx2fuD0/cGaFoHlAJkI8stBkvYFFxkbE53UsSUApJeU4YFl1dFlQBNb91B0ojWuE7YuxNoIUgPxoFewxf5fNw5l46mISmyeKBcsF97pz76EsidDnQKhM1kiI/fOiX6qxvJkfQqJpL8zQhJbSqI2LBjcKkoVmmijlC6He9GZl7CxMFLBypGEs2N4NV7+E5skA8vWiSalmlx/G2I=");
            V("rainbowAmount", f);
            this.Z.a("$E$PD/90lIf8poA9FBJ/9Yj1QV/l/sPasi6951cWQjDqJesbwmAvyA5+m9jsy2B7yq0/YewD53F5OSGlN5zOl86YkEaBNiMzTdSOy/Xsn+YZFtzuCd98p3JuqkU+tNbJQqWlwWTPVvOl9mOQhfIskngmOz4vz1RSoQoKMjccxUQJh2GexM5OP2MBcadNsajOffkP7wPKEGRWm2QkI1MZhD4cUmnzN8CCfhHJPbeDuJgAMHBZbykz4qIlI54n+GD3cT1/DZAZDtIsCUQRus3+x2jS3Z/GeLHs/xgGjfO4KdeLnHZKMsVZ7KLcdEKrPDq5PtEwwzLn8eBAX/RM62SW1eKgXwgAkarC6dHzQpr1DfbLUyUfvtEF5m9Z1a0khvK6UFTS8Xium0u28Uwh1YwBCC6uoPoPK1MBNzdXq7R+1+ou0I5L52iTeRGSmfXet9lmeu0v3f/uJDkhDe8GMDGfvR9/sw2tOBk00tSB4NTYnAvFc9tNx8cprTrn9TBvz04mDbw5ArKL2pC5u84eyjvJYLr3NeZOEp4KTCjgfIjT1cEV6IEVeDixM1RtpITs6IQ5DQNUB5J75KfB8rTqnRTYFjsjTzzprc4im/YFpLsSsH22YKOTbZlnt2Vo6HpCcTzDHkeZOs8QeIe+x/SDMVuBuAr28ZkhNtQj4EaHT2e0SmMWJOZ4nLUDRlR5GWfXz8rYXjRj/rCMk+43nuzDRYWco+pf+d5mV1zw+tm6wLiTXJcSvsN8yro9nHBQp9MuP5CPGnYtegirNJZ9k7xUbgYHXsY1OvGb96LCQZiQRflVgKwbNKgxtEqYUAVDaPE5VqYIuhCl/C3zcPBvZNFvF4pRgEyC0uAYNXGktuZug8ktBsbqi54tZdZvR9fjrSKsvIz7jyBNptky0biLFKAADN4RbrXM6Dtmh4H6B1j03fud0Z8RcyvtXXXieeRF9BSdHbrSgVQysHekI3cNJ7Sn6b7aBtU1MfyJ9VS56HH7OyK0igrcu9QmQmDVgL1lneuDbdsp421F/xPTAxj8GHzCpu4oXnUpVrsiEqOd5050+M1TwVPxiepQ02xBC9bUVvStfsZicExhON1MNzYPqyxoApfajUUP8KW/yTZiqehcSUP6mVJxvLqlpReLP0rknNRqMe6QTfcbX+vqir5FXbmz5wBu2ABjA==");
        }
    }

    public final void P(float f) {
        J("saturationMatrix", "$E$90pkzmHDZZ4LnSRao5eXgE6VA/gcyzdcYpExDx7lmXH7LizOdy45n0auy3PhzMNlfmexquLmwRGVMi7moNkQoBegDRVg3Opi/zuWDTc79wSLXjCmjoh2NTVCi/R5yuAvoiTiO0b4v5gyPRoPUKiZn3EB9OKids7CsqQRzGtuj01W7BostKTunGPIkOHjQUIRURFsWvUUsrUbPm+D3M5WcxbNZ4xG/yyV+STWeJR9NK6KSZOuvIu2wEX0eUJVAxVVkIAsSmfo+QGQ6VTVzGRvIrVG0Jit38gzDugTjNWl+Sridq8ib8MM24pSo5zhl7sXCCbUDA4D3BtpcQRklBCTRJimyP4LPToNTtSRdSjAMziCrj4s6CNGin3v7jI7lYy/B+bvbAZCPHdf3uFqDyfTgAcsbJeyC3Z3SIFhn/adUQyr7xBcVrs9lP9xvA1DjGVRXTeXHjyqsbGC5+JjHJT8HfyZt0tIe13OyiFSfVg6kEy1WMhJLPikGpVcGmgFWbgPChM27WAFKWkwbOAWTup+FcXtx9DwW9WQwGt6Ju+jSh4aLbogfxbWPQEfaVQDwlLzTUPngZFtIs6C/EAZMehCLQ==");
        V("saturationAmount", f);
        k20 a = k20.a("saturation", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.0f);
        y4 y4Var = this.t0;
        y4Var.h(a);
        V("saturationUser", y4Var.D("saturation", "saturationUser"));
        this.Z.a("{\ncolor = ( saturationMatrix(saturationAmount * saturationUser) * vec4(color, 1.0) ).rgb;\n}\n");
    }

    public final void Q(SizeF sizeF) {
        float width = sizeF.getWidth();
        float height = sizeF.getHeight();
        if (width == height) {
            P(width);
            return;
        }
        J("v2random", "$E$O0WMRVQFfDp48diC3n0s+3f96IWLLeY1jwagU7nIX3PuxVhIIAMoXezp1DHHpoCt5fNLxCki9TNUqOKaGwUSKwoR/8iDbmqUzWGAX7zObHBT62g0NT/gfZ9RXmlsF3xl7zhGs7tqWp2R35G9ilC2Drz7Qle9XhADhsKpdBj+YEK69JZDu6dAfxU29Ahu2qWLbZZKOqa1onBgYSL1il8qV6pzmdHscXTkLBQ5HuDVwh4kB2QLT2VUnZ1RvYCR56/MmLLEqOWuHe/K+SlMGgwQIVS+tZ1cH5f2CqpjLgTuQ5Zb5myOkKlDK/ZLgf5pgZpDoUBP1+UMlMlY2lXUgMqMY+ULokhoiOiRQ6OpIYd0SLRHj/UrE/blpyodT6PpXyz6NTo9TiwWVAXR28vvJRZKKQdHF2hhOAkr4k0eSHaG4BB2t42nCiQGHlSEyL1EoOT4EoP8bQvpqTD+83S+7+iDJAavybEnWbaAcdeOPeWz5ofm1op27b/GGsuCAXMNuRzAf9PbYufsVg58oh4DQfa1bx3qNmiYSAOinx+D9VC2VBb4BDbG5iRt+NRBiq5tkR4Rpl2+3pE67RDKaKIHcprxmA9Q+KB8S7CkvpF0g4IjiM0=");
        J("saturationMatrix", "$E$90pkzmHDZZ4LnSRao5eXgE6VA/gcyzdcYpExDx7lmXH7LizOdy45n0auy3PhzMNlfmexquLmwRGVMi7moNkQoBegDRVg3Opi/zuWDTc79wSLXjCmjoh2NTVCi/R5yuAvoiTiO0b4v5gyPRoPUKiZn3EB9OKids7CsqQRzGtuj01W7BostKTunGPIkOHjQUIRURFsWvUUsrUbPm+D3M5WcxbNZ4xG/yyV+STWeJR9NK6KSZOuvIu2wEX0eUJVAxVVkIAsSmfo+QGQ6VTVzGRvIrVG0Jit38gzDugTjNWl+Sridq8ib8MM24pSo5zhl7sXCCbUDA4D3BtpcQRklBCTRJimyP4LPToNTtSRdSjAMziCrj4s6CNGin3v7jI7lYy/B+bvbAZCPHdf3uFqDyfTgAcsbJeyC3Z3SIFhn/adUQyr7xBcVrs9lP9xvA1DjGVRXTeXHjyqsbGC5+JjHJT8HfyZt0tIe13OyiFSfVg6kEy1WMhJLPikGpVcGmgFWbgPChM27WAFKWkwbOAWTup+FcXtx9DwW9WQwGt6Ju+jSh4aLbogfxbWPQEfaVQDwlLzTUPngZFtIs6C/EAZMehCLQ==");
        V("saturationMin", width);
        V("saturationMax", height);
        V("saturationSpeed", 4.0f);
        k20 a = k20.a("saturation", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.0f);
        y4 y4Var = this.t0;
        y4Var.h(a);
        V("saturationUser", y4Var.D("saturation", "saturationUser"));
        this.Z.a("$E$bpzC/9iepY7GIBVozn13kOVTYjXgvhijnzDnyP+QVYNzX1CW7Y2kZj0xehHzQJ3Ocjw+KLCtV4FGMKSViFV/FqRZjNtiRUgszcQ8Mu2CLlX5WmBNH7wtYG8EsrCbD8H+a6IdoSHUpInqUAbJdnEnOGPRM2HCw8NH2kCMlCbg3Hy4LJ+s2Kr9P9DNQgtb6lkGGWhkNY9LEAnsS92eRFih9WrUw69uQP/3wuO89IF5zdAhztnPH6MWwAmeVPTuze5mW6djNZesJFBlcG0EPo+t4taEuPVEaQCHqsElz2U2DdRiSzxMq2+2BvU6gnZwtpCHyBQh7kZIsy3HXm6AJt83wH2xW3PDa9GjqRMvs+C1oz8=");
    }

    public final void R() {
        this.S0 = true;
        J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        J("tape_wobble", "$E$hryRzqDJjKc0T4/wh1EBbuV9Ixqc06jCo5VyTJBOoe7RN5lVrLTC76MoeLPdDdWvCi1Qa25USvBT29bvAwsJQzjhcIeXJ0BWdWdThFlkC6ZkoU7vGIp6JfQlhj7tGG+2qdG9dgvoZ5Xlh6DCAgeecjEelGz/PbA7BN06jxBZvwfMsm5np1EJZbrCIbl3K+SB5klUBhZLPw3w4E8Nlhw2Y9xXtyDR9xO3SV3YEne361a6payif6MoYyRnj1ij25lJi5POTCSEJes0NWe7MNw0fJ4hwANCZD5ZwrtV2bFoHZknMOOMWZS7Z5MG/VhdfwG1ALaD2n0FzYAbqhZ5Uu0wOq2ydeOfpHD+JcHJ87hZWpHdWdOTs9jMV+ExN4G7vCMDqIlgi8nZnrnnJaLFskmXHoEm3xx+cp7Wjol3bgFXLsDM2rsCM1p+JWaW+ljZPEfhVaaisenWaUPEhfiEw8jcUFlB/QR3WmmrgHdhDXoSkzo75dLhX7EcqJSBnuw0QAaqImh2DU5SyC7HLz6rl+S8sSKs35dSNuruThdN83c2f5w7c/9p91bYVIrH8ck6176s2FL5RYKKYuSeUR6vp89P8yhw4fhoxbY2jd3dQ3p01akk9NDj3wfOVgZxjwwRDIt8UyixUzmJv0OkjY6DZWN0gWjD93NMtwOq+zwPIHgYXC30iPWOfV43HBIiM5DAY82IQ8Hqebn1tEg26L6ZUeg2Pv+nse/NCGYSdMNKQ6d11zgTMd6NYVOgkvpYSHPL07tXozyvwDEiQKII28M+BJL8SHR3vcGkkyr2eApdRlL8R8qnub8a6vcJ9wBWqdW3BelKXgaSRW9g0qzLC+IiIb031w==");
        J("tape_degrade", "$E$TH5qihbTRUCjEAPuty8k80DVY+AblTw8SD+aYkZ7Qpft2CxPqC/tp7xUHkA8nu8Pdr6qgt7X8PlSbg1zEqW7YcTL16WKI/7AIwSwQ4IGAXlvKUBChPgS3X94I/QyuQ1nKc6Rm+ozWCdYLkdeCcr/ycO/rgbfBuB3GVDANZEj/s6q3HPA7mWHVLcNubLbtA6psnCTdN8rasXAKFAcuAhlTtM6N6WeS5H/5CVurkI42whnp1yd8YywjVMWAOHJ7xVGbqZ1WD8wP6n9T16nzQy169aiLuWAidcn8Y/tG8QiTKAcjJ8SlRE1syTP8DfjjQJAWx27hjcH3mfTbprnyjUsELeJyMAN8xtLQyi8cxeezgFqlabHaQZ/ZY3i5ds6+P2JEvA5peHtMVpPp5KI/m5/EfXvQ2rknCqiSEljaHrnErUvBuszBju86hSad8PPr5/kmodJukyUyNsYH7r3NR7f9fxh5FWvfkcoNRSqu1m4VmkN1F8egLCc5wivzxeFFi85y3NmDXMzXSJYr/rFsr8ckTUgTr3W9pEsJeTEWDNUKX+ggZBqwSXC01B2qKa+WerHpw1sQ8sGLD5wFCwluKHkhk+TUSYfS+91Wucq49eqqkhPxAcrChxo2h8G2b+97QEXD58lWtLydf+fd0cH+yRYYsT9kMOVH5rAIfYJW3mbXZrtFBG3FTxtTidygILmMYiOqTFkmp7SekB7TM7YL7NmshHuwn554oALSMIMpAEoBLfLosIgMryE3S6JsvBvR2+D/lFKYXBeLrmMyd/ZouscGSHhZw6mjdVhJGEDM9kUojdsXo2TBcOvYfgnwAhO/xconsNB7B2DGy3GbyelLN9LDmpG7N5Rk4mega3UxVCiNFv9sm2x1xrHXoL6TcjrnsIp9lxlIGQ93vwMQgDdAfv8uro5C1kOrspS16X6xNqySNL0bVG1F8uaf/ZTm3SLwQ7SBOhKMRaGc57Fy8LZI7azZhRPbR8t8zontMfLo8zibbVwQtFyf7zCixrvVFc7b2Hl3wunjL0O2GhGP44cGsjxsDRbSLnj0Gnci9fH80/+uvyHEtvjvoQqBLF/IUKRW2F7z77oxBtAeM6C/ylDFMZvgmRxE1LRhVPWOnLCOknZoepbEid4ifg11TE5lxi4eizBuH16FE10NGB+lFPlBzy0qphSh/9ucSoVXnywTG1FKazQ8o45jkcKE9EKwGmi2VTDQfwKUFJh21MSfHGm6jfx3yPmeAX3YRJMSQaHtPFRK+M=");
    }

    public final void S() {
        if (this.w0) {
            this.Z.a("$E$nApZpJMlE2KYCOrWhRrVGIoSJ59Sid5p7yasV11RmiK3F4JRq3XPMokaSiJ1FoNjoFxkUT1wXY14ohJ4EC4xFrPzmk8itGRU+Y0Dc4XxBANHs3xC+IUcqHaUa/ql8M6N0WD8FjuI5GSOUOIWDgGIUzU0k6/Xv5Yub3sUnkd7cI+EIGPn1SFBH6U4YBfOSV3LVqjiX37DP6XisoAnonMXVClCjsRqtENh4hQYKJo5+JnpKM2pX7iQp0U+/Fh/LRhaoqLMS4YhJHtARg6CmhQD2pbf0V2A2JmT//6IV/uMfhF3o27aUT5H94oTlcAoVF05LJg4cZ8a09M8EZhGwyg0SYn9e19hoJ798bm2WA7YyRfwupzgzbxdgG/CgWWmf02pPQ43W/WfJmToLMBjwjAz/C/aEvjDYQpzKjwOYpR2jYdV+Qbrw0R8CtxV7SgnoETMoouyOEozE/P5BJwtOxwMXx6kZRiVj7/ymTbn9FJ+YnJlFBePEPFaeZLjrRc7dW08+Vy5SRAoaG04sltjjuvcitFDJwb0f919z6ztNv9G14O4R4n8AXD1MAAb2GAL3USR");
        }
        if (this.v0) {
            this.Z.a("// ===== TRACKING LINE: seconda parte, subito prima della texture =====\nuv.y -= tlDy;\nuv.x -= tlSh * tlIn;   // meno = l immagine va verso DESTRA\n");
        }
        this.Z.a("texUv = texture2D(inputImageTexture, uv).rgb;\n");
        this.Z.a("color = texUv;\n");
        if (this.v0) {
            this.Z.a("$E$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");
        }
        if (this.w0) {
            this.Z.a("$E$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");
        }
    }

    public final void T() {
        R();
        V("tbeAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.Z.a("$E$6Mgl+7zdgJuA7e4IVDBv6u38Y76bHZaotu7Q8rA7WSm4HdUQo8hdL7vZ5QPWd3m3ukrJXkaid3v675mJ4+yyIlF9IHE2s0KZTwDXh6QNKayH0XWHmoVnh8amPE0dTudwWtxZ8C3nah10EYeGgSk0IWqg1u4jzP96uRDwOmyDk3lb6KLjL1KWpTeSs5vNhKQJ21p7Z3Vg5GNSAavpqE/KE1o0MsLc6GYBrrkYd7ZqoQQlwkxqwshHS6M7ayMzgOx8U6Ks6Ga12aEp7//szSZCCeTFZ5VASek5t1LPJ5CnYiIVYVw7ntNaKkwkzZzGjW7Gb9HB1sqQDbxpeXUrcMw/zXPR1Uq/702JIX0W3Pe3/5Alj6lq3OXk9R0C7P0Gkj/UZO01MUrmXoFjTCuH6SPyNEE4l58x1kh5JEP6dmaUEEGd+5G9fu+6jK5w1gjxqbYLf2fIabtdTa5cBy7zR5Ob6oIVnJC9/NJJox+qs0zYDOPs7G1t8W7lMVue+8MnsKB+1oURySDz3TIOHLglB/sk5hik0KLow+5zB46qngeJ73OL4hG3oyDYfNAY0B9YAW1bSVnLyFMjlIAc26w3zJ/9sBNUAu5aXORNu4NpLHFcVBSjEYmfvIvx7JWu5Pr+sQfbQvnlIk/iaTGrSNNDw2//2ZRezBGOqkYvAAzmabK7NFv55nTHP66I4fVxOTN6/toixefZjWBCL6nQur0T534goR3rgQyYAAq7oc9dQnvTw5Z5ul/ypo38j9XXMvh3Sxa/Y61mcQMeoPQ+yH72GoOq5czk1UUiC+GhRAGh72l3k7oPT0UyT5Vi7lTGjd6QQ4QrDBXxSoU3T1O31QMC7rSpmUiqFecLl/euC6E0ZYpC8hyDgFr3flRvB6Eeg1xAvS6//y/3RUZTrKLHQkO2stoPELEwdxQYnn2yBTx1Da5OnLN9udgIxozQVE26KroXzeHHLnQP7FI7vwiuhClC/6pKuwPB+EjWuC9ybXMZvrXZ34I=");
    }

    public final void U() {
        if (this.t0.E("jitter")) {
            c0();
        }
    }

    public final void V(String str, float f) {
        this.b0.add(str);
        this.c0.add(Float.valueOf(f));
        this.e0.add("float");
    }

    public final void W() {
        this.S0 = true;
        J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        J("tape_wobble", "$E$hryRzqDJjKc0T4/wh1EBbuV9Ixqc06jCo5VyTJBOoe7RN5lVrLTC76MoeLPdDdWvCi1Qa25USvBT29bvAwsJQzjhcIeXJ0BWdWdThFlkC6ZkoU7vGIp6JfQlhj7tGG+2qdG9dgvoZ5Xlh6DCAgeecjEelGz/PbA7BN06jxBZvwfMsm5np1EJZbrCIbl3K+SB5klUBhZLPw3w4E8Nlhw2Y9xXtyDR9xO3SV3YEne361a6payif6MoYyRnj1ij25lJi5POTCSEJes0NWe7MNw0fJ4hwANCZD5ZwrtV2bFoHZknMOOMWZS7Z5MG/VhdfwG1ALaD2n0FzYAbqhZ5Uu0wOq2ydeOfpHD+JcHJ87hZWpHdWdOTs9jMV+ExN4G7vCMDqIlgi8nZnrnnJaLFskmXHoEm3xx+cp7Wjol3bgFXLsDM2rsCM1p+JWaW+ljZPEfhVaaisenWaUPEhfiEw8jcUFlB/QR3WmmrgHdhDXoSkzo75dLhX7EcqJSBnuw0QAaqImh2DU5SyC7HLz6rl+S8sSKs35dSNuruThdN83c2f5w7c/9p91bYVIrH8ck6176s2FL5RYKKYuSeUR6vp89P8yhw4fhoxbY2jd3dQ3p01akk9NDj3wfOVgZxjwwRDIt8UyixUzmJv0OkjY6DZWN0gWjD93NMtwOq+zwPIHgYXC30iPWOfV43HBIiM5DAY82IQ8Hqebn1tEg26L6ZUeg2Pv+nse/NCGYSdMNKQ6d11zgTMd6NYVOgkvpYSHPL07tXozyvwDEiQKII28M+BJL8SHR3vcGkkyr2eApdRlL8R8qnub8a6vcJ9wBWqdW3BelKXgaSRW9g0qzLC+IiIb031w==");
        J("track_common", "$E$7nVGpVap4Mb01gO57mP0zhWWwYyJbjfl95DLpjehduRw4AOXHmqh0ug3VXwOTxGmhAGCbumkf47mxxitqVjOVWH98Koik+VJ7ONTVIiJ2zrdS+os6Cc+ijHyQ+Y+Mj2CkKP8oePxfzb8iAFkTb5TlBLqC6lgWgebmexr8C00VsHu5+EHZXw53hAhu0FGJ/WF1eRuctP5fPWfimyf25EkKxXt9jFP0I/QuZV7cAYfMz1Z1LO3NJJnmLSwE36IBPvA8W0Hs2TUohNzrGMp37uTa6v3Bz4aU6Vc7mPy8jjVRUp20WuwOl48s2Ejqezv34nmPhYPlK2012v58gaHb60vlVWCgtTo6sTa/JBadsZcPYUGwrElpxa2jVtMu1ffLkCRbTEOJwHoTS8ADop0HeyOckr4aFKS6RRy2Y7naznUBudB6N4deL7kDhwH7TyucjeJFHBhCfeWlgYv1ZKSIX+BnIRuDQIidFAOIDFd6OPOlIwQmT6Qnf86Sl00C3yx8ObkH15EXyZE2JiAbJC//8hLoDJRTyK81y0H3rxNGlC5vB0UACtZWWmAgSqGPmyzQqKAy+V7TZOTl1RSK2UDV5lZ6g==");
        J("track", "$E$MV2U+CxDG3sRkbmWOL72bJ9DF5YeBKm7uSycqzMRubkNNz8xzS2wTFd8EfWNAxXxg0xPYtzNSlXqoNAHxUSEWyHNPht6trR145QR0jHEFOd33BvSUX0v/87LSpbWpmsavA5o6CRbdSIckvuSdIxCgs4GCcDNmGuTdPHwqD1V1Tav3R+189z3XhLOV9laa0dtvntgbdUkerpzg0NevnPfkX2vCh5Yz7jDsdSurm798HgjQUiALB2WfdzuZTQFvuu1udirMGuK1yZnATmFrJ86Y0nry7sfSTCUCqTeLLjXnAE=");
        J("track_noise", "$E$EPNwmls448snm2Oq9mr8QNRfFwVVa+1hD8EQbAyqanug/QPQlu+cD8qIptEdWsSrCQdUpifYOVfBiiPfir6DzF59tbXFiQS1uG9LCN9hhHzg0Sr9BLuRwL5KYZc+HVVVMN6EZro8vowinFV2o4SguTsrGIsQf9OvtGAHX6VOepIbyzo2WXHbbWNpv+eitv8z1LROgH2lgY0+z2qnW2vtnMqoahlbs/r6VaVtJgbrw8NUECtW+CjhPoaQ+ozHa+hxaTPKm+QQcWT5SOmDVElmyqTjH8eefXwi76NH40PO+bnQo63uJGSXCdkXuy76Mb5r8DEVpPY+OO3hNH7sm2VxHaQhiqEX7dCY3e4i31NWIzf6P7CtIMEkOogeLPAAJJ6JM0IPQ4jrpuB8jp27UIjZUY6PEUWWYsrD35lF7dZyWQdK9ji7qeD0YHrWDf7/2GrVPktAzR0wZ0dJySp4wLb2ACaZDMrHdsBBXT17h6V05waBp/f7eDN5JtpfAGQqhlClgqMx4Hr/9V0F2OQ4WDdsdJy3H9l8FhijJsQGNZfjG0WmGT3Mw72JYJEpUQ7GnaquwiWkBqW2A83P5bljCUugm3R7DBuIEkqrGhc04BIC2V8ob46PSPMc5TVQukhxwpyo");
        for (int i = 0; i < 14; i++) {
            V(e1[i], UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        this.Z.a("$E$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");
        this.x0 = true;
    }

    public final void X() {
        if (this.x0) {
            this.Z.a("$E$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");
        } else {
            Log.e("VHS_Pass", "addVcrTrackingSignal() senza addVcrTracking() prima: ignorato");
        }
    }

    public final void Y() {
        if (this.t0.E("shake")) {
            J("shakeRandom", "$E$Lluxn2NgwGXp5wIrFeqN6qdRAoIsVJHkR+XMG1iVJRn6umpT6F0tN2RrY4dNjxbh7PdCQ6SvBgKJkYpHnF/GjFML/Tvz363O8mjAowD5pWeuX9zJcM+ImMC18/Sxbi45");
            V("verticalJitterAmount", 1.0f);
            this.Z.a("$E$QTv2xrByLXEH7C0iNVn4oMBKONdXgS0Ah5covoLQzq+NsEJm6MMGHRvkYMjECZ0Y1fg22s7qm+pSBOK9rQZ702Mdk9Ia78MhtwY6B/Bnh+UVM2pYspbfv6VaO39X4Ku9");
        }
    }

    public final void Z() {
        k20 k20Var = new k20("crispy_resolution", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
        y4 y4Var = this.t0;
        y4Var.h(k20Var);
        if (y4Var.E("crispy_resolution")) {
            this.S0 = true;
            this.T0 = true;
            V("vertLines", 240.0f);
            V("vertLinesMin", 60.0f);
            y4Var.h(k20.a("vertical_resolution", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f));
            V("vertResUser", y4Var.D("vertical_resolution", "vertResUser"));
            this.Z.a("$E$TDvkUbCmJxcboYTPf0aQ6q9V6mof1icKUaTPAUb/OlH+W+q/4R9ADvTSje0eyhU26r7+pxB3Ef/Pz4PI41+8DIPqKe/LhM9MSE+xF4KYCa71Nfxhkpgir/yBzsAWjBfaevfKn9Es8VOboP9CPvKIJSesxcVl0SK1UpsFeKkZL9oNQ/IVfky3iLmzfpQnW2v+e7mYZDaNKcgH/X1YCUu4ghI7BNNx3GxEuDnWmQqj+k4cFKADeWFf6PBgc20risubEnxOgcpY4ft0u3KrG/wKn9kdkE9Badju6NYhs3EMY6JwPePFd4PxXGkCkAP8wmipwFeZqPXYWySWOeeAwj+5lo8v5AeCKBKirzglE13h1w0qYzLEipfZoGqyOkwTiGDIeHAZX8iqTZH5PPXPqyAdtoxv0dces5W7gzTKEpcohCFrBIqZlK87AuyTQnCcDEhuqjGxJwqLvuP60frgexOHNMa5lXCBj6OTaC9INSdMUchlnecRbHUoTkzKJ6poQyvsM/zpO+NgZfXgM2SfsCLEXncIuskjQOPvLlLCpioxcFSkDQRJBAfhedWBO0GeXp1OhwOBIsj1LRXjyYTVAh8+UIHIETkeNdM/CmJk54bbqAP5qnntr6ZOV2Y+h9L1JtmKkUoJmnIKxuXc4wfxlUiUvK+ZSyUQGG1K56usCb5dKNX66Xz0WisFiXaH3zX4ujjGk8Ae4AYVVfHBtIJwrAUz99JsWwdHkHu7qSKrbAo3pY5nMfMpphIy08C8R+/CcgRhQWmwm6z7e97inBYdFxKdLmuM91Lgh//RAbvTIjAp5bE=");
        }
    }

    @Override // defpackage.g90
    public final void a() {
        super.a();
        if (this.x0) {
            int i = this.H0;
            int[] iArr = this.F0;
            if (iArr[i] != 0) {
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, iArr[this.H0]);
                GLES20.glUniform1i(this.y0, 1);
                GLES20.glActiveTexture(33984);
            }
        }
        if (this.v0) {
            int i2 = this.R0;
            int[] iArr2 = this.P0;
            if (iArr2[i2] != 0) {
                GLES20.glActiveTexture(33987);
                GLES20.glBindTexture(3553, iArr2[this.R0]);
                GLES20.glUniform1i(this.I0, 3);
                GLES20.glActiveTexture(33984);
            }
        }
    }

    public final void a0(float f) {
        J("v2random", "$E$O0WMRVQFfDp48diC3n0s+3f96IWLLeY1jwagU7nIX3PuxVhIIAMoXezp1DHHpoCt5fNLxCki9TNUqOKaGwUSKwoR/8iDbmqUzWGAX7zObHBT62g0NT/gfZ9RXmlsF3xl7zhGs7tqWp2R35G9ilC2Drz7Qle9XhADhsKpdBj+YEK69JZDu6dAfxU29Ahu2qWLbZZKOqa1onBgYSL1il8qV6pzmdHscXTkLBQ5HuDVwh4kB2QLT2VUnZ1RvYCR56/MmLLEqOWuHe/K+SlMGgwQIVS+tZ1cH5f2CqpjLgTuQ5Zb5myOkKlDK/ZLgf5pgZpDoUBP1+UMlMlY2lXUgMqMY+ULokhoiOiRQ6OpIYd0SLRHj/UrE/blpyodT6PpXyz6NTo9TiwWVAXR28vvJRZKKQdHF2hhOAkr4k0eSHaG4BB2t42nCiQGHlSEyL1EoOT4EoP8bQvpqTD+83S+7+iDJAavybEnWbaAcdeOPeWz5ofm1op27b/GGsuCAXMNuRzAf9PbYufsVg58oh4DQfa1bx3qNmiYSAOinx+D9VC2VBb4BDbG5iRt+NRBiq5tkR4Rpl2+3pE67RDKaKIHcprxmA9Q+KB8S7CkvpF0g4IjiM0=");
        J("wobbleNoise", "$E$Tx+wsN80U82oBQDwI6wjMnSEvZqgkoPmxSe+nhCxUnDw2X79ke4Ew8YNbRqY/XcNrNhqJbf0bCa0N3kG9sfttsSyQvh1gkrDEV/9Q1yW763sKq1+7SAxvB9GyvKAuKPN/EKY4WF3SCVwjhwUvrikTDeZtRzhfkWOYPuUgaOjDLrryGWsXHB9o4YKyg0ioHR7Jkw/4orZEYkwMYJfrfeQ5FOSM0vMr3b39A5hlTq3oj0kTuZgoAooVkmlRjsuq5GFlnJGBykRg09c05KtePfsJ60UHIMBCCFuhh+cQ4ZVDp53dw36gYdv+MKqdlJtzWK3jJYoBgxOumZfhxNQ2pNf/n/DyHBHdzfMjm4xKTr+Sn5TLmbaaadTSdgtuLNFdNEssoZs3c7UDYuoz3rdmwfn6h1bk8YR7qD6VdseNSwtOQOYTc/8A3s3HbgpjCNLUo9lBGQN0CZOXfJPrjopAB/Lbmf4jFlQGCE+seLbdTKVl26/VgtUdI+JQm92CdTwnVNilAb50a74jFwrC3LEumywb25N7I9liVTENO6AHTjtOTk=");
        V("wobbleAmp", f);
        V("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.Z.a("$E$qW0Avb5ykzvbSXldaAWRL5pUgFo46SYhxcRCD8/DMu/rDtAX8pd6UWFbFuignhVoGu6wWY4rI7Ymf8jraojKr9OgD8GIVdetCPBA+1aEGKSS92EZcLs0UVkXD0HoP5plgp184KJ8vFXS+0S+YNqdAl0E+w0zuwL3oQUYxHCf1b0tgcvOvhPtVFARlrcF5DWeApFXpUBFWdLrPvwIQzvva+YoTrkEbxP6cvftpx545sYC2wCSWjx7DMirh8F8SYAUuc0ckix9XLl71nAQ5vciLlH6IeuHjmCp7TQEPBT60nTGWLcZvHlkcFF4O72ZXrWd79eNc7GR6skVdQc6Vh965D4zLDEn5aBAwflKDAGCLjDsCL3Gev3JIKAh9e9Yf2VpG+U6Sd9oX9PEjkNWK/d1rj3Rf7AT97TC/PdStBO5oBjL0KTQ/nx/ipQt5JceiSXt6j0veO9o2faDNm2392UpZpN7cMLqb+4iCkhB6p8/d5ikHwKo8qhchCFnFmNEm317dXw6/bMFikW6U/wo1F+ETPk0fTFsndQu+cv3rlMJBIkAvjwgblK3UEgffCuscIiSL1PQMAxt2DPa9k6njY4+wVKo4Xp5Y6XMj10/0IY70B8216lO5Yc8wYhOyIlSiet08BgOp/LidosfV6sk0Sj/h0oYZ0gZ65t21CVTzVW9X+mJhzG3GpQ0d6iRkTmNW0uqkNMPEAE8CaPG0ug4X/2OnQ==");
    }

    @Override // defpackage.g90
    public final void b() {
        super.b();
        GLES20.glUniform1f(this.j0, this.X != null ? r1.g() : this.B);
        GLES20.glUniform1f(this.k0, this.X != null ? r1.f() : this.C);
        GLES20.glUniform1f(this.l0, this.B);
        GLES20.glUniform1f(this.m0, this.C);
        int i = this.n0;
        h21 h21Var = this.X;
        GLES20.glUniform1f(i, j20.o(h21Var != null ? h21Var.g() : this.B, this.X != null ? r2.f() : this.C));
        int i2 = this.o0;
        h21 h21Var2 = this.X;
        GLES20.glUniform1f(i2, j20.p(h21Var2 != null ? h21Var2.g() : this.B, this.X != null ? r2.f() : this.C));
        GLES20.glUniform1f(this.p0, this.q0);
        if (this.S0) {
            GLES20.glUniform1f(this.U0, this.V0);
            GLES20.glUniform1f(this.W0, this.X0);
            GLES20.glUniform1f(this.a1, this.b1);
        }
        if (this.f0 == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = this.f0;
            if (i3 >= iArr.length) {
                return;
            }
            if (this.i0[i3]) {
                GLES20.glUniform1i(iArr[i3], this.h0[i3]);
            } else {
                GLES20.glUniform1f(iArr[i3], this.g0[i3]);
            }
            i3++;
        }
    }

    public final void b0() {
        sp spVar = this.Z;
        spVar.a("gl_FragColor = vec4(color, 1.0);\n");
        StringBuilder sb = new StringBuilder("precision mediump float;\nprecision mediump int;\nuniform sampler2D inputImageTexture;\nuniform mediump float iTime;\nuniform mediump float width;\nuniform mediump float height;\nuniform mediump float fboWidth;\nuniform mediump float fboHeight;\n#define fboResolution vec2(fboWidth,fboHeight)\nuniform mediump float shortToUvX;\nuniform mediump float shortToUvY;\n");
        if (this.S0) {
            sb.append("uniform mediump float tapeTime;\nuniform mediump float tapeField;\nuniform mediump float tapeEpoch;\n");
        }
        if (this.x0) {
            sb.append("uniform sampler2D trkRows;\n");
        }
        if (this.v0) {
            sb.append("uniform sampler2D tlState;\n");
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b0;
            if (i >= arrayList.size()) {
                sb.append("varying mediump vec2 textureCoordinate;\n");
                sb.append(this.Y.a.toString());
                sb.append("void main() {\n");
                sb.append(spVar.a.toString());
                sb.append("}\n");
                this.q = sb.toString();
                return;
            }
            fo.y(sb, "uniform mediump ", (String) this.e0.get(i), " ", (String) arrayList.get(i));
            sb.append(";\n");
            i++;
        }
    }

    public final void c0() {
        this.S0 = true;
        J("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        J("tracking_line", "$E$5mZuEtr5YIHXRmqMTB7vjI/aO7F8stZEDPVksEgto1ly2jaUMV5OM2dBhykcfTY5KT8KSXee+K6M7XQqG1OGXPz18WpOMIESQ3FIX5iYhfSgSiD1gCUCRhEMPAY6aCTkZQOy6FeudKTufvF7Ys8+X2MQvFNGZHQAxjeUdD1a4txPQLZwGJU3YIikFljhJZpg0kAAksEGrBkCSn4OSIoF8h4oq9xbK0E3tg5UUWzU6kPlyfcErZadBUESTmW4ZlxqNIkhr4wAvTpCQuXIu223FjoMIy3VpDCZn7IXDvtA4hozZnkCKim/3XE5NCiHfXorSt7XQ5i3Z4F/bEBqOLLuuPf5apxzi9Us1DV5Ic8+f7F+GlN1nb7JsTCFig+fljWTuMSlQbFTDq3DUOZaNiX71julw1tEor4BRZkwuuFVc0zI6WUQkz9ZfxapSBQn/NMSvMQhdMvNe4V6IJttQ4KQVSexN9bQmmb6Dvgb6Ug8iujfikU0xrRsULYlh9Ubk4mqCLcnL6eToIQFpfBYUAPQ+mQ3XtRsw20+3RgSsg2jucLZaHeMoSuMTGUFGz2JSfbmukejvsr9trOFwjtbYuDOUqZodeqPFtJqAJjR6fPSTjmno4xe9eVq6OIjV4SbUK+UQ3wfKHR4Z+O79r11zblvscSHeMW1DrIZwnKirp7e++1d6+rBi4u5vf6cnEQ0zsq8nf3Y0hOiy4DMTFjpi2oY4u2zqNWOc7ptthTtFCXFsgayyHZumxvliS22UamhSZXifBmCPMo95+yGZFf3iRErGRpOfLMB65th7xaziTd1OuVV5NfJzvr/XJ6xVW5ta20IBy1KP+oasrpfImUlzOqxsT/be+B+y6NKdQgNjWNqOKyTcUjZyrjKMXs5Mp+pU7xqNngUrTYqZnyEyUQ8n7VoZLI2pot0L5QiRlrz8vHWI2x2PJY+ha0lwC/kgfv8kSmhWwJ1HAWQY75ARdwO1DDRu4tH1IaM92/JJPxh1KCRkv1tVm7Qx1+pqdx+GWumBSCy47dlL8GjFPp653zD6HJYvBy7qNmQav/enajnXUOEFlCPgwvb60TblzD95nZE7Hrj6XCzNwy7jTvbFrAMiyIhHKOOEtbDSa49fp7VXDu3gDPeURBIBUrqiErkTvCuPgbSez1mwZNUvsyxUCfoLW5sgd/dxyDiVigzYCTXBR1ljkbG85xFTdapM18qOAbDjOMpGvok3OH4j++RqFKYzIpTZRTuX49JKYeIUXZuaOE0UhTGcIM3suYrDF5G+QysYlYeQhki/SrZ6xVJKOb3puXwR3XriUIew/8r49AUxkqUmwcwbDTp8D0uGOitjUV1fEuGLXfdxyAYg9eJcxvwXWuDOA==");
        V("trackingLineCount", 0.77f);
        V("trackingLineVisibility", 1.0f);
        V("trackingLineSpeed", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        V("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        V("trackingLineDrops", 2.0f);
        V("trackingLineDropWidth", 0.008f);
        this.Z.a("$E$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");
        this.v0 = true;
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        int i = this.A0;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            GLES20.glDeleteShader(this.B0);
            GLES20.glDeleteShader(this.C0);
            this.A0 = 0;
        }
        int[] iArr = this.G0;
        if (iArr[0] != 0) {
            GLES20.glDeleteFramebuffers(2, iArr, 0);
            iArr[0] = 0;
            iArr[1] = 0;
        }
        int[] iArr2 = this.F0;
        if (iArr2[0] != 0) {
            GLES20.glDeleteTextures(2, iArr2, 0);
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        int i2 = this.K0;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
            GLES20.glDeleteShader(this.L0);
            GLES20.glDeleteShader(this.M0);
            this.K0 = 0;
        }
        int[] iArr3 = this.Q0;
        if (iArr3[0] != 0) {
            GLES20.glDeleteFramebuffers(2, iArr3, 0);
            iArr3[0] = 0;
            iArr3[1] = 0;
        }
        int[] iArr4 = this.P0;
        if (iArr4[0] != 0) {
            GLES20.glDeleteTextures(2, iArr4, 0);
            iArr4[0] = 0;
            iArr4[1] = 0;
        }
        super.d();
    }

    public final void d0(String str, float f, float f2) {
        this.t0.g(k20.a(str, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0304  */
    @Override // defpackage.t00, defpackage.g90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl1.e():void");
    }

    public final void e0(String str, boolean z) {
        this.t0.g(new k20(str, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z));
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.j0 = GLES20.glGetUniformLocation(this.u, "width");
        this.k0 = GLES20.glGetUniformLocation(this.u, "height");
        this.l0 = GLES20.glGetUniformLocation(this.u, "fboWidth");
        this.m0 = GLES20.glGetUniformLocation(this.u, "fboHeight");
        this.n0 = GLES20.glGetUniformLocation(this.u, "shortToUvX");
        this.o0 = GLES20.glGetUniformLocation(this.u, "shortToUvY");
        this.p0 = GLES20.glGetUniformLocation(this.u, "iTime");
        if (this.S0) {
            this.U0 = GLES20.glGetUniformLocation(this.u, "tapeTime");
            this.W0 = GLES20.glGetUniformLocation(this.u, "tapeField");
            this.a1 = GLES20.glGetUniformLocation(this.u, "tapeEpoch");
        }
        if (this.x0) {
            this.y0 = GLES20.glGetUniformLocation(this.u, "trkRows");
            this.z0 = new int[14];
            int i = 0;
            while (true) {
                String[] strArr = e1;
                if (i >= 14) {
                    break;
                }
                this.z0[i] = this.b0.indexOf(strArr[i]);
                i++;
            }
        }
        if (this.v0) {
            this.I0 = GLES20.glGetUniformLocation(this.u, "tlState");
            this.J0 = new int[g1.length];
            int i2 = 0;
            while (true) {
                String[] strArr2 = g1;
                if (i2 >= strArr2.length) {
                    break;
                }
                this.J0[i2] = this.b0.indexOf(strArr2[i2]);
                i2++;
            }
        }
        this.d0.clear();
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            this.d0.add(Integer.valueOf(GLES20.glGetUniformLocation(this.u, (String) obj)));
        }
        int size2 = this.b0.size();
        synchronized (this.c0) {
            try {
                this.f0 = new int[size2];
                this.g0 = new float[size2];
                this.h0 = new int[size2];
                this.i0 = new boolean[size2];
                for (int i4 = 0; i4 < size2; i4++) {
                    this.f0[i4] = ((Integer) this.d0.get(i4)).intValue();
                    this.i0[i4] = "int".equals(this.e0.get(i4));
                    if (this.i0[i4]) {
                        this.h0[i4] = ((Integer) this.c0.get(i4)).intValue();
                    } else {
                        this.g0[i4] = ((Float) this.c0.get(i4)).floatValue();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.t00
    public final void y() {
        super.y();
        ax axVar = this.d1;
        if (axVar != null && this.A != 0) {
            h21 h21Var = this.X;
            float g = h21Var != null ? h21Var.g() : this.B;
            h21 h21Var2 = this.X;
            float f = h21Var2 != null ? h21Var2.f() : this.C;
            int i = this.B;
            int i2 = this.C;
            if (axVar.e != 0 && axVar.s == 2 && axVar.a[5] > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                axVar.a(g, f, i, i2);
                GLES20.glBindBuffer(34963, axVar.d[1]);
                GLES20.glBlendFunc(1, 771);
                GLES20.glUniform1f(axVar.m, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                GLES20.glDrawElements(4, axVar.l, 5123, axVar.k * 2);
                axVar.c();
                GLES20.glBindBuffer(34963, 0);
                GLES20.glDisable(3042);
                GLES20.glDisableVertexAttribArray(axVar.h);
                GLES20.glBindBuffer(34962, 0);
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.r0;
        long j2 = currentTimeMillis - j;
        this.s0 = j2;
        if (j2 > 3000) {
            this.r0 = j + 3000;
            this.s0 = j2 - 3000;
        }
        this.q0 = (this.s0 / 1000.0f) * 6.28318f * 0.55f;
        if (this.S0) {
            long currentTimeMillis2 = System.currentTimeMillis() - this.Y0;
            this.V0 = (currentTimeMillis2 % 64000) / 1000.0f;
            long j3 = (currentTimeMillis2 * 60) / 1000;
            long j4 = this.Z0;
            long j5 = j4 - j3;
            if (j5 >= 0 && j5 <= 4) {
                j3 = j5 < 2 ? 1 + j4 : j4;
            }
            this.Z0 = j3;
            this.X0 = j3 & 1023;
            this.b1 = 1023 & (j3 >> 10);
        }
    }
}
