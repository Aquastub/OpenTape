package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandlerKt;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ze1 extends b30 {
    public static final String[] Q0 = {"datamoshActive", "datamoshHeld", "datamoshReset", "datamoshDt", "datamoshFrame", "dvStep", "dvEpoch"};
    public float A0;
    public long B0;
    public long C0;
    public boolean D0;
    public volatile boolean E0;
    public volatile float F0;
    public volatile float G0;
    public volatile int H0;
    public long I0;
    public int J0;
    public float K0;
    public boolean L0;
    public long M0;
    public final long N0;
    public final y4 O0;
    public final int[] P0;
    public h21 X;
    public ze1 Y;
    public boolean Z;
    public boolean c0;
    public t00 e0;
    public final Context f0;
    public final sp g0;
    public final sp h0;
    public final HashSet i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public int[] m0;
    public float[] n0;
    public int[] o0;
    public boolean[] p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public final ArrayList z0;
    public float a0 = 0.03f;
    public float b0 = 0.03f;
    public String d0 = "gl_FragColor = vec4(color, 1.0);\n";

    public ze1(Context context, String str) {
        sp spVar = new sp();
        this.g0 = spVar;
        this.h0 = new sp();
        this.i0 = new HashSet();
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.z0 = new ArrayList();
        this.C0 = System.currentTimeMillis();
        this.D0 = false;
        this.E0 = false;
        this.F0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.G0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.H0 = 0;
        this.I0 = 0L;
        this.J0 = 0;
        this.K0 = 9500.0f;
        this.L0 = false;
        this.M0 = 0L;
        this.N0 = (long) (Math.random() * 1024.0d);
        this.P0 = new int[]{-2, -2, -2, -2, -2, -2, -2};
        this.f0 = context;
        this.O0 = new y4(str);
        spVar.a("vec2 uv = textureCoordinate.xy;\n");
        spVar.a("vec3 color;\n");
        this.B0 = System.currentTimeMillis();
    }

    public final void C() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        io1 io1Var = sp.c;
        io1Var.getClass();
        try {
            str = io1Var.u("$E$TA19tTuVO7uG996JAVPXIWSJ7fM6gLkwCIHUbTlRi1+mI6GetGG5e/3c3tPxGFu/ulI3EVhKLDLRVMvd7bZKyFvx0O5LDffA98z4P1US7q1WimIppxy+DLVA2HEbi6inOIONXFVhqwZMWoRk+Tpwg6b8GunkUF8xBC7InLffyTRSaBVVeEIhgHDe+U+LFAaQK1hINxUN5dzU69Z09wdciH/ou/bXJ58wdE31oqP7qzYaZGKQv2foso9eLsuJz8SKfOTsgGG1lv3gW8hucZ4iLE4B26T+fl0yBDKAPItMscmjLgxe1R1Fe6DVNFqudmrCVFLOTHc3I6ch/u2oB0K5DMDJKoQr3SpWyWg6w3X31h3jcqsHr9/ZZ9nKNfX5CdG5kErVn8R682PYcVYzeYlRWK+S3BUwbQ8Po5c9ikG+pi8QYyjTENyScID4P4y37/OgfFerLb3DJ6czcQUMX7j9yA==");
        } catch (Exception e) {
            oi1.L("Encryption", "decrypt fallita: snippet GLSL cifrato non leggibile", e);
            str = null;
        }
        sb2.append(str != null ? str : "$E$TA19tTuVO7uG996JAVPXIWSJ7fM6gLkwCIHUbTlRi1+mI6GetGG5e/3c3tPxGFu/ulI3EVhKLDLRVMvd7bZKyFvx0O5LDffA98z4P1US7q1WimIppxy+DLVA2HEbi6inOIONXFVhqwZMWoRk+Tpwg6b8GunkUF8xBC7InLffyTRSaBVVeEIhgHDe+U+LFAaQK1hINxUN5dzU69Z09wdciH/ou/bXJ58wdE31oqP7qzYaZGKQv2foso9eLsuJz8SKfOTsgGG1lv3gW8hucZ4iLE4B26T+fl0yBDKAPItMscmjLgxe1R1Fe6DVNFqudmrCVFLOTHc3I6ch/u2oB0K5DMDJKoQr3SpWyWg6w3X31h3jcqsHr9/ZZ9nKNfX5CdG5kErVn8R682PYcVYzeYlRWK+S3BUwbQ8Po5c9ikG+pi8QYyjTENyScID4P4y37/OgfFerLb3DJ6czcQUMX7j9yA==");
        sb2.append("#define DM_FIELD_RANGE (datamoshHeld > 0.5 ? 0.025 : 0.04)\n");
        io1 io1Var2 = sp.c;
        io1Var2.getClass();
        try {
            str2 = io1Var2.u("$E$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");
        } catch (Exception e2) {
            oi1.L("Encryption", "decrypt fallita: snippet GLSL cifrato non leggibile", e2);
            str2 = null;
        }
        sb2.append(str2 != null ? str2 : "$E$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");
        sb.append(sb2.toString());
        io1 io1Var3 = sp.c;
        io1Var3.getClass();
        try {
            str3 = io1Var3.u("$E$nFTqDOAeeF/O2/o3GtjVRUkCebITx1S9YyYNotrWKYg2u5dq0cEAHMTbAtWQV0cm1/acyYC9jUf67kAs4bn3z00DQ33tAB4FQ7QZU2COIWnSXSXbwTWofh0Cr2KPD5Ei8hHnjUUsdHTcqPiZc3jf3M9bdCVxLbsa2OH6izYSDaHpiumNGY02wqG/CPrkGaMv6kBtodnW/oBgRR4VRXMsJmHUZGf3z7CwJomTKyiB4ONaiZGZTbdBm1aeCPYouzKo14oJTOuGcSmaFsbLp+leQDWl9/WUKAbCXvknaAdcPWlsj9enOjpPSK36VdNz5BfLcW8mSPzkAp9JHSXFMVbbnYSUyT2hqcxRpVzgU+qMvRra91cakFm7o5IwFN6eTudE6wkOMzLx9g+vQ7efNWg7lvASVryppbSAh1Uyx4m8+bP141cYgX6pQCwBS+7vQhI8nyQz3jXHEE+cGlB9VdbZQrx3OrOJMHjiZpSlF9/vCNvLgfw6GF2rQd0ObSmZh3wQRM8j6gEIdl4zF+t7ckKHDfPghxq4sQorSxJqsW68QtgfL9BJDcSB+98EMeXtCxWpqFl7J1+evWfndA6AWQXzKaeiuTstgiTJRxpX1p0B836As5eWjyuSLEANYT4W+FKXxAJKp1WPu2DXCt8/1q257Z59UD9ae+3+i+HKa3aMOu76qan6CAJn0+fBi8mU6Hqh6MhbCDMVyqcvaQ98xA0vkp6Qm3bnEm+WmJYNm2NgRU1vO3LQjXYco0QsGH1tk/F2h1ulTk6kYsfSpphE4GpHuM6+HYDOHIwmA7f5Eth77ltaD6PPJ6Gyxndb3YSyA906ipbhXyCdqn9bSU9455/SZfbuuFRr+T27BdE5x0nJHMvMk2LMZ/kXZC2bao7YxdEhTBccofohRkcUOQ6e6lUHH5kw3yGLa6DMwtSqtdgoVpJwS31AcJlkW7sqASNxGn/OkyYpvbFHyLcs86TgJ3XvvY98B89cpx9+YUAWd0P5UhaMKB4PrpmxfS+r/FAQaWdxVWx7E/hFiWA+kgLUxpBdy0pwkZaphZj+3MramMJNtLwNWTIrYZ3S7hu3aoI3WIZJf4tU5CeI49EayWOVoW8wwOmJdSUEI4i2slBws93XWelZRKDzGwSM2OSVNn+nYr+DBbAfJb841byg3dzf73Kc/KwNMS3DF3X7U7if4xHEBkzi3XhzmcKH+Kx0RU4LI6fqaGeEltK+NCXLRlC8gBUyCShoksu8TxRLTBC1laK5SBXDhhGv9X59aJl6zNCmUGuoy7aJsMD27AIj72amNSau40ARZXoiM7BGH6eDGt0nN2srDYNuydB3POW4rl3kAEo0yAo89p4lTmSbRTXIfXqeydxSra8tZOOneryBOcdnk4yEhY/SXW0PcQck9hcX80Wn8srP0dtYtKo1GN3xK30t1pHchS6/nyXOwQxljYDQxzG8/ifQmiA5tlVcLfED3yMFqgpbof+O/OvLkNDP3jf7+GRFkMxCxyitU3u9fq1xUlpHo+fnGvKpKj1A+Z9Dk/P92HmgJ9lf3s1lgHKTJsDnXmBLpVmdPS53Un7vZk6Ccdbw6jJVAa20CEVcKdqxeEw5gqpSQGxzaPavLJlHvzEfQoMRPWy1NaiqxpeTdPaHdVaYr+mMa1BAWBHli4p9vTONeSBHQrwk0jaXrbhbKD8M2UXH/RSN0cGVKjkHSJMV29VTL9gpggGojFx0XXFyr3MseZmhaCWDYbhPv0Fu+DccEQe7Tap77rNkQMGu8mEWKTw=");
        } catch (Exception e3) {
            oi1.L("Encryption", "decrypt fallita: snippet GLSL cifrato non leggibile", e3);
            str3 = null;
        }
        sb.append(str3 != null ? str3 : "$E$nFTqDOAeeF/O2/o3GtjVRUkCebITx1S9YyYNotrWKYg2u5dq0cEAHMTbAtWQV0cm1/acyYC9jUf67kAs4bn3z00DQ33tAB4FQ7QZU2COIWnSXSXbwTWofh0Cr2KPD5Ei8hHnjUUsdHTcqPiZc3jf3M9bdCVxLbsa2OH6izYSDaHpiumNGY02wqG/CPrkGaMv6kBtodnW/oBgRR4VRXMsJmHUZGf3z7CwJomTKyiB4ONaiZGZTbdBm1aeCPYouzKo14oJTOuGcSmaFsbLp+leQDWl9/WUKAbCXvknaAdcPWlsj9enOjpPSK36VdNz5BfLcW8mSPzkAp9JHSXFMVbbnYSUyT2hqcxRpVzgU+qMvRra91cakFm7o5IwFN6eTudE6wkOMzLx9g+vQ7efNWg7lvASVryppbSAh1Uyx4m8+bP141cYgX6pQCwBS+7vQhI8nyQz3jXHEE+cGlB9VdbZQrx3OrOJMHjiZpSlF9/vCNvLgfw6GF2rQd0ObSmZh3wQRM8j6gEIdl4zF+t7ckKHDfPghxq4sQorSxJqsW68QtgfL9BJDcSB+98EMeXtCxWpqFl7J1+evWfndA6AWQXzKaeiuTstgiTJRxpX1p0B836As5eWjyuSLEANYT4W+FKXxAJKp1WPu2DXCt8/1q257Z59UD9ae+3+i+HKa3aMOu76qan6CAJn0+fBi8mU6Hqh6MhbCDMVyqcvaQ98xA0vkp6Qm3bnEm+WmJYNm2NgRU1vO3LQjXYco0QsGH1tk/F2h1ulTk6kYsfSpphE4GpHuM6+HYDOHIwmA7f5Eth77ltaD6PPJ6Gyxndb3YSyA906ipbhXyCdqn9bSU9455/SZfbuuFRr+T27BdE5x0nJHMvMk2LMZ/kXZC2bao7YxdEhTBccofohRkcUOQ6e6lUHH5kw3yGLa6DMwtSqtdgoVpJwS31AcJlkW7sqASNxGn/OkyYpvbFHyLcs86TgJ3XvvY98B89cpx9+YUAWd0P5UhaMKB4PrpmxfS+r/FAQaWdxVWx7E/hFiWA+kgLUxpBdy0pwkZaphZj+3MramMJNtLwNWTIrYZ3S7hu3aoI3WIZJf4tU5CeI49EayWOVoW8wwOmJdSUEI4i2slBws93XWelZRKDzGwSM2OSVNn+nYr+DBbAfJb841byg3dzf73Kc/KwNMS3DF3X7U7if4xHEBkzi3XhzmcKH+Kx0RU4LI6fqaGeEltK+NCXLRlC8gBUyCShoksu8TxRLTBC1laK5SBXDhhGv9X59aJl6zNCmUGuoy7aJsMD27AIj72amNSau40ARZXoiM7BGH6eDGt0nN2srDYNuydB3POW4rl3kAEo0yAo89p4lTmSbRTXIfXqeydxSra8tZOOneryBOcdnk4yEhY/SXW0PcQck9hcX80Wn8srP0dtYtKo1GN3xK30t1pHchS6/nyXOwQxljYDQxzG8/ifQmiA5tlVcLfED3yMFqgpbof+O/OvLkNDP3jf7+GRFkMxCxyitU3u9fq1xUlpHo+fnGvKpKj1A+Z9Dk/P92HmgJ9lf3s1lgHKTJsDnXmBLpVmdPS53Un7vZk6Ccdbw6jJVAa20CEVcKdqxeEw5gqpSQGxzaPavLJlHvzEfQoMRPWy1NaiqxpeTdPaHdVaYr+mMa1BAWBHli4p9vTONeSBHQrwk0jaXrbhbKD8M2UXH/RSN0cGVKjkHSJMV29VTL9gpggGojFx0XXFyr3MseZmhaCWDYbhPv0Fu+DccEQe7Tap77rNkQMGu8mEWKTw=");
        String sb3 = sb.toString();
        K("previousFrame");
        K("liveNow");
        K("snapA");
        K("snapB");
        G("datamoshActive");
        G("datamoshHeld");
        G("datamoshReset");
        G("datamoshDt");
        G("datamoshFrame");
        this.D0 = true;
        this.K0 = 4000.0f;
        F("dmEstimate", sb3);
        this.g0.a("$E$43iSHbfvAKnEk/jijkLdTVqmI1O4zIz4rNL5WyMY4QWU/X515oNxMjP8lzzYDyTzVFFC+DgQBSA+wOfFFabLuaoGm0QEpFJNvWU3CvumnxUuH6VUR/HZcoQ5DbeWJejxnPqQ20bLb/akLHyWfNJ7zsiZigfNoE54yG3k2yNvQSLlazX3Po0F0VxrNeK40PSPlPrO6I94uPvQMz9K4sEYZc7YfkHx4LvQeyrPJZgSlVZntObmJNso9w1uLFllmimZeTRfkxTS50PiBAv5gISHbxDslASCiIKKhipEynwB2tsAiwE6UdZsHBzBgRINcMXptMW2KLndkIlG+KAdfJI7yCykD8V/HmtcxaEuEWxpwYxrQalDdaHgImXDZ342WvoG/RJGjlbMcOEFotB/EEQfSQveRUICIqTH/wGhEkzMX3LEWujoA2J6loYFLRfD1wIXMJxXTvWKzBdnSmFA9ZpHEnnphqccim4ImY9y15uxKwgZd0l+M+jW1zMBDIBfT3DIVUI+bHL4ea6+99D3ZKuAq3u6Cv4jlYOfrMMlJHgZkOX/Ko7WsTRkZ0rCM04Lbl4kOdv5deOR/dvHrM4UF7YaJmndZF/lmbJYPmrysAzHjhNJ3mwXAMGjgEbziyGCWPx41ihRPxUkjMcqAQb6Y0uUKa87dLFwKTGw3zQ+Palt8/nDWmRAZAr5Kcnc+A6cVvl2O8d2vn5peohNdiLTwEcIvyq4eNcOHQW6cK/XPR1Kec1wbMJZ6NOy2veTF7lRFpKtVcHumwe3ogj/mD1R0NFLeJKPL3nGqn3wthYGYaQW5yfVZxniYKzKhvBx/YPHm1EGW3xdQDFzPIDxdnNfE27TtzhjsvF7eN+aVrzVuTTCPgSft1hD7ZViRUeva2q/nfCfXx75Crq8+3XPoAz+9hJlNbXOPnSxPY4Lv0hYWdkbDPt7bXsrRamTH6FjUplyTNAuxGRDmCh9KRMMIa100Qw7R1bZF1L6or6lHfJK4RpK8P2AJVo1zH3V8XgpoUGjemAVmGUptprVoiV4KYba3t5Ge+yOyBJu8ytuskj4bqe0OBBUyq2zccCoAcIIfWyNWv2eHuGy7AzkedT2V9KmFxzgijKCFDsVkEl5tVX5CktcyhIFFArIUOoQzlJF2ypwOHikVBV3S40kiHUPtJgeGLQo++5c3BkfcCvzVqot77YgELr/Nb9hxmj2UUez8QyzgalIGuYmidZ6v5xDX6Ut/GTH1xiF9BoAT43TBfht6TIhOsBTDXPL/f6oR/Uud239PclMvkxYenyCVN9MYVV/Q8BCYplN2MUAC6Tw3wAd+csCL1FZJ/gFkjVy1OitOVbA5tmoEj969E9T88K9gjEL34he5VSl5i8uoV0+av0F62yx05kote2NUgAjwNWaBcBdY8dpn1mzAarz773Fh2TlXoLs+5NYgxymlzsyBv6ZtR4T1T8T1Pvpo48a5xdL6Lu6cxJvwtLQY/kWrK/4UDw4O4iAOCdfKnAkZGcLnyVXlPMFUQzu9lb5ePFfD3QbFToCrZRTHO/YhKRsmW9Il+XIYgnqxSCZ2Jhvr/8nNmVuNyblMepUpcJtHagPKEXY1KIIFz/bWOdehyVDdIxPsAmRD5ROTxZP5QW02/IUJk6CH/ffZkEO+6yjJziMvfvqmPiaAiFZm+u2n8DgQUV2N27crVhUL61d3F2dtFWQQTd65r1CQgYiH6vPhbWN9IY3Tw8j0Hl8FE5FJXmHEGwzZdbLiu88UA==");
        ze1 ze1Var = new ze1(this.f0, null);
        ze1Var.Z = true;
        ze1Var.K("previousField");
        ze1Var.K("camNow");
        ze1Var.K("snapA");
        ze1Var.K("snapB");
        ze1Var.G("datamoshActive");
        ze1Var.G("datamoshHeld");
        ze1Var.G("datamoshReset");
        ze1Var.G("datamoshDt");
        ze1Var.D0 = true;
        ze1Var.F("dmEstimate", sb3);
        ze1Var.g0.a("$E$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");
        ze1Var.H();
        this.Y = ze1Var;
    }

    public final void D() {
        K("previousFrame");
        K("liveNow");
        F("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        F("dv", "$E$7dcRXN9MorChOkMRJyu2+LfmdQism1v16uS9Wahq0wn2KUK1wm5hsW95dTy0vkZUYnFKWclSAQfdsegndEUkRq8J55uCPWysc7kIJ5yJ11nTjazJcJi5OSJEMtXuAJc+Tj/xV4AtsBdIseLPON0BLBpsbgJdJ+Cg+hTat4uwxXKuAOwhFKTRkjL8sjKWJ1dqIHJrJ2pY8uNNsgpOzK6g9s8yP4Fb69CsHYF+Ad1Dxi2R5Jg8UWRSrD2wiLyTHz+LjDBfV5w6RXl9R7OTklCNFUBL3Kzn49TBHZL1Mf8gSjg2Yi/JBuHz56jeD3eas0DtkoOsaWXIT0rrqUhb7D6x6pUH71bOYq+UBTBdUCRnxOAtUPlL7TDzoicyC0H8iaaJr7mhozVn6nZPzSW8XN/Do6fg/2+9RSLiv9SagHkOy5tfSPaho/6GxuvZfyei+0toy9gEEeYhFkzwErB8QtDDHq/E7C/hIN1eDUSq6JbW4Zj6oHFct84Tij3CMwCMKFrLE0tdtw4K7ywNDTAIxgvAnDuir3VBhpOEWx7R+Wf4bMnGgPTE3HaVCEPm/RvpsAHNglrM/9HPEzksL3tBQSR1zYTmojrp3KHKXac7dk3JIcXPlL7ul0fUnIPb8W+q4yMM");
        F("dv_decode", "$E$CCDOOvfE4g7RMoJZDN6LTDPiNdhugCi9nopLjsxdgH/rOBpet3fgEJKGGiwjJM/zLrdZ3g8dBbB2Zjn6WZFxju2g4JOv+0tmAN+2i4njFje6ypM+yFpgWm+k/dc5aWZNj/INC+rmzy/wPyG6K4nUUC26Mjs2MNCHY6OFapOuKpT6bo1ePhjXR9U6YmjAZX6OuHHAIQ/wvgfQaKLH14BSC9azjDfisJlK5h6HsAn6iSAoS1OxOWTbcUMcfWYalZRiOgw32UdCVQVDvgwREPdz9CV7pKAEQE50Q+7QQHvVd7JcdMAKjvMFXSGXPrDBHPI4D6K2gsLJVwejyvPWzdCQHjLiRP4V0Q+tebZv2fUDIy6grKmBeXLvRunyrv/8Olf+cEK7qNQfwg0JAB4Ef/Y/Q+IzRoj1KppfX13DqxAO0jnTptJfkT3FlxC5+w193xMrkAMTuKhij0edXOag/ATBaA==");
        this.g0.a("$E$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");
    }

    public final void E() {
        this.Z = true;
        this.a0 = 0.027777778f;
        this.b0 = 0.027777778f;
        this.c0 = true;
        this.L0 = true;
        G("dvBlocks");
        G("dvFreeze");
        G("dvBlue");
        G("dvStep");
        G("dvEpoch");
        F("grain_qpr", "$E$nKd4rE6Pusq2oAQsJnkACpTM01ezaF+Hn7ugEIkpCMOP1tAkLNEV6rLilZBTmWAWQ1O4mi6dm1n26nI1oFWT4C+SRjLJDRZfWVQDgnBl//OBKf+T19hIs9DmxZJ3h9YsrVs54P00/OZoszO5K7aQI+9uoayTI8qINYKXi63vDI9+CcbLhItWf3wuJb+AXPU9h1EetJxo7IMB/uYKh2C3kdDg1a+bSdzfEr0M1PJOmHdWuRoX4JSRNN63YN6hPVuAvtl3uzZ4HCa+DvEZyn9f4Ua0C+S2oPEt+K28lTl31UhPEU4+HXwGWZo0PWutxYKf6gXKLfZ4t8TXWNN3xZo079fuY/ovy/CsuAhY32/MUIYezPt7Z+tw5MmdrOHi9JXEb++iQ+QsBZBThMXH6Mz8YexBpnXyA3c7D7FwMZim8DdXMse3D46cpstNPssnFPiQ");
        F("dv", "$E$7dcRXN9MorChOkMRJyu2+LfmdQism1v16uS9Wahq0wn2KUK1wm5hsW95dTy0vkZUYnFKWclSAQfdsegndEUkRq8J55uCPWysc7kIJ5yJ11nTjazJcJi5OSJEMtXuAJc+Tj/xV4AtsBdIseLPON0BLBpsbgJdJ+Cg+hTat4uwxXKuAOwhFKTRkjL8sjKWJ1dqIHJrJ2pY8uNNsgpOzK6g9s8yP4Fb69CsHYF+Ad1Dxi2R5Jg8UWRSrD2wiLyTHz+LjDBfV5w6RXl9R7OTklCNFUBL3Kzn49TBHZL1Mf8gSjg2Yi/JBuHz56jeD3eas0DtkoOsaWXIT0rrqUhb7D6x6pUH71bOYq+UBTBdUCRnxOAtUPlL7TDzoicyC0H8iaaJr7mhozVn6nZPzSW8XN/Do6fg/2+9RSLiv9SagHkOy5tfSPaho/6GxuvZfyei+0toy9gEEeYhFkzwErB8QtDDHq/E7C/hIN1eDUSq6JbW4Zj6oHFct84Tij3CMwCMKFrLE0tdtw4K7ywNDTAIxgvAnDuir3VBhpOEWx7R+Wf4bMnGgPTE3HaVCEPm/RvpsAHNglrM/9HPEzksL3tBQSR1zYTmojrp3KHKXac7dk3JIcXPlL7ul0fUnIPb8W+q4yMM");
        F("dv_field", "$E$2sCco+xIOTvx/tB2+YCPAFvNA4DesknrrWSEg5SXdBa2vl5KYXsglk20jW3w7kxs2Clq2Rcm0N60rhb9UKqaGlIzlNa3SWjb3PKRIA1dAspNKVAWX5ZNrhV2iXHS7xaJBVW3MJhRM1XXnc/nReZGdpZNJ2Yh1nEGk+UhlXoVVEpxOAoaXT6VcTEO1I9GV5EkYKMjURnSB/uy1oW4qfaMhpiDkdL57LPeVDBaej5nzyfi9fwHYLvdUf8d4XETlYmbira66wPr4oE9Piqh7kiwQFfRsjhcXt/xaYGVyrGflH3SvGLNSTi1AlDp5gDCMoRnbXr3UlPQ7nX0wUGOZzrNjy9fbAZb6RRy5DyPlb5gShD1aye15yigLzpnxTXdTVzk037QC6HGjMEMTbFjQTfBYhC8TAbhFSXn4TTLGPdXoEnrNm5NsZg0qb0zAP+k8z4bobE7yoAtrjZ7QuztMCTJzOotRrMxnoI2m4dW/k/RjDMZ2VJMZYp4M+upOecK6RwpKKPHaCD4cQVitN1LCvPoB/lUnEFXvWaUw53Zd4r20W7BQBQMFy/ntYZ6F/hUSRdMcfE//xpXPsa/T2HCMKfITAVht/WqO0wh3nTTH7UXw9E=");
        this.g0.a("$E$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");
        this.d0 = "gl_FragColor = dvOut * (1.0 / 255.0);\n";
    }

    public final void F(String str, String str2) {
        if (this.i0.add(str)) {
            this.h0.a(str2);
        }
    }

    public final void G(String str) {
        ArrayList arrayList = this.j0;
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
        this.k0.add(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        this.l0.add("float");
    }

    public final void H() {
        String str = this.d0;
        sp spVar = this.g0;
        spVar.a(str);
        StringBuilder sb = new StringBuilder("precision mediump float;\nprecision mediump int;\nuniform sampler2D inputImageTexture;\n");
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.z0;
            if (i2 >= arrayList.size()) {
                break;
            }
            sb.append("uniform sampler2D ");
            sb.append(((ye1) arrayList.get(i2)).a);
            sb.append(";\n");
            i2++;
        }
        sb.append("uniform mediump float iTime;\nuniform mediump float width;\nuniform mediump float height;\nuniform mediump float fboWidth;\nuniform mediump float fboHeight;\n#define fboResolution vec2(fboWidth,fboHeight)\nuniform mediump float fieldWidth;\nuniform mediump float fieldHeight;\n#define fieldResolution vec2(fieldWidth,fieldHeight)\nuniform mediump float shortToUvX;\nuniform mediump float shortToUvY;\n");
        while (true) {
            ArrayList arrayList2 = this.j0;
            if (i >= arrayList2.size()) {
                sb.append("varying mediump vec2 textureCoordinate;\n#define PI 3.14159265\n");
                sb.append(this.h0);
                sb.append("void main() {\n");
                sb.append(spVar);
                sb.append("}\n");
                this.q = sb.toString();
                return;
            }
            sb.append("uniform mediump ");
            sb.append((String) this.l0.get(i));
            sb.append(" ");
            sb.append((String) arrayList2.get(i));
            sb.append(";\n");
            i++;
        }
    }

    public final void I() {
        this.G0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.E0 = true;
        this.F0 = 1.0f;
        this.H0 = 1;
        L(true);
        ze1 ze1Var = this.Y;
        if (ze1Var != null) {
            ze1Var.I();
        }
    }

    public final void J() {
        this.E0 = false;
        this.H0 = 1;
        L(false);
        ze1 ze1Var = this.Y;
        if (ze1Var != null) {
            ze1Var.J();
        }
    }

    public final ye1 K(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.z0;
            if (i >= arrayList.size()) {
                ye1 ye1Var = new ye1(str);
                arrayList.add(ye1Var);
                return ye1Var;
            }
            if (((ye1) arrayList.get(i)).a.equals(str)) {
                return (ye1) arrayList.get(i);
            }
            i++;
        }
    }

    public final void L(boolean z) {
        t00 t00Var;
        for (int i = 0; i < this.z0.size(); i++) {
            ye1 ye1Var = (ye1) this.z0.get(i);
            if ("snapA".equals(ye1Var.a) && (t00Var = ye1Var.b) != null) {
                t00Var.V = z;
                return;
            }
        }
    }

    public final Set M() {
        HashSet hashSet = new HashSet(Collections.unmodifiableSet(((LinkedHashMap) this.O0.q).keySet()));
        ze1 ze1Var = this.Y;
        if (ze1Var != null) {
            hashSet.addAll(ze1Var.M());
        }
        return hashSet;
    }

    public final List N() {
        ArrayList arrayList = new ArrayList(this.O0.o());
        ze1 ze1Var = this.Y;
        if (ze1Var != null) {
            arrayList.addAll(ze1Var.N());
        }
        return arrayList;
    }

    public final String O(String str) {
        ze1 ze1Var;
        String str2 = (String) ((LinkedHashMap) this.O0.s).get(str);
        return (str2 != null || (ze1Var = this.Y) == null) ? str2 : ze1Var.O(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(String str, t00 t00Var, int i) {
        ye1 K = K(str);
        K.b = t00Var;
        if (("snapA".equals(str) || "liveNow".equals(str)) && t00Var != 0) {
            this.e0 = t00Var;
        }
        int max = Math.max(0, i);
        K.c = max;
        if (t00Var != 0) {
            this = t00Var;
        }
        this.r(max);
    }

    public final void Q(int i, float f) {
        float[] fArr;
        int[] iArr = this.P0;
        int i2 = iArr[i];
        if (i2 == -2) {
            i2 = this.j0.indexOf(Q0[i]);
            iArr[i] = i2;
        }
        if (i2 < 0 || (fArr = this.n0) == null || i2 >= fArr.length) {
            return;
        }
        fArr[i2] = f;
    }

    public final void R(h21 h21Var) {
        this.X = h21Var;
        ze1 ze1Var = this.Y;
        if (ze1Var != null) {
            ze1Var.R(h21Var);
        }
    }

    public final void S(String str, float f) {
        ze1 ze1Var = this.Y;
        if (ze1Var != null) {
            ze1Var.S(str, f);
        }
        synchronized (this.k0) {
            try {
                int indexOf = this.j0.indexOf(str);
                if (indexOf >= 0 && indexOf < this.k0.size()) {
                    this.k0.set(indexOf, Float.valueOf(f));
                    float[] fArr = this.n0;
                    if (fArr != null && indexOf < fArr.length) {
                        fArr[indexOf] = f;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g90
    public final void b() {
        super.b();
        GLES20.glUniform1f(this.q0, this.X != null ? r1.g() : this.B);
        GLES20.glUniform1f(this.r0, this.X != null ? r1.f() : this.C);
        GLES20.glUniform1f(this.s0, this.B);
        GLES20.glUniform1f(this.t0, this.C);
        GLES20.glUniform1f(this.u0, this.Y != null ? r1.B : this.B);
        GLES20.glUniform1f(this.v0, this.Y != null ? r1.C : this.C);
        int i = this.w0;
        h21 h21Var = this.X;
        GLES20.glUniform1f(i, j20.o(h21Var != null ? h21Var.g() : this.B, this.X != null ? r2.f() : this.C));
        int i2 = this.x0;
        h21 h21Var2 = this.X;
        GLES20.glUniform1f(i2, j20.p(h21Var2 != null ? h21Var2.g() : this.B, this.X != null ? r2.f() : this.C));
        GLES20.glUniform1f(this.y0, this.A0);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.z0;
            if (i4 >= arrayList.size()) {
                break;
            }
            ye1 ye1Var = (ye1) arrayList.get(i4);
            if (ye1Var.d >= 0) {
                t00 t00Var = ye1Var.b;
                if (t00Var == null) {
                    t00Var = this;
                }
                int t = t00Var.t(ye1Var.c);
                GLES20.glActiveTexture(33985 + i4);
                GLES20.glBindTexture(3553, t);
                GLES20.glUniform1i(ye1Var.d, i4 + 1);
            }
            i4++;
        }
        if (this.m0 == null) {
            return;
        }
        while (true) {
            int[] iArr = this.m0;
            if (i3 >= iArr.length) {
                return;
            }
            if (this.p0[i3]) {
                GLES20.glUniform1i(iArr[i3], this.o0[i3]);
            } else {
                GLES20.glUniform1f(iArr[i3], this.n0[i3]);
            }
            i3++;
        }
    }

    @Override // defpackage.t00, defpackage.g90
    public final void d() {
        L(false);
        super.d();
    }

    @Override // defpackage.g90
    public final void g() {
        super.g();
        this.q0 = GLES20.glGetUniformLocation(this.u, "width");
        this.r0 = GLES20.glGetUniformLocation(this.u, "height");
        this.s0 = GLES20.glGetUniformLocation(this.u, "fboWidth");
        this.t0 = GLES20.glGetUniformLocation(this.u, "fboHeight");
        this.u0 = GLES20.glGetUniformLocation(this.u, "fieldWidth");
        this.v0 = GLES20.glGetUniformLocation(this.u, "fieldHeight");
        this.w0 = GLES20.glGetUniformLocation(this.u, "shortToUvX");
        this.x0 = GLES20.glGetUniformLocation(this.u, "shortToUvY");
        this.y0 = GLES20.glGetUniformLocation(this.u, "iTime");
        for (int i = 0; i < this.z0.size(); i++) {
            ((ye1) this.z0.get(i)).d = GLES20.glGetUniformLocation(this.u, ((ye1) this.z0.get(i)).a);
        }
        int size = this.j0.size();
        synchronized (this.k0) {
            try {
                this.m0 = new int[size];
                this.n0 = new float[size];
                this.o0 = new int[size];
                this.p0 = new boolean[size];
                for (int i2 = 0; i2 < size; i2++) {
                    this.m0[i2] = GLES20.glGetUniformLocation(this.u, (String) this.j0.get(i2));
                    this.p0[i2] = "int".equals(this.l0.get(i2));
                    if (this.p0[i2]) {
                        this.o0[i2] = ((Integer) this.k0.get(i2)).intValue();
                    } else {
                        this.n0[i2] = ((Float) this.k0.get(i2)).floatValue();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g90
    public final void k(int i, t00 t00Var) {
        t00 t00Var2;
        int i2;
        if (this.Z) {
            float g = this.X != null ? r0.g() : 0.0f;
            float f = this.X != null ? r2.f() : 0.0f;
            if (g > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                int max = Math.max(2, Math.round(1.0f / (j20.o(g, f) * this.a0)));
                int max2 = Math.max(2, Math.round(1.0f / (j20.p(g, f) * this.b0)));
                if (this.B != max || this.C != max2) {
                    m(max, max2);
                }
            }
        } else if (this.Y != null && (t00Var2 = this.e0) != null && (i2 = t00Var2.B) > 0 && (this.B != i2 || this.C != t00Var2.C)) {
            m(i2, t00Var2.C);
        }
        super.k(i, t00Var);
    }

    @Override // defpackage.t00
    public final boolean w() {
        return this.c0;
    }

    @Override // defpackage.t00
    public final boolean x() {
        return this.c0;
    }

    @Override // defpackage.t00
    public final void y() {
        float f;
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.B0;
        long j2 = currentTimeMillis - j;
        this.C0 = j2;
        if (j2 > PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS) {
            this.B0 = j + PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
            this.C0 = j2 - PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
        }
        this.A0 = ((this.C0 + 1000) / 1000.0f) * 6.28318f * 0.55f;
        if (this.D0) {
            long currentTimeMillis2 = System.currentTimeMillis();
            long j3 = this.I0;
            float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float min = j3 == 0 ? 0.0f : Math.min(100.0f, currentTimeMillis2 - j3);
            this.I0 = currentTimeMillis2;
            if (this.F0 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !this.E0) {
                this.G0 = (min / this.K0) + this.G0;
                if (this.G0 >= 1.0f) {
                    this.G0 = 1.0f;
                    this.F0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
            }
            L(this.E0);
            if (this.H0 > 0) {
                this.H0--;
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            Q(0, this.F0);
            if (this.E0) {
                f2 = 1.0f;
            }
            Q(1, f2);
            Q(2, f);
            Q(3, min / 1000.0f);
            int i = (this.J0 + 1) & 63;
            this.J0 = i;
            Q(4, i);
        }
        if (this.L0) {
            long currentTimeMillis3 = System.currentTimeMillis();
            if (this.M0 == 0) {
                this.M0 = currentTimeMillis3;
            }
            long j4 = ((currentTimeMillis3 - this.M0) * 5994) / 100000;
            Q(5, j4 & 1023);
            Q(6, ((j4 >> 10) + this.N0) & 1023);
        }
        super.y();
    }
}
