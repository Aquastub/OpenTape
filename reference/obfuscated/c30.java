package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.text.TextUtils;
import android.util.Log;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandlerKt;
import com.unity3d.services.UnityAdsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class c30 extends cr0 {
    public static final Pattern d1 = Pattern.compile("uniform\\s+sampler2D\\s+(prevFrame(\\d+))\\s*;");
    public float A0;
    public long B0;
    public long C0;
    public final y4 D0;
    public final String E0;
    public final boolean F0;
    public iv0 G0;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public Bitmap L0;
    public int M0;
    public final int[] N0;
    public boolean O0;
    public int P0;
    public final Random Q0;
    public float R0;
    public float S0;
    public final ArrayList T0;
    public int[] U0;
    public int[] V0;
    public boolean W0;
    public ax X0;
    public oc Y0;
    public boolean Z0;
    public n8 a1;
    public float b1;
    public n8 c1;
    public h21 e0;
    public final Context f0;
    public final ArrayList g0;
    public final sp h0;
    public final sp i0;
    public final HashSet j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public final ArrayList n0;
    public int[] o0;
    public float[] p0;
    public int[] q0;
    public boolean[] r0;
    public int[] s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public c30(Context context, String str) {
        boolean z = true;
        this.a0 = 1;
        this.g0 = new ArrayList();
        this.C0 = System.currentTimeMillis();
        this.K0 = -1;
        this.N0 = new int[1];
        this.Q0 = new Random();
        this.T0 = new ArrayList();
        this.U0 = new int[0];
        this.V0 = new int[0];
        this.a1 = xm0.a;
        this.b1 = 100.0f;
        this.f0 = context;
        this.E0 = str;
        this.D0 = new y4(str);
        if (!j20.g(str) || (!j20.q(str) && ((!j20.e(str) || !((SharedPreferences) TapeeApp.v.q).getBoolean("camcorder_title", false)) && !dy0.j(str)))) {
            z = false;
        }
        this.F0 = z;
        this.h0 = new sp();
        this.i0 = new sp();
        this.j0 = new HashSet();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.i0.a("vec2 uv = textureCoordinate.xy;\n");
        this.i0.a("vec3 color;\n");
        this.B0 = System.currentTimeMillis();
    }

    public final void F(float f, float f2) {
        L("cam_yiq", "$E$t45K/IgyRzAV8dKcK5v20lWi6RxnDaCpT/kIU47kxi6o/0d0neQ5yI+wHN9ILj+uVs0DX4StiyKHh9SRlOB8EF0Kg8MOO5dFBcF/J69XAzch7431TVE7SjKEPKqTZhnx+xiYo4fCrhbhM/QQtCU53m9Q7lk8dLW662g09L6cUIyHrccQc5v8SyPkaMe/BQTNZLTtKdWftNOKy3XXDnzXZB1xTH/p/a3YjOF+0ASjxwJtuHVHpz8asfTxyu02cCyaMXHAKgfi8LoWA8XCrQTCPg==");
        S("shadowsToBlack", f);
        S("highlightsToWhite", f2);
        S("shadowsBase", f);
        S("highlightsBase", f2);
        k20 a = k20.a("blacks", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f, f);
        y4 y4Var = this.D0;
        y4Var.h(a);
        y4Var.h(k20.a("whites", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f, f2));
        O("blacks", "blacksUser");
        O("whites", "whitesUser");
        this.i0.a("$E$laTIk/qy80XXEN3wN6/CAPtTTCbNr3DRcdNl7A+dN0v2hI1cg/j3082Y5OTCxHIG91unNONXBtmAcwUxZLqgkmuM1REwEIXsNSfZRwwKwq7MB5Q6JRxuc1Qvu9yaV0KOCZFMGrgkG9yrGxq/sFjtPysbljPPQ/AB6jCMW3T0hYCDHn9t2HyGHX500LWBqn7hjELa5xcdoIpxmCX42r1MOzOecd7j4inFsULY/v1wKo2DDLN7vDKwKh7r1jGtvx+ckZg+Cx/FoxJYLyVIddLB70OEWOFIYGPf+w9SJsnZ8/7ZqhE/vXXRnZSXKKwLPqgKZCh0hMwktb4pyHrJF/cyCKptKPPXNoQDGoXFSXcbe94W/nV0a6006UKVKNhNISF46UljkxjlfH4No5jf3lHG5pdGOpUvilnGd9OB9r1fRwBJ8iRGzYz3mgqRtueJ20m5ADvIn7FYHFw2WjQy0yQeJkaPyEjfw+C8jmSpOKDc8/ifXBm/ZSzdMaiNRh0zqUe1wVtXdfc4qIdkE+hGQfqOOcMBpF+fCOzeFzeHi659bkI=");
    }

    public final void G(float f, float f2, float f3, float f4) {
        oc ocVar = new oc();
        ocVar.q = oc.C(null);
        ocVar.d0 = f;
        ocVar.e0 = f2;
        ocVar.f0 = f3;
        ocVar.g0 = f4;
        this.Y0 = ocVar;
    }

    public final void H() {
        this.i0.a("$E$ak7/iWFVP1Vho2jl4TH7kTsUmxY9flUSJau0cphOS3Q6k14hml7Zf9KHL/tlryDIlk7KIqi1XFFliUgzbjdb7XzCEMLNMxJITvp773OIAyy28LfX2tNq5otB8OuKlGjkSqsfbuNuMxoe2CCnbSh1FPa6xt8FXuv5qPLVK1DfY+OABGL4faaVYFfYBqcJ+gdpJ1wY6omlv0iIEv21kJSiq3BAGNYhzK0foo8Pqt0GCAxDKk2REFc0KwFB6njNswM4");
    }

    public final void I(float f, float f2, float f3, float f4) {
        y4 y4Var = this.D0;
        if (y4Var.E("snow")) {
            y4Var.h(k20.a("dropout_color", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.5f));
            this.X0 = new ax(f, f2, f3, f4, y4Var.D("dropout_color", "dropoutColor"));
        }
    }

    public final void J() {
        y4 y4Var = this.D0;
        if (y4Var.E("dot_crawl")) {
            L("composite_fun", "$E$1UKe195kbiDG6wi8oL0LJ2RNQSqg4o1P4C+YH6sj9f23+9nRwX2afmqkoNhD2ikh8BPVX8g7425Tpn+QUI0c8x1sdDDJ/4+ry1qFMrCJGhTdnhgXwq1sr/7fiDOJDKGJg7etCyvw1gI2YPuhrKlMYxrXseYjd3t21R043kv01WzF63P1nzD4vy/rKUvDkRb5xO6ub5plE23YuGDCYtmcaOahsJrxfasXcTLcvJ9YHrQNxFYW1bYcjfjF2mGdYbtKN+g2KK6+VX6UiUuT52/h3ZYgpF+n7jk3t6x7i4g7jpB2YqnDXvv1sgEdgn0Tflacp27dcmOvbLCeKvbGu/tWGJqN6yZqHtEAv1P7MC4seZa4QHImfhRFdB5HfeLF7jSRtpQYGg9bn2jGDHiZZrseK5r8DPgdOcV1moDh3mPjfhCoRySKWd8N83n32FIa5wNKXekkHFknKrSHEctPxlc7Gydz19n/jtKtl7rsWEet0aHMk2/YhvHmZ4RtfxZK3IFlK13GmrIQXiKgpNNhap1B8Py2/Gi9f0mT6uNjsP6N6vSNXbBgG7PnnVgS9J4LVtlZwlBOpmYk0Ot1mT6uTR4MLyOv6AGrVwNyH51tCC8SuSOyxKycg7bPB4MB3zC1dKvqjoaqNOk7DheaV8qUP9ZNy67j/4e1v6Xnsqsit1B+/ZFk322txlrluh+ioCfYUDRxEY/ay+5oH8J8fewO8YF3r77DZnkyhV6iNJWq2Ff82HHR4ybX9dkhDnT+ooWhq+Aa59JNNbbCSbi7Mc7FMh/RCx2B7pPt3Jthwuy7SQJWklnJRRqsZyTk99ncAEuoOWcQXNqJHqQjU/e67OlAvTSnSj7SA4e3BGzeJvTkwHqsohZyDFUhl9BzBiWPIuzu3duy46day5CGlumnQxtLbI4Au1yCoJAGeRy6CBjuEUTijw8gxrf2ywFZ8XpmtJ+zNWh/QCZrRQn0add5rryJNYcpWxjbTIdoX9YkvV1/nx+PSUJylS6KCOJHKhIqLFfP7MoasXb3wD85TWo/FzVC7p/9qNEtK2UHGFOMasFv5kpkux8Kea9hlVnEpw2VLRcD0JcuIirzz1lj2ZDosGIjyt3uITlS3AO9an4S0vaW/OJnNEui29Uhs5V4BER97qJcpmR4EowGcwZQUZVXJe0X3qzo8gIz9/wqC0WNshbvXWRDhAUecJzNM6CHajTLBr9E2c3dhPboDHwsJNy2XqcKDIjwxg==");
            S("dotCrawlAmount", 0.3f);
            y4Var.h(k20.a("dot_crawl_strength", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.0f));
            O("dot_crawl_strength", "dotCrawlUser");
            sp spVar = this.i0;
            spVar.a("$E$LN/mr+4459R/JBu8szIF424IYgJMn0ZmFlhhE4JoQgEFR+C5xhVf/v+dgalwvUrw4VvFQgQByS6uVqx7+Eoq6I8P6jsP7Uw2ngXEWSPuQJoVrWvY1KoerwehHHIctu5jPOTkj2cW7m4yzVkLquX0mOAejX9UWpJrN1Oie0aDL5k+kZHhy+lAQyDD2Vsojw9ukQPNw0qGy9AgMjUZk9UktWVFKhn0ORdbsWkPYZIpHZ+G5A9Ejd+clMdWlKXIbPdESalw6CZxLxJsFBNJTHFTLOuepsrZ/fywpJPOj0AFf7fn67pIDASpZx8NF8C98KWc9eelaB8l5pOD43RMfbSdkDGS2l8hDCVOlkZPSAB+4vne+kQS6c4FznKLSVF4YkBRDia+XHw5Rv4wTqcp5O9vIb0euai3+1rkbZJ/vDiSjkuP52hPGshnCsoQBhLn9ChZB13YMeaxzTl2OBIzsekQSRUri25C6hqBnmr8WnNrlI7EpkVMfg8mzp4JqYgCz3foVvjSNY8vxlVYumLR+CSTpa+DJ92BtBsdqIb8RCY1qNKwxikfc8PmoRcuRcDLXD7XclFZ0YPAzLHlDzCqn5vgsi16s/pQBSnG87gfHVkLIkiMCcIRvv6FjesQ6Sj2kM2JrfNg1e5dUGTGg8WDgfeGVtFCRJ3rzkFaH3/R0IEHCsKzCbo44PVTErGQqmn1AIMs5H9yL+2wD+/jma1rdXNnftu7ok7jEF3oogUYGPJrWQh/9CDrU8fXVxO6pJJImhfV7FhvDwvfwO5lepO3xfSQ+DtPMYa2UXVsD+axrmVk+9pGhi3UiySx27a1dHfq5NuTGdSuHQGIdYTALDrzCLX9Fq8tNuOPymEgPshjk1/Q1zDlrb83T1CIGyEhmn0QYGerGtl5nkwp6J3XzXqnmM5IOjE/2aasQROv9iOWMk/xZbU=");
            spVar.a("$E$ZYBoYXr5VF8cgvMBZg7GEbbWS4mKRM0IdyHkH/74HxX8cW6H8Bs9lMBRmfZ89Dv3TAfAuhPdusDgcLmqd7YjmF9x8CHFVd2bwSBmPFk0Fmcn872B84HIPt5rQ4ebIHB9Sns5NT3XPiFPhQkcObLXAv1wl7JASpsazlupHBvK6o8wopfKgOpY2IPFtuSyfSYB");
            spVar.a("cpCar = vec2(cpCar.x * CP_C120 - cpCar.y * CP_S120, cpCar.x * CP_S120 + cpCar.y * CP_C120);\n}\nfloat cpLineF = uv.y / shortToUvY * CP_LINES;\nfloat cpLine = cos(6.2831853 * fract(cpLineF * 0.5));\nfloat cpFrame = 1.0 - 2.0 * mod(floor(iTime * CP_RATE), 2.0);\n");
            spVar.a("$E$67s3qLYom42w9x4F3c91ZFsWShK7QgtpOtpe2QUphZaVnUkFSWNlZHRdlpgMNT9yRMrEJ+IiS0ZX/RhpPW1LZIAnbRKmMzGxfEUafSgcghWidRkQHNpigEO+Wrn9FWu50KoijeIi19y7VTausxpHNQ==");
            spVar.a("}\n");
        }
    }

    public final void K() {
        L("v2random", "$E$O0WMRVQFfDp48diC3n0s+3f96IWLLeY1jwagU7nIX3PuxVhIIAMoXezp1DHHpoCt5fNLxCki9TNUqOKaGwUSKwoR/8iDbmqUzWGAX7zObHBT62g0NT/gfZ9RXmlsF3xl7zhGs7tqWp2R35G9ilC2Drz7Qle9XhADhsKpdBj+YEK69JZDu6dAfxU29Ahu2qWLbZZKOqa1onBgYSL1il8qV6pzmdHscXTkLBQ5HuDVwh4kB2QLT2VUnZ1RvYCR56/MmLLEqOWuHe/K+SlMGgwQIVS+tZ1cH5f2CqpjLgTuQ5Zb5myOkKlDK/ZLgf5pgZpDoUBP1+UMlMlY2lXUgMqMY+ULokhoiOiRQ6OpIYd0SLRHj/UrE/blpyodT6PpXyz6NTo9TiwWVAXR28vvJRZKKQdHF2hhOAkr4k0eSHaG4BB2t42nCiQGHlSEyL1EoOT4EoP8bQvpqTD+83S+7+iDJAavybEnWbaAcdeOPeWz5ofm1op27b/GGsuCAXMNuRzAf9PbYufsVg58oh4DQfa1bx3qNmiYSAOinx+D9VC2VBb4BDbG5iRt+NRBiq5tkR4Rpl2+3pE67RDKaKIHcprxmA9Q+KB8S7CkvpF0g4IjiM0=");
        L("fisheye", "$E$BkYPPqNT+1wKA0LoGuUJecrXTaDuusuq5ppvBs2k8x8jugqRFtMby+wlTjBKv2L4knQ9XDmdFXG9STjXcUHRq7ltbupcrPlsnBqD+Wrzk9LsZUHNX6zpkQkQcOD6iEfJMTFrJPf5x5L6Zf5gPSh7EZidMvNVOEOAOEDvcAUG0AeUUIM8ak6EL0HOlYp9aD+gsJkohMEKCgjHbG84t/znWSr0xePJo5VGJY0v29eBMHWjYIjiiKVdlAz/ldwgoAvJX3Ev//YjQHyFbhee4fYmjWN7TXsS1O0GxrTj9tTC/+aQQQriN4NrPUXvncDsaSiEwbjEGqLVcL2uk6ievIPA1lEeoIdBq8Gx//EwgyxKNSvFXxfGTXZdzh6Ydija44lcugtzenPq/Ncki1dXZf2Xqgckzl+JoXkYv1EKNFbzdnqzDgnxVc5jxkNDrbYXKQWMcO0wfDrmdaOFU/Ah+AvN50VnBhxLiL8x7s/nC7qlMJBQ4OnUYiV6aFisJTBpJnuoVZiF2YJmz5AC7+6Q/Z0ikKJ/i9U32h8zI8YSroZHed6jTrwMHMnTRiJd3iUs4Adv6FrudFL7jqAujWzDOt1I51QMQu37S1pBpUVo5lhbEkXkqWBCxcJBpXZhB0zgsPdzbBHIy9vLdrHoy1RX5PBdetxrPJ5fI7pHRNTGCX2kGK+t1NjbRBIzJ8DwTtckvl5SYFbNyfY1YfrvPr4V9nWiVRjg1j0iZ1E0AYoMEBRwcI2aGn3FCClZNHt/7+rHf0r6O47SKpa8vbyEo2bIu8a7nXF6hoQ5fPvSySx/y8etodl5BKtvMy62VSOK6pmxsyRrH31vyHH/NQTczRHm/CgUm2z2MhzAFzvmZ/8eH895HJPl4nEw+qpbpZR4oAWGIS0Bl5CdOWacw5fHeX/ylLVCxCgXH5qk4V7fDDhWuSXuYKGScgzPFMTzEUvy3cv4iSZ8CPL9gu1rK9op6djrZd0nd9RR4BPEZXwN4JKxdivu2peRNJ6EO3W1YOYqmbNElkwprrt+3LlZXcdUaRWCG2vfe2A+SdkGYoYkjR2gyo+IKXgYtvNAOFtPm1Xh9DxAvw6g1vgUXG1xtd7Q8G4JNNJfZEhAmjWQbuyONRHLVL6D429kX79bGHvftNGwrkrmd0mdF5yftxl7IaV8YGsGnDqLAJ3hP5zpJxdx/WnvPX7nad2PqlhtCPiZ2wJTnApRJkRM3+0ceLXI1hcuDa97elKgKB1CZwJs1LkiEsIj7QJfL99S+xs97RmhcCnRtVKqlnGnkQWQ3Po7SOTZbfih3/m8HOWI+oubReolM8n+S+OERvWDaXSOgVNXRTkmCRcGTb7I59iWSAKSRlZWOfqzcf4NuxHF0Udrilab4ErPYAEq1Zwsc0rtnI6vJJ3byx3wshSkXz+3axyeBLz0V4L0E1ArRyxbfl27faIPxW8AwcXSM9pYKP2UmmvlMrOOLnXGwDGHGx0cOlFlJZ5iAHlTjrmGdxZxSAC3oty3gh8HhOX9VNKWzHRw39Q9e7HAjjUGkktQsKalgnzMkD4VvHNnOXCAZ0TtmqcmvbaH21s6jgiFELZH/JAqKu9dgdsoaowTGvmfPHv2u7ZmmozuuYxeaZIxmjHpUPd6qdcyE/14ZcOWNzEAyoK6SBp82IEL57oLd7ncrUoq1gtv9zImWb1T4hqiIQ==");
        O("size", "fisheyeSize");
        if (this.D0.E("motion")) {
            S("fisheyeMoveX", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            S("fisheyeMoveY", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            S("fisheyeMoveMax", 0.15f);
            O("motion_strength", "fisheyeMoveGain");
            this.i0.a("vec2 fishMove = vec2(fisheyeMoveX, fisheyeMoveY) * (fisheyeMoveMax * fisheyeMoveGain);\n");
        } else {
            this.i0.a("vec2 fishMove = vec2(0.0);\n");
        }
        this.i0.a("$E$fkfYxZGDaaFvAeHLr3Q9boxFmZqgydOL+UNx2F31b8gS8a8HkY+4SOjxVjFmWGl2pQZGyzZdOptp+aXA3lugRMHKqJe0WfUdRo7d6SAIWJoABMmRQRNT+b/H0XVzTmh5K+BzSsbkSt3azbQJnOoAnJT4ryFHT+GyXMd61xPLupBClRC4teDXSvMenu7/GsZ6MsGKquBSqZVtvasfKXJ3HIIyhE1w7WI7DcoNMagpJdOCbMrqvpoXtf/g+L3Gnxs+5t51pu3QUWrkIdVwXNMnD1in+2AVHIKPXvywQL728dm2DjnWKymApLWkRx+YR8Syv0rsIE3+6zNP+NX0Fv+ZxzWBZJ3KzrXiqvZdkWkb29rAKjsI1PZ3bspnxEJNQIguPteoSiqMKSCBI4pL9kRdXSu8Ry87n0xELOkCG/lEfbHhoDtwqDXf7qII9Y02kmvmRLxtxalYHZoI1/JgpyUikKy1Hlkc5PO5T/ztgZVXKCupqmz3YTkjqxoMk2p8ABwS7NJIsDDjViJjqUlcnSgLsv5Co1AEKCQHB+mpK+yevVfQxD8kH0jooWrc+KhfcIROBdQCHwcouNtB53B8gRnBOxUKNcmvY8enK1VhBrziRUs=");
    }

    public final void L(String str, String str2) {
        HashSet hashSet = this.j0;
        if (hashSet.contains(str)) {
            return;
        }
        this.h0.a(str2);
        hashSet.add(str);
    }

    public final void M() {
        oc ocVar = this.Y0;
        if (ocVar == null) {
            Log.e("Filter_Pass", "addGlow() su '" + this.E0 + "' senza addBlur(): glow non montato");
            return;
        }
        ocVar.i0 = true;
        ocVar.q = oc.C("const float GLOW_T0 = 0.80;\nconst float GLOW_R1 = 0.020;\nfloat glowW(vec3 c) {\nfloat h = smoothstep(GLOW_T0, 1.0, dot(c, vec3(0.299, 0.587, 0.114)));\nreturn h * h;\n}\n");
        L("film_glow", "$E$29MB6zZ6iyiyN1MglYv1HMJYg5lq1U7h6zDgvutbPheqAIN7h8THsYe9ibiDd9FxsVlJvpO5Qie7/MbaaowsReaD1lGRWgtd6tD4PkEbOUI0uXmea7CipWY2YVOEJqX87euwth7pyciFGYkwilh+kneuZJH1JBWYwrxvHtC47eVtGQiJX5KxqKMmI//2VofvE/C6Hl8QPD6fI5RGQEbcmVoGB5XPVdSbGMGdvZye1wrgpaVtCNuvUoa+wvk2FvV+oNfkRcBjsHP4iAeLqo3x2LY+EfrQRkK5VmbTGM8ff/ZYbBhxZSuXYCU7f1VPTecA/zr9pw3Olf8Xwa0j5BWeUd3644EQBqYd/fIWoCgadJZtM5SmI0WsNbAM2VLAiSjjhKIYeQ+BsO1HxkrQdPrJ5YeQZtU7pS4bsfY45LShctcAokOVi+BLDKriNH3QayBdLFpOT3YPd1a9GW0+SHzCBBYrKngdqswXfy1CrgljiD68OX/3VQjXmVK+sRSrbTdgw2cxLV3zWgcSWZb5xMOGsKW7Un2yoRvkHprj8DJ5OFj9ncnOwL12V3rNZZnRXocvZ4UzxM6wzFXn1uD2Q6EfxENJ7CDeruhH5jCKMDQIO/CyXrkPKjpve8PnVKyif/LwGrDzAVkYkpqB+G0rSxrhIY9ek0tOjJIAX5Fwe/THhE+hWGEnGhPFW0gnlt0TBJiRhqNfkjkiicjCv5+e0plI01YecNcnE/Ps9qSGtOJTfYZYAbp1nu72stlwz/xZqR6QE4eLqFmxZBFGgxlJYgGUcaoFu6vfGk2jUqGEnUnmZIOa9gdyXXJ/Ghzd7afXSjHI1rZ60EirIpIndDgSqo6ABmhPMtYarP2kjCUyFcv4wDvn2BIn1d7PsOLC7G4tFI58");
        L("film_shoulder", "$E$0j6SWvVUatTInYxjEjjZgyJvGPYYKyjRfFUYRXjoCyW67Fwz2jP/6KrrSDC2j6SIsAqKAUnXRaeMarix1TUr2NdtbcYxCcPSgWiVkbssGmWiMGCqhz8bA/iSms5Vj939h//8782STxmfn8osoY+lvbnXJcidRQs8ynkaheSqpXVp9xv//7SclaHnLkbODgHSh2KixTj5H6vSqra1LNakWQ==");
        String str = this.W0 ? "$E$w4jL+VuP/wSTp4gBxCodTLMpLRvBUSsLqK5yAiyixu4NqMNkMNlhT7XcziNzurRBcZql5VJvt1BQIUgCxSpTqGSSiCOteMm/LvKTj8EN2a6z+uAwJ+H4YS6+7phYsekf30J4Zk71nGX1X3hRF1RvlsQ97pFCxTzQaCtrXBMi6QmIe1fruDS1nDO6zEtS2o24mkPYm152xqf8Lj5MfHUISuMuyEFzI2NiI2fscUJYBjeJUPPSowraUN91SdD+TZxJywPCaWE5fXHy0H+eT/Jww48YQg3U6C/UPTo5rG0XklppVDX19gy0t1o4aTAcwSNBs6S3uOMT97uINTZGFlbnjA561fWK4n58GwZiwcEKbqAaB/24cRYMfamvTmKjUOiAXdvUs38gjSEsBIxCurzrf9/SxtHlWrptvZzoW8S6zq97h6qUg4aqRftwe/7UvU2K5BABPmvitfiOxor+Ua2KOPiINvaORMohHwwcz27hf1FhoW6Rf1cgfyv0ne+WhDW1Ee1TZo5N+CQn3RGU94QkwkGBGWXdRIL8kkGm92ZkAUKP2JqbL7oX1V/Rz5DZ9+xn" : "color += filmGlow(inputImageTexture, uv, vec2(shortToUvX, shortToUvY), texture2D(inputImageTexture, uv).a);\n";
        sp spVar = this.i0;
        spVar.a(str);
        spVar.a("color = filmShoulder(color);\n");
    }

    public final void N() {
        this.O0 = true;
        this.D0.h(k20.a("grain", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f, 1.0f));
        O("grain", "grainUser");
        L("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        L("grain", "$E$0i1gasS0xnBf04XYORX6NcEu+YSHU+NyrKBxduKU8X2ImFmUNbrnKfwemBJuxOz070gkmemIu0mf6fHcw24kLVUj3U3AMewb6iTtLipFbTZJOtHf4e/xlRX1jnnkFlxinpfMetan/H1Ior9XG6ENBshhrP4DvTE4gtabZJyX3CYwOC9TnpFgKS9KACOotSn5quSJ92S0cFqodv8g6MorUK9LkXxggpHWcNU+k66B5owwt/5rY48K+SMzfoToOojkt78poa1RAKvShjrJ8uTAT61npVSLwsP6Lr8EBhMrS/ZmYXasYy4cACOBLiw/6nJhYyNpRK3jJF9ZJgxHCnYh+t3bNxExh72Kfrc4ithe3Os1weYXA2sjkayRRTR3TsbGwY3JO794SJSlq9nTZ0OuEKj36HHQk9I8YHDM/Y7mSOupCYRc1oFrU5BMkI5HIU1MC87d90YbNUI5YcxrgDe0LMsivoaddIQoHEEoSTmwyJqy/0vIdk/PIr2J3lHJliAIJXZ+5ZDbwP45czTD/dlTdE34CSt1Ug3e+zNOZJj2VRH++86oqd73bKuFGD2kpxUFgZuCwlonHf4sQGVIM72PN2oqWd9U2RPVCp7mAKYTQAGV+ZkKGoYH9Nu51PdoG4Q0KoDqapiG4V+civRdIVPkspWDBZsoStb0GzlYvKWBIpJMbhZbOtzD2ynYHuzt2KmVTFkM3CNpJ+0bJbROeHsTegsrNIfo/bNcrq1QYRFTSP5zM2666MT71KToZgDWIrNijqg8xTnZBoR3jLDs+b7Zp5y1Ft6tJpCgKuf6atuPVl6DATwfHuH6E4N71JdgylO5Qpe64BSjHCVjWn1+Pmsk5WBb8c722WaOd8aDeX2qLhDKzfRB/WzgC2N8pLF8NelXxmW+3yrFboqF6xpimQiGUKzG6/f57G6Fbo9F1oCWCTyHS7V92frHX/IRkZIGlxqAyhW0drFWacRSfKGpFCb7o7zv17zAgPLlPd/Uq0Ye+IU=");
        this.i0.a("color = grain(color);\n");
    }

    public final void O(String str, String str2) {
        S(str2, this.D0.D(str, str2));
    }

    public final void P() {
        L("saturationMatrix", "$E$90pkzmHDZZ4LnSRao5eXgE6VA/gcyzdcYpExDx7lmXH7LizOdy45n0auy3PhzMNlfmexquLmwRGVMi7moNkQoBegDRVg3Opi/zuWDTc79wSLXjCmjoh2NTVCi/R5yuAvoiTiO0b4v5gyPRoPUKiZn3EB9OKids7CsqQRzGtuj01W7BostKTunGPIkOHjQUIRURFsWvUUsrUbPm+D3M5WcxbNZ4xG/yyV+STWeJR9NK6KSZOuvIu2wEX0eUJVAxVVkIAsSmfo+QGQ6VTVzGRvIrVG0Jit38gzDugTjNWl+Sridq8ib8MM24pSo5zhl7sXCCbUDA4D3BtpcQRklBCTRJimyP4LPToNTtSRdSjAMziCrj4s6CNGin3v7jI7lYy/B+bvbAZCPHdf3uFqDyfTgAcsbJeyC3Z3SIFhn/adUQyr7xBcVrs9lP9xvA1DjGVRXTeXHjyqsbGC5+JjHJT8HfyZt0tIe13OyiFSfVg6kEy1WMhJLPikGpVcGmgFWbgPChM27WAFKWkwbOAWTup+FcXtx9DwW9WQwGt6Ju+jSh4aLbogfxbWPQEfaVQDwlLzTUPngZFtIs6C/EAZMehCLQ==");
        S("saturationAmount", 0.56f);
        this.D0.h(k20.a("saturation", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.0f));
        O("saturation", "saturationUser");
        this.i0.a("{\ncolor = ( saturationMatrix(saturationAmount * saturationUser) * vec4(color, 1.0) ).rgb;\n}\n");
    }

    public final void Q() {
        L("v2random", "$E$O0WMRVQFfDp48diC3n0s+3f96IWLLeY1jwagU7nIX3PuxVhIIAMoXezp1DHHpoCt5fNLxCki9TNUqOKaGwUSKwoR/8iDbmqUzWGAX7zObHBT62g0NT/gfZ9RXmlsF3xl7zhGs7tqWp2R35G9ilC2Drz7Qle9XhADhsKpdBj+YEK69JZDu6dAfxU29Ahu2qWLbZZKOqa1onBgYSL1il8qV6pzmdHscXTkLBQ5HuDVwh4kB2QLT2VUnZ1RvYCR56/MmLLEqOWuHe/K+SlMGgwQIVS+tZ1cH5f2CqpjLgTuQ5Zb5myOkKlDK/ZLgf5pgZpDoUBP1+UMlMlY2lXUgMqMY+ULokhoiOiRQ6OpIYd0SLRHj/UrE/blpyodT6PpXyz6NTo9TiwWVAXR28vvJRZKKQdHF2hhOAkr4k0eSHaG4BB2t42nCiQGHlSEyL1EoOT4EoP8bQvpqTD+83S+7+iDJAavybEnWbaAcdeOPeWz5ofm1op27b/GGsuCAXMNuRzAf9PbYufsVg58oh4DQfa1bx3qNmiYSAOinx+D9VC2VBb4BDbG5iRt+NRBiq5tkR4Rpl2+3pE67RDKaKIHcprxmA9Q+KB8S7CkvpF0g4IjiM0=");
        L("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        L("s8_hash", "$E$NODxRE7iRGaQJMV0l0GKs0Aiu9eI1qv8AOKwQXDva4PSAIDxTPkUFZNaELeQNz0Kfq/mFMDX+fVs3tkGCg7MCiYJM2CoHnfF4QRw1F4gyrwfTMeJ7W+tb2gVIFkE2q2iIPTDeYeF4gRQQ9Rw69vwNgq3ZgW9Xeq95czGbGuES2t0I1dmo7LydbcjpyPhwYHopjRpWJlPpYDeteQF6Ed4irh8iBJ5KOMTq5dsPdcnJgmOw94jnL4DwAE5R4ZC3ZxbtNffBL4TsAbfBt0Ia0mUK9gJueYWSVOH6M+TlQjfSSVV6OZ15ZPgossAnMFuShW78MY6tdhfdC9gekJW1O1ctumpec4z3BRqkpJxa3evvhHP7/qQJQJAGjZFL2MOv0SZ1nxDkWvWaDjfbY6kt03DcZIqd2YmsFORTGD4BycbD+cLcj2+mDc/gnpoVMWAIa3BeAiB+J4RzylWDc9TDBS4OXT11Yn20N8oxrYTFU1ja/zjUUwrNwtH0Efu7kvk/B8KI451aNYT99/hCyS1eJYLLpO7Wer1kwbdXaJF7FTyxt6lnFGTc6+VGg4qav/7xnIX");
        S("super8Amount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.i0.a("$E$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");
    }

    public final void R() {
        this.i0.a("color = vec3(texture2D(inputImageTexture, uv));\n");
    }

    public final void S(String str, float f) {
        ArrayList arrayList = this.k0;
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
        this.l0.add(Float.valueOf(f));
        this.n0.add("float");
    }

    public final void T() {
        L("downscale", "$E$IL40mkNINvYZmMdHlHdXtuyki939HH/8J1SE+XGd8RyigYHqAzrXl0hVoS2SxBoTyVa/SGZSpW1349E9wrfHYxhGHOA1WVOnzhVFzdetImw4cNwq4mhzjL7jETfqzXc37I6VlHvO2drkT3wM9pnlQA==");
        L("rgb2yuv", "$E$DrX1HY/kpjAPQCfEYIThHgbZJyDnfzUxiEeyCk+y+kD35N6gqXC/io3CYTDEGiZPYB/CO+34bR62PxgqwoSb4YBm1SQZ+eA4bsSgOfpAoisG+SHaRJ1J1OEhEhgykq8uLE7jb2LXlU4ZCRdqdBsKOFn3SiWFFEB2ZnBotvE+N42toZhxbT1km/7C+JePko5bDjrc+uRNzlZ8cdH2rYpZAez0J1sWzmkkivNNFiLUUkcMeWDlFVlLRPrMaOWtY9C/");
        L("yuv2rgb", "$E$PYDR5TZeFeCWJjqzVMoljfxEti+BdRAPSI3VoF5YPA8Ud1Zmc33J5meCxwR7Pmci6f9IAd098VNb9dxrOgE+d6v8d6pLIRCwaSYNL5NT83W3Wr4s/zRgyItIos7POD1JIZ/fQOr7yBNGnFku6lGF7g8pvirhQ9DPy0q7JfnDc+g=");
        L("visionFirstPass", "$E$aGWrI4w8hOnIQ2V0ReQrKgGkAzR2DV9Lrir5DqgU75BSbYUABwEjWjUB3ABMMDhHSFJUCemfo8YAWIVTZ4nMC18pEAI/AlfnLvoZLgSL83vyBfrbUa4+IgOcS4hSIiz8lgzDhb6lMrAdVf62XQFh4AVQOQnWCG8//z8/p4L6iP43TUS9NB+p8W/Yfih9rzt5EH9yH+YJbCXUvFFu0QpV+nAvUm0cMLsxSFBZBAwElSHMgDXioWlzbjiQgqjV5Kye");
        S("vision_res", 19.0f);
        this.i0.a("$E$0RVeHElHRzdzgK1Iphl+CdmTdrZbbj913pusHGB4FShQ2s6ocxz57uYR1bAQgpjWMd3wSj25rXjxo/TvE4qY44T/aHp5ugNTE04dHyEGkNa3F+QnJiqezDhy6E2MH/CdK6s416t+Jl/5+E/ifMXM4akyAVmGtv1T+HfGpgbBWvyRVu2OiNfI6WivrjY4eh2O9UbKSAM5fjKZnF90xpzmHVPaeDMlAx4YK5KUeffo6ocf5MvHouieKNvz8FFmmkTppfrL/OOE0WH9KCHuXA/fAaRVOBz4I5gK1B1Ztfzy0svFrWB5aEaK5okbwMWvR0OEIN7jWPM979cZbxh0dTYn2vzKOMml2kcwfFVWb7Qx0U4wFms1auDA7BAJTTvKeuMbND+eHVGk4LCVLrAolzWo6k2flIOBzq/2IO7zftKFlDRlI0JSJNUzBJsuRceTuTryfS/IJYIv/guq/sKBu0/qRJjwGN7hHX6RHaAt+Rc+4MHHB/IODOQLgX5DQ6IRjn+JCVORh/9xbICjPvH8q+19H7JaZBAb1blyP7LWBgwpO+rvZD/OEGIEFaYiknbGwzRSMSu3XUWZEBEEBdw4GS49LjzTOmduKk+kpMdjcfT/FUF8qTx3Avv2GhYNawJzIM2EoXpuJ5Mms1r2Pq6LYQj7hRsZZ9umyuO+zFYTD0pgZ786fAPH5aq98nY8WhdoZ8M8TtRLqI4fMFIx1QP4XoyqXdJEppEMfc9u0TZ/BugOVvU/AXTfNdnr0GGiX2MNipV509y9l1A/gAGVUG1kc1V1DbcDadlrHL712woIAtzUhX76cY6D34H8ZR/WMIUZZNDsQ6P251O2/pz2HLq7iLqwZmRsV0nD2j3j5HbLoGEmNT1F7euuRkaglml9qdDrGn1dg8g6ajGdFjo/wRo9FtxdYWqLvFxuU5Sowt2cxFRbJIyprewxscMdljpNzBRIDsqPk7TM3v75+5GRufd/8TiGLdQBUxI4aRmImVKvqDeRkPjmIZDZuVgcu3Jo7SN2FhMiOilWI990091ibUmj5Uw7Cm9iDlcbESufk6kdAXar8rU6Jnp4pPBN9f16wCF0HHYXCZz9KZ7IC2SPkPtom22uphdSXqON9SSsqU+o7rSdPLyGH9XX1qFwvWjoKuQFBARDx8ydMBmRvMDkeCHOuFdu2S0cYLDih303STtuWKwUUl9nWZYksvgsEnR9+OrAlEVq");
    }

    public final void U() {
        this.Z0 = true;
        n8 n8Var = this.c1;
        n8 n8Var2 = xm0.a;
        if (n8Var == null) {
            n8 n8Var3 = this.a1;
            String str = this.E0;
            n8 a = xm0.a(str, n8Var3);
            this.c1 = a;
            if (a != n8Var2) {
                f20 c = j20.c(str);
                if (c != null) {
                    ArrayList arrayList = c.t;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((c20) obj).a.equals("lutIntensity")) {
                            S("lutIntensity", this.b1);
                            break;
                        }
                    }
                }
                X("lut_intensity", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f, this.b1);
                O("lut_intensity", "lutIntensity");
                this.g0.add(new br0(fo.s(new StringBuilder("luts/"), (String) this.c1.q, ".png")));
            }
        }
        n8 n8Var4 = this.c1;
        n8Var4.getClass();
        if (n8Var4 == n8Var2) {
            return;
        }
        L("lut", "$E$2Eo2zWvcoX7l01mOUZt5ozs75nNZ5HyUvZQqcjSwzLfdHbXNQiNhQOOTiz3VYPK+14nu5G5QZ4eG8q8yD95xE2XNM0tjcUxXgYxJE9OVXBVk/4yDyDd0WWqoLHTOSYd2bkfCUIbgRMiGv+dyRJeoCXiksozrKquUe0ee+ySbEyFHlJfNbKPz7lnkrS0HYS/6MSI1xYC8rFjF1oPsnb8BzvAd0WucFNtkzmVziiQyVHVmSOAPTrEwV8ONS9YOh0yUExPiduMCYfRPbNKEeSbfNnoHxL4G5wfW82OebCMzC3wvkPlsC7UxJWEuR/2SqQhY4CWjbzZ2M1VTlSCe6CpYDEEMnOkuIW7aY6G0P2Jl/1QMV5MwG3kVcTJIbFd2ZJP8V0Vq5qkZz1oJ/Qs04MjKhOZuZI9uRsjtksEnLhP2+waB0hQt2EEcvMrrdzgajd3rJmIjsOmQU+ocXa4sHZk7Op2QqrLQcC21n6RkDORGCJbsFQdRBgEUsNvYBPAX4Vd1zcVhDm/8dCeyXoTAx4jXV/f6DzSlx2rwKdnjYmPAjhNsYoBfCJQhnPY98ZsAnliKY5apYUQjuSjH0snmyqhXT8S3GjOm1hwDALK+gk28gCqV0mHQFP+70zsthnvRD6coZ8yttL5LsBnrLoagUf6IzCVQXodEa1OXhqB+wwRC9svfQGzJEl4pU8ipH32VZ9jrjd2PygoQjfixgVCeljQPk6xG5B3lgh4bDUGVRiABTdf22LmVjF3QB3t80H/ceJzt11F0lyl5o8SNB6PjZUbly9RWNFMr9dqJ2vUTXYqsyywJpSXQ1kKAUJ8X20axko6G/syco/13b1F9ZCJeaqXHfCV2vnd+0RhJEN0QEO/0S7xjIA6BNuoYoaoxhY/LCglz5sQFIlS5wGZFuhq9vyS31VI2Dz+NuZK1d1n1kIVcc5EYGfNDIcsE4j1RTnCCDJ9RY0OjATTgMGSLZ8f6r0IydfrgsSSKzxW41KkRN+7pTQCejOoq+lUNtXp9U4uHoJkPTNvj5ygd4AqS5ZJ04Hm0am4e0JBti3H5/cu5jQD1OfRHon+JOOvRjtRqbC28/QKw8GsNKV9t+UupbY7NmfDZitZrFl56rV4hpcDejKH8rhaA0/rRwm3/u36GIWUvKXB+tVw+mLsG1kGRkBkbVg5u9jNfDPFsk53YNEwBXBsRk3w/6ev9H88eHgBXEAOx+tBb");
        this.i0.a("color = applyLUT(color);\n");
    }

    public final void V() {
        sp spVar = this.i0;
        boolean z = this.F0;
        if (z) {
            spVar.a("vec4 osdC = texture2D(osdTexture, vec2(textureCoordinate.x, 1.0 - textureCoordinate.y));\n");
            spVar.a("color = osdC.rgb + color * (1.0 - osdC.a);\n");
        }
        spVar.a("gl_FragColor = vec4(color, 1.0);\n");
        ArrayList arrayList = this.g0;
        int i = 0;
        if (!arrayList.isEmpty()) {
            br0[] br0VarArr = (br0[]) arrayList.toArray(new br0[0]);
            this.b0 = this.f0;
            C();
            if (br0VarArr == null || br0VarArr.length <= 0) {
                this.c0 = null;
                this.a0 = 1;
            } else {
                this.a0 = br0VarArr.length + 1;
                this.X = new int[br0VarArr.length];
                this.Y = new int[br0VarArr.length];
                this.Z = new Bitmap[br0VarArr.length];
                this.c0 = br0VarArr;
            }
        }
        this.H0 = arrayList.size() + 1;
        StringBuilder sb = new StringBuilder("precision mediump float;\nprecision mediump int;\nuniform sampler2D inputImageTexture;\nuniform mediump float iTime;\nuniform mediump float width;\nuniform mediump float height;\nuniform mediump float fboWidth;\nuniform mediump float fboHeight;\n#define fboResolution vec2(fboWidth,fboHeight)\nuniform mediump float shortToUvX;\nuniform mediump float shortToUvY;\n");
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            br0 br0Var = (br0) obj;
            String D = cr0.D(br0Var);
            if (!TextUtils.isEmpty(D)) {
                sb.append("uniform sampler2D ");
                sb.append(D);
                sb.append(";\n");
                br0Var.getClass();
            }
        }
        if (this.O0) {
            sb.append("uniform mediump vec2 grainSeed;\n");
        }
        if (z) {
            sb.append("uniform sampler2D osdTexture;\n");
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = this.k0;
            if (i3 >= arrayList2.size()) {
                break;
            }
            fo.y(sb, "uniform mediump ", (String) this.n0.get(i3), " ", (String) arrayList2.get(i3));
            sb.append(";\n");
            i3++;
        }
        sb.append("varying mediump vec2 textureCoordinate;\n#define V vec2(0.0,1.0)\n#define PI 3.14159265359\n");
        sb.append(this.h0.a.toString());
        sb.append("void main() {\n");
        sb.append(spVar.a.toString());
        sb.append("}\n");
        String sb2 = sb.toString();
        this.q = sb2;
        ArrayList arrayList3 = this.T0;
        arrayList3.clear();
        ArrayList arrayList4 = new ArrayList();
        Matcher matcher = d1.matcher(sb2);
        int i4 = 0;
        while (matcher.find()) {
            int parseInt = Integer.parseInt(matcher.group(2));
            if (parseInt >= 1 && !arrayList3.contains(matcher.group(1))) {
                arrayList3.add(matcher.group(1));
                arrayList4.add(Integer.valueOf(parseInt));
                i4 = Math.max(i4, parseInt);
            }
        }
        this.U0 = new int[arrayList4.size()];
        while (true) {
            int[] iArr = this.U0;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = ((Integer) arrayList4.get(i)).intValue();
            i++;
        }
        if (i4 == 0) {
            return;
        }
        oc ocVar = this.Y0;
        if (ocVar != null) {
            ocVar.r(i4);
            return;
        }
        Log.e("Filter_Pass", "'" + this.E0 + "' chiede frame passati senza addBlur(): leggera' il frame corrente");
    }

    public final void W(n8 n8Var) {
        if (this.c1 != null) {
            Log.e("Filter_Pass", "loadLUT() dopo applyLUT() sul filtro '" + this.E0 + "': il LUT e' gia' stato risolto e questo default viene IGNORATO. Spostare la riga .loadLUT(...) PRIMA di .applyLUT() nella ricetta.");
        }
        this.Z0 = true;
        if (n8Var == null) {
            n8Var = xm0.a;
        }
        this.a1 = n8Var;
        this.b1 = 100.0f;
    }

    public final void X(String str, float f, float f2, float f3) {
        this.D0.g(k20.a(str, f, f2, f3));
    }

    @Override // defpackage.cr0, defpackage.g90
    public final void a() {
        Bitmap bitmap;
        super.a();
        int i = 0;
        if (this.F0) {
            GLES20.glActiveTexture(this.H0 + 33984);
            iv0 iv0Var = this.G0;
            int i2 = iv0Var != null ? iv0Var.f0 : 0;
            iv0 iv0Var2 = this.G0;
            Bitmap bitmap2 = iv0Var2 != null ? iv0Var2.r : null;
            if (bitmap2 != null && !bitmap2.isRecycled() && (i2 != this.K0 || bitmap2 != this.L0 || this.J0 == 0)) {
                if (this.J0 == 0 || (bitmap = this.L0) == null || bitmap.getWidth() != bitmap2.getWidth() || this.L0.getHeight() != bitmap2.getHeight()) {
                    int i3 = this.J0;
                    if (i3 != 0) {
                        int[] iArr = this.N0;
                        iArr[0] = i3;
                        GLES20.glDeleteTextures(1, iArr, 0);
                    }
                    this.J0 = ef0.K(bitmap2, false);
                } else {
                    GLES20.glBindTexture(3553, this.J0);
                    GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap2);
                }
                this.L0 = bitmap2;
                this.K0 = i2;
            }
            int i4 = this.J0;
            if (i4 == 0) {
                if (this.M0 == 0) {
                    Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                    createBitmap.eraseColor(0);
                    this.M0 = ef0.K(createBitmap, false);
                    createBitmap.recycle();
                }
                i4 = this.M0;
            }
            GLES20.glBindTexture(3553, i4);
            GLES20.glUniform1i(this.I0, this.H0);
        }
        while (true) {
            int[] iArr2 = this.V0;
            if (i >= iArr2.length) {
                return;
            }
            if (iArr2[i] >= 0) {
                int i5 = this.H0 + 1 + i;
                oc ocVar = this.Y0;
                int t = ocVar != null ? ocVar.t(this.U0[i]) : this.A;
                GLES20.glActiveTexture(i5 + 33984);
                GLES20.glBindTexture(3553, t);
                GLES20.glUniform1i(this.V0[i], i5);
            }
            i++;
        }
    }

    @Override // defpackage.g90
    public final void b() {
        Bitmap bitmap;
        Bitmap bitmap2;
        super.b();
        GLES20.glUniform1f(this.t0, this.e0 != null ? r1.g() : this.B);
        GLES20.glUniform1f(this.u0, this.e0 != null ? r1.f() : this.C);
        GLES20.glUniform1f(this.v0, this.B);
        GLES20.glUniform1f(this.w0, this.C);
        int i = this.x0;
        h21 h21Var = this.e0;
        GLES20.glUniform1f(i, j20.o(h21Var != null ? h21Var.g() : this.B, this.e0 != null ? r2.f() : this.C));
        int i2 = this.y0;
        h21 h21Var2 = this.e0;
        GLES20.glUniform1f(i2, j20.p(h21Var2 != null ? h21Var2.g() : this.B, this.e0 != null ? r2.f() : this.C));
        GLES20.glUniform1f(this.z0, this.A0);
        if (this.O0) {
            GLES20.glUniform2f(this.P0, this.R0, this.S0);
        }
        if (this.o0 != null) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.o0;
                if (i3 >= iArr.length) {
                    break;
                }
                if (this.r0[i3]) {
                    GLES20.glUniform1i(iArr[i3], this.q0[i3]);
                } else {
                    GLES20.glUniform1f(iArr[i3], this.p0[i3]);
                }
                i3++;
            }
        }
        if (this.s0 == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            int[] iArr2 = this.s0;
            if (i4 >= iArr2.length) {
                return;
            }
            if (iArr2[i4] >= 0) {
                Bitmap[] bitmapArr = this.Z;
                int width = (bitmapArr == null || i4 >= bitmapArr.length || (bitmap2 = bitmapArr[i4]) == null || bitmap2.isRecycled()) ? 0 : this.Z[i4].getWidth();
                Bitmap[] bitmapArr2 = this.Z;
                int height = (bitmapArr2 == null || i4 >= bitmapArr2.length || (bitmap = bitmapArr2[i4]) == null || bitmap.isRecycled()) ? 0 : this.Z[i4].getHeight();
                if (width > 0 && height > 0) {
                    GLES20.glUniform2f(this.s0[i4], width, height);
                }
            }
            i4++;
        }
    }

    @Override // defpackage.cr0, defpackage.t00, defpackage.g90
    public final void d() {
        super.d();
        ax axVar = this.X0;
        if (axVar != null) {
            int[] iArr = axVar.d;
            int i = axVar.e;
            if (i != 0) {
                GLES20.glDeleteProgram(i);
                GLES20.glDeleteShader(axVar.f);
                GLES20.glDeleteShader(axVar.g);
                axVar.e = 0;
            }
            if (iArr[0] != 0 || iArr[1] != 0) {
                GLES20.glDeleteBuffers(2, iArr, 0);
                iArr[0] = 0;
                iArr[1] = 0;
            }
        }
        int i2 = this.J0;
        int[] iArr2 = this.N0;
        if (i2 != 0) {
            iArr2[0] = i2;
            GLES20.glDeleteTextures(1, iArr2, 0);
        }
        int i3 = this.M0;
        if (i3 != 0) {
            iArr2[0] = i3;
            GLES20.glDeleteTextures(1, iArr2, 0);
        }
        this.J0 = 0;
        this.M0 = 0;
        this.L0 = null;
        this.K0 = -1;
    }

    @Override // defpackage.cr0, defpackage.g90
    public final void g() {
        super.g();
        this.t0 = GLES20.glGetUniformLocation(this.u, "width");
        this.u0 = GLES20.glGetUniformLocation(this.u, "height");
        this.v0 = GLES20.glGetUniformLocation(this.u, "fboWidth");
        this.w0 = GLES20.glGetUniformLocation(this.u, "fboHeight");
        this.x0 = GLES20.glGetUniformLocation(this.u, "shortToUvX");
        this.y0 = GLES20.glGetUniformLocation(this.u, "shortToUvY");
        this.z0 = GLES20.glGetUniformLocation(this.u, "iTime");
        if (this.O0) {
            this.P0 = GLES20.glGetUniformLocation(this.u, "grainSeed");
        }
        if (this.F0) {
            this.I0 = GLES20.glGetUniformLocation(this.u, "osdTexture");
        }
        this.V0 = new int[this.T0.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.V0;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = GLES20.glGetUniformLocation(this.u, (String) this.T0.get(i));
            i++;
        }
        this.m0.clear();
        ArrayList arrayList = this.k0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.m0.add(Integer.valueOf(GLES20.glGetUniformLocation(this.u, (String) obj)));
        }
        int size2 = this.k0.size();
        synchronized (this.l0) {
            try {
                this.o0 = new int[size2];
                this.p0 = new float[size2];
                this.q0 = new int[size2];
                this.r0 = new boolean[size2];
                for (int i3 = 0; i3 < size2; i3++) {
                    this.o0[i3] = ((Integer) this.m0.get(i3)).intValue();
                    this.r0[i3] = "int".equals(this.n0.get(i3));
                    if (this.r0[i3]) {
                        this.q0[i3] = ((Integer) this.l0.get(i3)).intValue();
                    } else {
                        this.p0[i3] = ((Float) this.l0.get(i3)).floatValue();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.s0 = new int[this.g0.size()];
        for (int i4 = 0; i4 < this.g0.size(); i4++) {
            this.s0[i4] = -1;
        }
    }

    @Override // defpackage.t00
    public final void y() {
        long j;
        int[] iArr;
        int i;
        String str;
        int i2;
        int i3;
        if (this.O0) {
            Random random = this.Q0;
            this.R0 = random.nextInt(1024);
            this.S0 = random.nextInt(1024);
        }
        super.y();
        ax axVar = this.X0;
        if (axVar == null || this.A == 0) {
            j = 1000;
        } else {
            h21 h21Var = this.e0;
            float g = h21Var != null ? h21Var.g() : this.B;
            h21 h21Var2 = this.e0;
            float f = h21Var2 != null ? h21Var2.f() : this.C;
            int i4 = this.B;
            int i5 = this.C;
            int i6 = axVar.s;
            int[] iArr2 = axVar.d;
            j = 1000;
            if (axVar.e == 0) {
                boolean z = i6 == 2;
                int[] iArr3 = z ? new int[]{512, 96, 96} : new int[]{512, 96, 96};
                sp spVar = new sp();
                spVar.a(z ? "$E$D7uuTxnNuIsmG8fOtr2BVoYpSLglmj305jGuocIVALgC9k20u7s/FKvTmyK1GVbS3J5+HCKiHiey7Am9j4UeZPoxq5Z/kMggIufz3oAoectDZgcinR2l2zwgWnQoSFPAWl6+a6gXGNyAUOllGaqtMgIXe/467p6WIuBdqvHQtiZoe42d5KdF4gmeRtZu4X3DiE5yFmZ0ZILOeEhZMNNeGeM5P7gMaHfWWuFpo/xq7mBmsTx5Rrfraej/kvFcWqyHjo6tAyWtZT423xZV4h1aGEfBRhybwmQ/83YtBU5b/avsWpcVOyK31erkR117qabzQNX5XadFLtitiuUGSDzd0EZDu2e3rI7JaL3Pd5Q05oHvYuqo06e63tYxFDiRXyH9n8266xgWAFy9RezrbusvNE1hCOAMmDlrRVB2pcIsIy1JbXeEOYuPOgT2ubKKgZV1rucs3kYMtUsO3avnZkrsQ42SGSPZ/LesBj0K9m2pOvDdteiGOZPrJyxrs5R0gm8Bdcx6eScz5bGk5EPfvqFpmV62xHlrCfB724Kqq3LenZ61/9CEcyvJU9FN2HVkSTRbZVYiSpPnjJJU6wC8vKlxW4EF/6rBp7weftKnsWYchANdcGnAsUYs0wq6T3RlLRuYB6xMdaj0JRNxzqalyL1R5gIP+Bi3Ux87iFPF3HQRgI7elLyKGriy37KcclaIfznIpgl5cH2eZuN7IghIxq6tn9Jl+814iCXnJ8X3zRFq7r0AV4Mjaeyou+idkiWTT+MwC65rRtu5fdQ5MWBYzx7Q7vcBvMYnxOqqlYItOTa9a7VUqeaGKIgTRuzSuuoKMX1rlI7zwPkk0VDhSdRRJbTPhB3qQL2IkuKug3H5xTOcmUk3zdCPtASAKu1RMRZoOo101FYrWvtYzscqC+ShdT/SZePZ6zuc9udryjTLjaa+jS2/C/TyfPUJix/1oFJskgIZZSvtjXWRBrDDgs75v4UJMt+I8mRrwPWItwNFK9UYmEIMoT4GXK3zzqiEiPjkbro5TYzxXyEt/SuxPUixqNiox+dE+DGwS6EppK8MRKp4H7OzsdhRi0XTSuRjlh/qVUBkprVeKKumEy6q3Xzf1Q5UZhpA2UejSqx2kRf2n+yiFsmwlJQ7nZCNDx+/ZIJ2LmWtt8OAWIQ5TuF1ffNFRb0F9KhJi1C/HNUEk3zaDzzg+MHWc9AIzJAbAs57pjMUzAAEFgdn7wV3oyysr8PDhwnfIkPSkNCMIpt0JRt124sgpMjr9L88LrXL8AO2KNeetU0dY9NJn40HsK20NcaEIyOQ/TTws0o4V0RsVpKAGIYuTyjXsmnQ64SmpXl8ZmclbffIsFLkDWgGzjQ/+SxjhENYgx/v6JKwc+aRCh0KN60D1pu5wKlhNmLr8cbyMxruFE3zLvWN+rmjRFJ3O+VP8FweLq422DCd/d75T9OijuODgjGlxWMWcdfXgyS0F93Xa8sbn136VEcmV5rhke/gCNMSXblLqPVZXCr6319Wxe3um6Qq8xdgERyM/fCqK0TAH8P6c8Wji6S/GhXhAyXtaC2xTm5Iz1xrShpEjq/4cYoRvx65rVnDPvz2kPOFjR7MpGvo0C3maOqF48B7ob3pFN3Xng3PRzPbng9OUOzGfGlYxk7osHYLMHHWyMv7+gMxBWkuSS1LZIM5rDmF/WwW8dd/QA==" : "$E$D7uuTxnNuIsmG8fOtr2BVoYpSLglmj305jGuocIVALgC9k20u7s/FKvTmyK1GVbS3J5+HCKiHiey7Am9j4UeZPoxq5Z/kMggIufz3oAoectDZgcinR2l2zwgWnQoSFPAMruttzA8eGNt1SAUDWpW1FaoNLbyDoOYUsNP3M4zqT1DDrEmv0OpTXK1MOcgCp546Xn4iQCibiL55BOf6yhk0lLQ5uZE4jyZ0paOAz9bsGzI1JdYSCEmhjRAHOfV1z5RL4UVn0fDxRHn/GJ18AA9hyPDHxr2rlCjGQHTN0lGuHkOnriLNgN4uG85lanIWFvnDiez0tu9JxqUaDP05UQbEiy7mlYRVFpgygUEGSByOpQe9319W3C84yiZrPJ/uuvc8asWLqbiPTq/0qYlYKaf+tqdGz0jXuQyJ135txA9MZoe3oJ/LNBQyNzxJnq+o1uIMkjY0ZIqXHOvtMGcn8pTjtNk3bK4vZ/tZBCF8knsmVZesin/pZhSYyOUdJ6Qda6dpMRvmUAfycSw4NA6itmgBJLwB3p5kSchj5t5CVxYwmxxFNx59iYWnH3hbl/FrFzmPexIWUxz6PwR7KV7Entjjk/dYOCn7/y70w6a8deoo7s=");
                spVar.a("const float DP_CAP_STREAKS = ");
                int i7 = iArr3[0];
                StringBuilder sb = spVar.a;
                sb.append(i7);
                spVar.a(".0;\n");
                spVar.a("const float DP_CAP_LINES = ");
                sb.append(iArr3[1]);
                spVar.a(".0;\n");
                spVar.a("const float DP_CAP_DOTS = ");
                sb.append(iArr3[2]);
                spVar.a(".0;\n");
                spVar.a("$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(spVar);
                String str2 = z ? "$E$fS5JwhWhPV1+P3rZPgWanm51X+ux/nKlnOACEkZJHqvX3+6rMlXzmtz3NwsGOE5ryll7DSWfk1lXMeSS1EMaycXfd14slL+NkSHBMKGfkzZqKLjvQuAMgRi7s3MuFNUGIDD44yDViHrHoLkVSCKaXjj6ntOTJUTh8gKz73PzfK9VPeaH8EZ4d7o8tS3JN+hTZ5EN+DMXYpb0iYOzRae+5x0nY4Rh1lNJlMCG3GQ4/tDNMXZ9Eqm9oGP8AcgZwcZ3bV+K5ykbgt/VEOKb1SaWnDoLRKvX9rReB1yl5TyRW0r4offbXoyJv8wUQW13SiDWxTPFkCGveCqAoCTv3Cjsp4rf5tuq4JJ4EEAuBucPRD15SFTESyQiLrNbnNMqHG+rG8vNYePkosMcn9vsgKf2n9qQmSotbDOmlrQsWQNDeKgpaTw4AMNDFGJDmijk/iuy7fGl82mF78hnYXKTEsDHswmBYfc2RP7G+xqAhvZ2KoxpKGppFJqHDrPPSczSG4BSSAmw+8Tpv6J4DOgl1AWwyhh78Og6/Vpyt3+IgL7FgbJ922S2EjVBNw5eb7wltEYe0A1YAFFLvCgjv2qG+harx0ePPkJch/+LPTmlSHKOr9DqymQ4DL54jkOsmAu1ClG1gn3Zu9gzkrRhi5RMEUIWk0Yzcg+vJeXXN/H0eiq9zCddXewK+hjC+dF2CqHuvS5YpzJdtcmb0hYJP/uYs9aYSnIv7CSxhX3WuhlgY1ILJ4VIVHyQKFBVKQ37dD1RlBIfz0rdEkRRgS0WqtLmSGgUq2vs4bADWU2454RMNfk9FDerdWOxmCOkvfmaqBL3Y7gwtf2Z/FlPUjF0JlatbeChIeZQiLZmQ2n/1g9v9vKbZB2hirrQUVR9oR5ENNnaRtIvD0NRXx59Eqpuu7gM2b8kIggbyG1b6rgtaTKcgQHI286+r5kiZBoes8QdRdwjlXWqhHmRPBOcPaCRFhtTs17gsmrjhJJnjjBvWKkR5IB88rulk0+4cR1iTs45cszVCRyk8VC/B6J/s5npGOtaLQbk1ycofpd2//UxdlpuUAjsCRE/Q7HuFvRtmJ0LW7BBjg/en6sAfWgyQ4rvp8Kb9B2L3cDmfaUG1N0pWfJXpv/RfnoB0XPLfkkEknYqlcNtJ8arK9N7HVHCpT5bLz7J5pK/zQxUQDWwoPwEKJXDqqct6xeE0/UfG1vprNQ44ibb5lzrtgB10qljsOFUzMeKWrLZ62juBhLHdomcCpt25ZN8NHsqGuCzH0IolsndfYYIJO/2/YW3b+ipXrJuf2mgSxSendiI28pVraUCtDy+3VQHntg7cwCZZ8UwhXAd8yYkR0X48s+QJNi1L42TAGq6aYMk3A8rg6JgMdA/9D8yFGG3iknPiydLzm3b3bt32U7z3QbJymbLy5bjSpbhqSVNWf6OqvPk0wcVmP60hXqE8cBl/VcIMsBDyK6vmSQehFVFj9GZVhRzu3dFUW9nt77VkrLS81IR1I4ooLVmMh5ldYC13MNxf/arB/nXTqzmdCaCx9wbfTZN5oGMoHO0DuI1zWOsu46n0X5n2otT0tRhw3LmYH5bVIlG89U9tqoVoPhaVveWK+OtoambsqYI+T6o6tlzsjJN6cdfjkBoAXJxsRzwT7VTd9IkRS7hqdpc/f/8tusyndyGiJMt/GnEG5JZ/fDZp24WKgGjxdkTpaiIK+Euas0PDLET96f9guc51Yfe7Lv1NetehWl41zdjG7/p33Eq/6zKh5G9eZHVrOU7V5AALxtuXPUlFgmXum1806coRrnyiO/Bme/Fh1tBLwtrUD8KOlD5kLERdGClQsk5cgu/jJnMAtoY11OD4YZMGxaBxydoZ3sGxnRZugbvT9rK6s/9WQrhTQRZu6V+2KeuqPw2J6jJL/e2DDV4sIKY8SiAdp4RCfzLUlwyZ7m8STVLiJcG07jiOQiO+VLyabgf0ytNBXXGVP8azGUPUQRsvyqsAvAiuneC/iK5t3DkvWwMqAdCHodTP7HJeH859k/YbAZvpyYosemP1rugrs+/V70wQESwS1WNu4/wCvkvIhL7RmIpKhOVlM5BUwMjUZsAC5zBp1EzbGY0NGQT4iHshJ81R0v+txzVDQ3yIrVZD3VijhuvY7tx+tTn1AlaWUrf/PxFc9VZfplIV4ofreatBhydlOAJZudpFAEYuuILOeTzeIlTtYiQPK/2TcYhEBOPD7zkHhYNcit582HRyhCcO/rG75jCTov3KZQouXSOTGpSQ0EKXhCbw0fUDjbX+8SkAkOLFekQ6lcmS5iD/+qUDfHgvdr8j2FRx2Ig12CZMAI7KZMPy7ydBs2oI0kgdJ4fuA9x5LCZDxmxU/lhX0BgdVIXY0cX6/R0ysqbemB7HGUyHXU8QiUjdbGja5YM6egdx6X4Hg8e3C0YTvuLlF72XNcQ0J9FTSFCwd5VNcnFzQRNhZytKXteYaznzfAd61yiWyo2zY1BnEuqb1MBCA1aplJQP/dIVWwYX2uk5ln4tRfyKXe7GJUwWvBFPwhiw23wUfjysAiHXKvNpyCQIpe/LKA5cAVZx8v/FWqeuf1t3WAB/YQe4U8cws1FDbw6bwrpiX/da55ecx0oNbsYleSD+gza11BRK/7pcxMmjpOtOthh72s7uxIebkX+8ZGSAJfLIi8vMDroIurifHSwrXbpOXwEryzNMTO1h/JgVhT74ssW2/Qx5Hrx65CwY8dh0pbzacOKBm021T8uQ4dv3oMKIvhZ0Rn2IbZMVguqei3MOvRkGLxcNgdYvrSqgM0IuIwQYgASSusQn9adfrlHgAAwLr4UsOqepcAJvt48jGN4vNjTBRat+L+ZGHAckCsC47vs/v6/5iVjii/FY36WcOFr2EkZpJaG8sMGEUHvGGmI66clSF7rDBJ8+RDzX9CoAhLebnsX7k5zQhbO+RA8O6/R+ul91h/s7q35IXrqAeTuJRtJCI547N32UXNYBrCBoN9rV1wGA4IxvREVuetI+gn3pRGXwag9/TCT2hz5gfFVdgOOPfSHCxNeMQb7PFmKU0pOw/iFfVDbcdVnGKuSRNDW4t3aV28aRAtp2BUg1VrkDxsQUHTPGe5G4j9GSZgVg40ljJYxGegL2scO8HjtYO0LZD37I0EKLjrNdDBAZzw/9/D4wUeKvyhT5rOkdtkBe2VX+3ysXDSNktU1BH7j1t7As+KJ8q0UnvEd+f3EeNph6VCH6cAr222VkaNscEfFPuT2vH1rGDecYLDIuFKbamhSnlHXkbIXA7JkacGZ3yozm9in61dnAsFSuVjv2cXl0epYrye32RuMD+5ViWlRPlkbTf04i7hXFu/vba5lgbQGSorI++zfGbwe3Z3Qk7BocY3CLNI5fCuTft7IhUiLw1NSnfu82rODFAh+AAFA131cCLk2nzTt/theJYnrC8WaIaDAh+fLwXudXXaSkwtWsEN5CfUTIHc7yxgGNYOWXknNGYArxM8h1vI7eFoVpps+QAJUEVpjRMNkyXae/megUoaySFCYc4pUpo4se3rPGhewLg4I+cfluTUHtiKZtuMmgm38ICyF9uauyyk24b4HJl+YIiyzR7nHx5hj9ELwst+DaUgzmfV2IizBhQKdx5bWceNOf48bqxesp9V7QL042eP9ZUVNqJSb3VQ3G2aLzw908gUuD5rfWHrnZba6GT8gaCAhzaYg8h6jN069aXbk2RzFL4/WyPrf6lvJ5OTIcj7fUbA5LRM2hwBxyDEm7N0Li7E+NecCk63Fzu+CjiU3aHJ3zhP7Ehuu1e1Tlze4hzW8q9Uw3H4svL+kzCbRBrcHxvzpddXwedyYny5Wph3xuuSua4o5vh90IlMYjaGJnvBPACdg/EVdlq6XLGxe8K2SQSi6earcw8L+gHMTWTzU8jdRXHnCpsYmGxfTws3ux1V7cslu1qOyMEcgc8Ebto0V9cnUhFUbAMBa7t0NwMFp/C93Esyhk2TvVgwWb9ka9Wh3EbVn3SkIOFP0cm8LkPLMWnAWbvDNjOTYFZWGd7N3I1/p9c//rGjA3DTZInbVK4itrGT6UdJw5PMqwjkqIppz+sVCzTmNV2M45TV0OFFAWWxGU1m2VYirrmRE83SNwsacAtEz69xqo0hPWY32Nsk1cHiUw8xw2n39DNGSV172P1wPGjoFFBWTh987m4m3qyjxoWqrpgUcrbmYNyaDzZP5wgD5I5L4rX6XAXRMZfTQbMQj8BTETkxv98VuRTEbftEutQ44BYPiIzX3EbHaS3XatsRNsjlxBx6gdquqW9SFZJa9WbDSxN+DVYzWlGcYuZVUabBVOC54x7T6br3e2gaZTpmPzwxHJrKLsdRVwouL+rJ/KPL+crSQXsyAzIJ0lLCW1A/C7TghLyEai/8/ZWZ95O9F7RZXAtw5qrgCYmZLPNTNn+hOVhbIaS154laUSrluPHsB4pVGN+ub1hH+MYHlMmMbHlVp/ae8iig97JQ4QE9oe5MIJdyvyo96KZEmWfu6G+3zKsW7pLLVUstS0uAgZaZ/tbupfc12gI/4/PUNL6DKjtNpiM2onDuKojmZ0oMENcCTq6FPm6QawEVk5tYA5CtSbOdyPRQCbeu6pZZjEdBUM5663orai+WwjjqHIJVxNnRJjVZrjv9GJ3NvVogpXVjTITrCejjXNtVgPya6pGasNApDR69tqcKEtRxagV9k9gmCvDAgKenxoWg809npOO7rzlpA5bTNv3HLy7BmmW/8uSrFwnA9/mqlEmja1blB3IjxgXTys6c6pZsBxW/CuUikiarJ4qOXhBTp0PTkRIOuRgRMXZNARhY58+P5KPhza3tf8rTfVyiv1tcC460YbQIGD6fdh/6oYKJJbWRIlyLkOogQWT6wkRQcPz8rtA6PeeASQLu9gSz4BVmtgAuXvT4tgLD6BN7GU7/0fglCC833qukSFljIeYiLhGdnf1r10EtpfRWTvZNoctzT6llsz6iF1Ic8NhUwGBIu4CWMGGKXwOLtSFEBAJh9iIkR2+Kb/3r2HafhUJWtQwLvukQvx/8P8dtzMtqLSAC6chDy2iVF+LK9MDMUtb76x9pJYeHVXrzEDfEKtSzvXiesmyrvwkjCQOKcr42ZRT0Is4tVdr9lkZXrAQ942R/LNALRa0VHRjHwI4sH9Jp/Z8UAyYuRphfu9YcftWdGBwOo5/XGlbwTOPo3IduWc1LSW2vtdS6zBO5qQbvr8Dg/tiW8U8CyrAG2LPIbYrDwa2kYExt5ETOXCpG+2Ci3UpwQ5pTzPk8zCKCRBAntXuzZNk//iu8Q96Fhn4xRHY1XPJQ6YnHOfp1DYBCn3t8Q3G9Yn+ZXblbTN6kXsCsyfn9jgrgygsVbl/f+WanVbzocMkXttVjIZMqai3DCz65IoNRhktcTzMY6RRJm0OQxv0FPoIDvjQda2TSHpIiEn2LOz2xt2JWDutiCGZ9a+C6HM/AbtJfJss2wyYq1JAf42+lx7OKoJTEB/zN5QKZHLZDKVnYyi4nO4C2BSSkXCFHe9uWvex63NMO9WrZ7qoM3Car34oYBL7H9QIsG6G6WOqqKDNeDhKFUdbiQ4/Lg6z4bXZ89Sgb83ewc7moCqT1HFHWA62KeTW2lSKm4IDIKb/mf42vIIVT3sr+BCKjwnhLIw0aD6GvmA3RtQ8kUGVt7zii84m6e0WmfariKq2SY3Gm5cknY0Pwa5VJFDPI7wjstNhvoI9VSvGSu/0804TfCqU4LcE/8RRuSLsJ3zT9yL7Yws2MK80SEjW5AL6oBrh0+v7ttZt6Md3eImmciKCDZxjEQmOhaxZtpUpIL8902J+ap+qQLhkIDE9hm9CJijanKCKfL7cLmp3N0bWqgqf/zXWDcyzUkUSzh4BmHX1TYalaX+ZDJlRkkpICi24IAz7APO13/nWLKorsnMvDWNJ4XsTmqN5KEiMqxJr3T5SCD6P/xCuV5zwTvORf+rs7W1sSDSNWnj82Kml8YgLt7lA9b9p0Ro8JTJeHC7wHzGvRw1cVFsUzV4JPhMOpe49Lk1a0n49QybBv8z8Dqpa8s7OOg7m51fkB3FyJTzPUbwE8VX+sBgpb7HajvxovPMvpDbH9yQ3ND6CncFIEydPhynotg0id3xJ1QkFSIX/n027NvOt+JXvhANLX9XhCCUiiA4Gm2/SfVBMx6t4xhOO2+N3ZeV5K0OPQDquti9WB6ldIN1zYPZ/sG3Ffh2YDmFPMUauHjhgTvTeVD/XArH/3V+CxEEUhGaSsuimQpW8V0CHL1E8/ZD3JUalGQPe9lqvzSppfNTAyndBc+4O1cTOM59wpCndFKI6iRYnrrPXuLOF42CBSZ9tweP6xEjORCStEyrAIKb6ADTwUJ2b4zrMeuEHUE61RG3iKDEf3sUH2nPNxkwrN0xv+ahp3EHyECLYn+l2d1+Uptc912jluk3veNoyob1RcoWnjQRHLJiOfO7WUlgqTt3HbAaU7AodJZvmJXzN7SWuGtK+rFYihPsDNAaJOame6akOIX8flh5Pvylnh1CB0mma1TsJPfi9BMf5ZrJ0vWsyCYv386pJWFSOSSVjCRzqPdzxjqveS5EkwVDoBpMQVtisg2eCfStVNqWmin1UJfovzYCBfXDJaN8g0K/GFk1xZcEZ77BrZquFMxUIwD3gipWWwUbGaCUMJB2BSn9dAWch0jN15+eHP+joti3koNc/xLJgVfNeH0hrf0hEcHBkzP7ph0ENq4JY4KtkcZz5ctYDuNcM1AmPjOnBWPbUPVvfgdT6tMKHoUMyBu98h82J+prmy+XBtSkyCSFXXZnQxfOU/79MymXNTo77Zim0aNR5o6D8YbFOnrUUYLxnTSEUyD6gnH9mxMn9xTkHL619Zt" : "$E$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";
                io1 io1Var = sp.c;
                io1Var.getClass();
                String str3 = null;
                try {
                    str = io1Var.u(str2);
                } catch (Exception e) {
                    oi1.L("Encryption", "decrypt fallita: snippet GLSL cifrato non leggibile", e);
                    str = null;
                }
                if (str != null) {
                    str2 = str;
                }
                sb2.append(str2);
                axVar.f = kr1.m(35633, sb2.toString());
                StringBuilder sb3 = new StringBuilder("precision mediump float;\n");
                sb3.append(spVar);
                String str4 = z ? "$E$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" : "$E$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";
                io1 io1Var2 = sp.c;
                io1Var2.getClass();
                try {
                    str3 = io1Var2.u(str4);
                } catch (Exception e2) {
                    oi1.L("Encryption", "decrypt fallita: snippet GLSL cifrato non leggibile", e2);
                }
                if (str3 != null) {
                    str4 = str3;
                }
                sb3.append(str4);
                int m = kr1.m(35632, sb3.toString());
                axVar.g = m;
                int C = kr1.C(new String[]{"aDrop"}, axVar.f, m);
                axVar.e = C;
                axVar.h = GLES20.glGetAttribLocation(C, "aDrop");
                for (int i8 = 0; i8 < 6; i8++) {
                    axVar.b[i8] = GLES20.glGetUniformLocation(axVar.e, ax.u[i8]);
                }
                for (int i9 = 0; i9 < 6; i9++) {
                    axVar.c[i9] = GLES20.glGetUniformLocation(axVar.e, ax.v[i9]);
                }
                axVar.m = GLES20.glGetUniformLocation(axVar.e, "tintSubtract");
                GLES20.glGenBuffers(z ? 2 : 1, iArr2, 0);
                if (z) {
                    int i10 = iArr3[0];
                    int i11 = iArr3[1] + i10 + iArr3[2];
                    int i12 = i11 + i10;
                    int i13 = i12 * 64;
                    FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(i13).order(ByteOrder.nativeOrder()).asFloatBuffer();
                    ax.b(asFloatBuffer, 0, iArr3[0]);
                    ax.b(asFloatBuffer, 1, iArr3[1]);
                    ax.b(asFloatBuffer, 2, iArr3[2]);
                    ax.b(asFloatBuffer, 4, iArr3[0]);
                    asFloatBuffer.position(0);
                    int i14 = i12 * 6;
                    int i15 = i12 * 12;
                    ShortBuffer asShortBuffer = ByteBuffer.allocateDirect(i15).order(ByteOrder.nativeOrder()).asShortBuffer();
                    int i16 = 0;
                    while (i16 < i12) {
                        int i17 = i11;
                        int i18 = i16 * 4;
                        int i19 = i12;
                        ShortBuffer put = asShortBuffer.put((short) i18);
                        short s = (short) (i18 + 1);
                        int[] iArr4 = iArr2;
                        short s2 = (short) (i18 + 2);
                        put.put(s).put(s2);
                        asShortBuffer.put(s).put((short) (i18 + 3)).put(s2);
                        i16++;
                        i11 = i17;
                        i12 = i19;
                        iArr2 = iArr4;
                    }
                    iArr = iArr2;
                    asShortBuffer.position(0);
                    axVar.j = i14;
                    axVar.k = i11 * 6;
                    axVar.l = i10 * 6;
                    GLES20.glBindBuffer(34962, iArr[0]);
                    GLES20.glBufferData(34962, i13, asFloatBuffer, 35044);
                    GLES20.glBindBuffer(34963, iArr[1]);
                    GLES20.glBufferData(34963, i15, asShortBuffer, 35044);
                    GLES20.glBindBuffer(34963, 0);
                    i2 = 0;
                    i3 = 34962;
                } else {
                    iArr = iArr2;
                    int i20 = iArr3[0] + iArr3[1] + iArr3[2];
                    axVar.i = i20 * 6;
                    FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(i20 * 96).order(ByteOrder.nativeOrder()).asFloatBuffer();
                    for (int i21 = 0; i21 < iArr3.length; i21++) {
                        for (int i22 = 0; i22 < iArr3[i21]; i22++) {
                            for (int i23 = 0; i23 < 12; i23 += 2) {
                                FloatBuffer put2 = asFloatBuffer2.put(i22).put(i21);
                                float[] fArr = ax.t;
                                put2.put(fArr[i23]).put(fArr[i23 + 1]);
                            }
                        }
                    }
                    i2 = 0;
                    asFloatBuffer2.position(0);
                    i3 = 34962;
                    GLES20.glBindBuffer(34962, iArr[0]);
                    GLES20.glBufferData(34962, axVar.i * 16, asFloatBuffer2, 35044);
                }
                GLES20.glBindBuffer(i3, i2);
            } else {
                iArr = iArr2;
            }
            long currentTimeMillis = ((System.currentTimeMillis() - axVar.o) * 60) / 1000;
            long j2 = axVar.p;
            String[] strArr = fl1.e1;
            long j3 = j2 - currentTimeMillis;
            if (j3 >= 0 && j3 <= 4) {
                currentTimeMillis = j3 < 2 ? 1 + j2 : j2;
            }
            axVar.p = currentTimeMillis;
            axVar.q = currentTimeMillis & 1023;
            axVar.r = (currentTimeMillis >> 10) & 1023;
            axVar.a(g, f, i4, i5);
            if (i6 == 2) {
                GLES20.glBindBuffer(34963, iArr[1]);
                GLES20.glBlendFunc(1, 771);
                GLES20.glUniform1f(axVar.m, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                boolean z2 = !axVar.n && axVar.a[5] > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                i = 0;
                GLES20.glDrawElements(4, z2 ? axVar.j : axVar.k, 5123, 0);
                if (z2) {
                    axVar.c();
                }
                GLES20.glBindBuffer(34963, 0);
            } else {
                i = 0;
                GLES20.glBlendFunc(770, 771);
                GLES20.glDrawArrays(4, 0, axVar.i);
            }
            GLES20.glDisable(3042);
            GLES20.glDisableVertexAttribArray(axVar.h);
            GLES20.glBindBuffer(34962, i);
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        long j4 = this.B0;
        long j5 = currentTimeMillis2 - j4;
        this.C0 = j5;
        if (j5 > PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS) {
            this.B0 = j4 + PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
            this.C0 = j5 - PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
        }
        this.A0 = ((this.C0 + j) / 1000.0f) * 6.28318f * 0.55f;
    }
}
