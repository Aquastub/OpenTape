package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class j20 {
    public static final String[] a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;
    public static final LinkedHashMap e;
    public static final int f;
    public static final String[] g;

    static {
        f20 f20Var = new f20("boostr", "R-Tape");
        String[] strArr = iv0.H0;
        f20Var.j(strArr);
        f20Var.d(2);
        f20Var.e(new t0(27));
        f20Var.n(new t0(29));
        f20Var.a("trackingLineCount", 1.0f, 4.97f);
        f20Var.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var.b("boostLevel", 5.0f, 30.0f);
        f20Var.a("verticalJitterAmount", 1.0f, 20.0f);
        f20Var.a("saturationMin", 1.0f, -1.0f);
        f20Var.a("saturationMax", 0.6f, 13.6f);
        f20Var.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var.a("peakAmount", 1.0f, 10.0f);
        f20Var.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var2 = new f20("boostg", "G-Tape");
        f20Var2.j(strArr);
        f20Var2.d(2);
        f20Var2.e(new z10(11));
        f20Var2.n(new z10(23));
        f20Var2.a("trackingLineCount", 1.0f, 4.97f);
        f20Var2.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var2.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var2.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var2.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var2.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var2.b("boostLevel", 5.0f, 30.0f);
        f20Var2.a("verticalJitterAmount", 1.0f, 20.0f);
        f20Var2.a("saturationMin", 1.0f, -1.0f);
        f20Var2.a("saturationMax", 0.6f, 13.6f);
        f20Var2.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var2.a("peakAmount", 1.0f, 10.0f);
        f20Var2.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var2.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var2.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var3 = new f20("boostb", "B-Tape");
        f20Var3.j(strArr);
        f20Var3.d(2);
        f20Var3.e(new a20(4));
        f20Var3.n(new a20(16));
        f20Var3.a("trackingLineCount", 1.0f, 4.97f);
        f20Var3.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var3.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var3.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var3.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var3.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var3.b("boostLevel", 5.0f, 30.0f);
        f20Var3.a("verticalJitterAmount", 1.0f, 20.0f);
        f20Var3.a("saturationMin", 1.0f, -1.0f);
        f20Var3.a("saturationMax", 0.6f, 13.6f);
        f20Var3.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var3.a("peakAmount", 1.0f, 10.0f);
        f20Var3.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var3.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var3.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var4 = new f20("freevhs", "Free VHS");
        f20Var4.j(strArr);
        f20Var4.d(2);
        f20Var4.f();
        f20Var4.e(new a20(27));
        f20Var4.n(new a20(28));
        f20Var4.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var4.b("wobbleAmp", 0.002f, 0.005f);
        f20Var4.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var4.b("saturationMin", 1.1f, 0.4f);
        f20Var4.b("saturationMax", 1.15f, 0.9f);
        f20Var4.a("peakAmount", 1.0f, 10.0f);
        f20Var4.b("chromaBleed", 0.011111f, 0.026f);
        f20Var4.b("chromaDelay", 0.008389f, 0.0075f);
        f20Var4.b("chromaTaps", 5.0f, 9.0f);
        f20Var4.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var4.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var4.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var4.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var4.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var4.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var4.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var4.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var4.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var4.c("chromaPhaseAmount", 1.0f, 2.0f);
        f20Var4.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var4.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var4.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var4.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var4.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var5 = new f20("vhs", "True VHS");
        f20Var5.j(strArr);
        f20Var5.i("vhs1");
        f20Var5.d(2);
        f20Var5.k();
        f20Var5.e(new a20(29));
        f20Var5.n(new b20(0));
        f20Var5.a("trackingLineCount", 1.0f, 4.97f);
        f20Var5.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var5.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var5.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var5.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var5.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var5.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var5.b("wobbleAmp", 0.002f, 0.005f);
        f20Var5.b("wobbleAmount", 0.1f, 0.3f);
        f20Var5.a("tbeAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.6f);
        f20Var5.b("saturationMin", 1.1f, 0.4f);
        f20Var5.b("saturationMax", 1.15f, 2.9f);
        f20Var5.a("peakAmount", 1.0f, 10.0f);
        f20Var5.b("chromaBleed", 0.01167f, 0.043333f);
        f20Var5.b("chromaDelay", 5.56E-4f, 0.02333f);
        f20Var5.b("chromaTaps", 4.0f, 12.0f);
        f20Var5.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var5.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var5.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var5.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var5.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var5.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var5.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var5.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var5.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var5.c("chromaPhaseAmount", 1.0f, 2.0f);
        f20Var5.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var5.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var5.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var5.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var5.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var6 = new f20("broke", "Chewed");
        f20Var6.j(strArr);
        f20Var6.d(2);
        f20Var6.k();
        f20Var6.e(new z10(8));
        f20Var6.n(new z10(19));
        f20Var6.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var6.b("wobbleAmp", 0.002f, 0.005f);
        f20Var6.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var6.b("saturationMin", 1.1f, 0.4f);
        f20Var6.b("saturationMax", 1.15f, 0.9f);
        f20Var6.a("peakAmount", 1.0f, 10.0f);
        f20Var6.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var6.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var6.b("chromaTaps", 6.0f, 12.0f);
        f20Var6.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var6.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var6.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var6.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var6.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var6.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var6.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var6.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var6.b("trackAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var6.a("trkSlipAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var6.a("trkSlipPx", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 160.0f);
        f20Var6.b("trkHeightMin", 4.0f, 14.0f);
        f20Var6.b("trkHeightMax", 20.0f, 43.0f);
        f20Var6.b("trkCount", 3.0f, 3.0f);
        f20Var6.b("trkModAmp", 0.3f, 1.0f);
        f20Var6.b("trkSparkle", 6.0f, 6.0f);
        f20Var6.b("trkDriftMin", 0.1f, 0.1f);
        f20Var6.b("trkDriftMax", 1.5f, 1.5f);
        f20Var6.b("trkBreathMin", 1.0f, 1.0f);
        f20Var6.b("trkBreathMax", 2.9f, 2.9f);
        f20Var6.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var6.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var6.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var6.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var6.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var6.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var6.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var7 = new f20("vision", "Vision");
        f20Var7.j(strArr);
        f20Var7.i("vhs8");
        f20Var7.d(2);
        f20Var7.e(new a20(0));
        f20Var7.n(new a20(11));
        f20Var7.b("PARTICLE_COUNT", 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var7.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var7.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 40.0f);
        f20Var7.b("LINE_ZONE", 0.1f, 1.0f);
        f20Var7.b("BOTTOM_FOCUS", 0.9f, 0.35f);
        f20Var7.a("verticalJitterAmount", 1.0f, 5.0f);
        f20Var7.a("wobbleAmp", 0.002f, 0.005f);
        f20Var7.a("saturationMin", 0.8f, 3.0f);
        f20Var7.a("saturationMax", 1.0f, 4.0f);
        f20Var7.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var7.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var7.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var7.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var7.c("chromaPhaseAmount", 1.0f, 2.0f);
        f20 f20Var8 = new f20("sharpvision", "Vision+");
        f20Var8.j(strArr);
        f20Var8.i("vhs9");
        f20Var8.d(2);
        f20Var8.k();
        f20Var8.e(new a20(22));
        f20Var8.n(new b20(1));
        f20Var8.b("PARTICLE_COUNT", 1.0f, 40.0f);
        f20Var8.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f);
        f20Var8.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var8.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var8.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20Var8.a("verticalJitterAmount", 1.0f, 40.0f);
        f20Var8.a("wobbleAmp", 0.002f, 0.1f);
        f20Var8.a("sharpnessAmount", 7.0f, 20.0f);
        f20Var8.a("saturationMin", 0.8f, 1.1f);
        f20Var8.a("saturationMax", 1.0f, 10.0f);
        f20Var8.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var8.a("peakAmount", 1.0f, 10.0f);
        f20Var8.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var8.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var8.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var8.c("chromaPhaseAmount", 1.0f, 2.0f);
        f20 f20Var9 = new f20("nightvision_a", "Night Vision");
        f20Var9.j(strArr);
        f20Var9.i("vhs2");
        f20Var9.d(2);
        f20Var9.e(new b20(2));
        f20Var9.n(new b20(3));
        f20Var9.b("PARTICLE_COUNT", 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var9.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var9.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 40.0f);
        f20Var9.b("LINE_ZONE", 0.1f, 1.0f);
        f20Var9.b("BOTTOM_FOCUS", 0.9f, 0.35f);
        f20Var9.a("verticalJitterAmount", 1.0f, 10.0f);
        f20Var9.a("wobbleAmp", 0.003f, 0.03f);
        f20Var9.a("contrastAmount", 1.0f, 2.4f);
        f20Var9.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var9.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var9.b("apertureAmount", 3.2f, 6.0f);
        f20Var9.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var9.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var9.b("chromaTaps", 6.0f, 12.0f);
        f20Var9.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var9.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var9.b("shadowsToBlack", 0.08f, 0.08f);
        f20Var9.b("highlightsToWhite", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var9.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var9.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var9.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var9.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var9.a("trackingLineCount", 1.0f, 4.97f);
        f20Var9.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var9.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var9.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var9.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var9.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var10 = new f20("fisheye", "Fisheye");
        f20Var10.k = 100.0f;
        f20Var10.g = true;
        f20Var10.g();
        f20Var10.e(new b20(4));
        f20 f20Var11 = new f20("fisheye_night", "Night Fisheye");
        f20Var11.k = 100.0f;
        f20Var11.j(strArr);
        f20Var11.i("vhs2");
        f20Var11.d(2);
        f20Var11.e(new t0(28));
        f20Var11.n(new z10(0));
        f20Var11.b("PARTICLE_COUNT", 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var11.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var11.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 40.0f);
        f20Var11.b("LINE_ZONE", 0.1f, 1.0f);
        f20Var11.b("BOTTOM_FOCUS", 0.9f, 0.35f);
        f20Var11.a("verticalJitterAmount", 1.0f, 10.0f);
        f20Var11.a("wobbleAmp", 0.003f, 0.03f);
        f20Var11.a("contrastAmount", 1.0f, 2.4f);
        f20Var11.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var11.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var11.b("apertureAmount", 3.2f, 6.0f);
        f20Var11.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var11.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var11.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var11.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var11.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var11.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var11.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var11.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var11.a("trackingLineCount", 1.0f, 4.97f);
        f20Var11.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var11.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var11.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var11.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var11.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var12 = new f20("fisheye_vhs", "Skate Cam");
        f20Var12.k = 100.0f;
        f20Var12.j(strArr);
        f20Var12.i("vhs10");
        f20Var12.d(2);
        f20Var12.k();
        f20Var12.e(new z10(1));
        f20Var12.n(new z10(2));
        f20Var12.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var12.b("wobbleAmp", 0.002f, 0.005f);
        f20Var12.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var12.b("saturationMin", 1.1f, 0.4f);
        f20Var12.b("saturationMax", 1.15f, 0.9f);
        f20Var12.a("peakAmount", 1.0f, 10.0f);
        f20Var12.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var12.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var12.b("chromaTaps", 6.0f, 12.0f);
        f20Var12.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var12.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var12.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var12.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var12.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var12.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var12.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var12.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var12.b("trackAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var12.a("trkSlipAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var12.a("trkSlipPx", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 160.0f);
        f20Var12.b("trkHeightMin", 4.0f, 14.0f);
        f20Var12.b("trkHeightMax", 20.0f, 43.0f);
        f20Var12.b("trkCount", 3.0f, 3.0f);
        f20Var12.b("trkModAmp", 0.3f, 1.0f);
        f20Var12.b("trkSparkle", 6.0f, 6.0f);
        f20Var12.b("trkDriftMin", 0.1f, 0.1f);
        f20Var12.b("trkDriftMax", 1.5f, 1.5f);
        f20Var12.b("trkBreathMin", 1.0f, 1.0f);
        f20Var12.b("trkBreathMax", 2.9f, 2.9f);
        f20Var12.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var12.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var12.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var12.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var12.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var12.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var12.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var13 = new f20("generation", "Generation");
        f20Var13.j(strArr);
        f20Var13.i("vhs1");
        f20Var13.d(2);
        f20Var13.k();
        f20Var13.e(new z10(3));
        f20Var13.n(new z10(4));
        f20Var13.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var13.b("wobbleAmp", 0.002f, 0.005f);
        f20Var13.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var13.b("saturationMin", 1.1f, -0.1f);
        f20Var13.b("saturationMax", 1.15f, 0.1f);
        f20Var13.a("peakAmount", 1.0f, 10.0f);
        f20Var13.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var13.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var13.b("chromaTaps", 6.0f, 12.0f);
        f20Var13.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var13.a("shadowsToBlack", 0.12f, 0.22f);
        f20Var13.a("highlightsToWhite", 0.1f, 0.2f);
        f20Var13.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var13.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var13.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var13.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var13.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var13.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var13.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var13.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var13.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var13.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var13.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var13.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20Var13.c("trkBottom", 2.0f, 2.6f);
        f20Var13.b("trkBottomDepth", 0.95f, 0.95f);
        f20Var13.b("trackAmount", 0.15f, 1.0f);
        f20Var13.b("trkSlipAmount", 0.1f, 1.0f);
        f20Var13.b("trkSlipPx", 10.0f, 60.0f);
        f20Var13.b("trkHeightMin", 3.0f, 10.0f);
        f20Var13.b("trkHeightMax", 8.0f, 30.0f);
        f20Var13.b("trkCount", 3.0f, 3.0f);
        f20Var13.b("trkModAmp", 0.3f, 1.0f);
        f20Var13.b("trkSparkle", 1.0f, 1.0f);
        f20Var13.b("trkDriftMin", 0.03f, 0.03f);
        f20Var13.b("trkDriftMax", 0.25f, 0.25f);
        f20Var13.b("trkBreathMin", 0.4f, 0.4f);
        f20Var13.b("trkBreathMax", 1.0f, 1.0f);
        f20 f20Var14 = new f20("generation_loss", "Generation Loss");
        f20Var14.j(strArr);
        f20Var14.i("vhs14");
        f20Var14.d(2);
        f20Var14.k();
        f20Var14.e(new z10(5));
        f20Var14.n(new z10(6));
        f20Var14.b("tbeAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var14.b("genCopies", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 80.0f);
        f20Var14.a("generationAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 20.0f);
        f20Var14.a("verticalJitterAmount", 1.0f, 20.0f);
        f20Var14.a("saturationMin", 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var14.a("saturationMax", 0.6f, -0.1f);
        f20Var14.b("wobbleAmp", 0.002f, 0.03f);
        f20Var14.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.0f);
        f20Var14.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var14.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var14.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var14.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var14.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var14.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var14.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var14.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var14.b("chromaPhaseAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var15 = new f20("nighttime_a", "Lunar");
        f20Var15.j(strArr);
        f20Var15.d(2);
        f20Var15.e(new z10(7));
        f20Var15.n(new z10(9));
        f20Var15.b("PARTICLE_COUNT", 3.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var15.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var15.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 40.0f);
        f20Var15.b("LINE_ZONE", 0.1f, 1.0f);
        f20Var15.b("BOTTOM_FOCUS", 0.9f, 0.35f);
        f20Var15.a("verticalJitterAmount", 1.0f, 10.0f);
        f20Var15.a("wobbleAmp", 0.002f, 0.03f);
        f20Var15.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var15.a("peakAmount", 1.0f, 10.0f);
        f20Var15.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var15.a("trackingLineCount", 1.0f, 4.97f);
        f20Var15.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var15.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var15.b("shadowsToBlack", 0.05f, 0.05f);
        f20Var15.b("highlightsToWhite", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        f20Var15.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var15.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var15.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var16 = new f20("clean", "Fresh Tape");
        f20Var16.j(strArr);
        f20Var16.i("vhs15");
        f20Var16.d(2);
        f20Var16.k();
        f20Var16.e(new z10(10));
        f20Var16.n(new z10(12));
        f20Var16.b("DOTS_COUNT", 3.0f, 30.0f);
        f20Var16.b("LINE_ZONE", 0.1f, 1.0f);
        f20Var16.a("BOTTOM_FOCUS", 0.9f, 0.35f);
        f20Var16.a("trackingLineCount", 1.0f, 4.97f);
        f20Var16.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var16.b("trackingLineSpeed", 0.0333f, 2.5f);
        f20Var16.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var16.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var16.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var16.b("chromaBleed", 0.01167f, 0.043333f);
        f20Var16.b("chromaDelay", 5.56E-4f, 0.02333f);
        f20Var16.b("chromaTaps", 4.0f, 12.0f);
        f20Var16.a("verticalJitterAmount", 1.0f, 3.0f);
        f20Var16.a("wobbleAmp", 0.002f, 0.008f);
        f20Var16.a("saturationMin", 1.0f, 3.0f);
        f20Var16.a("saturationMax", 0.9f, 2.0f);
        f20Var16.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var16.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var16.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var16.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var16.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var16.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var16.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var16.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20 f20Var17 = new f20("tv", "Off Air");
        f20Var17.j(strArr);
        f20Var17.i("vhs13");
        f20Var17.d(2);
        f20Var17.k();
        f20Var17.e(new z10(13));
        f20Var17.n(new z10(14));
        f20Var17.b("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.0f);
        f20Var17.b("wobbleAmp", 0.002f, 0.03f);
        f20Var17.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.01f);
        f20Var17.b("tbeAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var17.b("smearAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f);
        f20Var17.b("edgeDropoutAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var17.b("peakAmount", 1.6f, 1.3f);
        f20Var17.b("peakSoft", 0.003333f, 0.008148f);
        f20Var17.b("chromaBleed", 0.019444f, 0.051852f);
        f20Var17.b("chromaDelay", 0.006944f, 0.014815f);
        f20Var17.b("chromaTaps", 6.0f, 12.0f);
        f20Var17.b("shadowsToBlack", 0.07f, 0.1f);
        f20Var17.b("highlightsToWhite", 0.06f, 0.16f);
        f20Var17.b("chromaNoiseAmount", 0.15f, 0.29f);
        f20Var17.b("lumaNoiseAmount", 0.019f, 0.057f);
        f20Var17.b("saturationMin", 1.1f, 0.75f);
        f20Var17.b("saturationMax", 1.15f, 0.85f);
        f20Var17.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var17.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var17.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var17.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var17.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20 f20Var18 = new f20("skyline", "Skyline");
        f20Var18.j(strArr);
        f20Var18.d(2);
        f20Var18.k();
        f20Var18.e(new z10(15));
        f20Var18.n(new z10(16));
        f20Var18.b("lutIntensity", 40.0f, 100.0f);
        f20Var18.b("skylineAmount", 15.0f, 45.0f);
        f20Var18.b("skyColor", 0.45f, 0.9f);
        f20Var18.b("skyDrop", 0.15f, 1.0f);
        f20Var18.a("trackingLineCount", 1.0f, 4.97f);
        f20Var18.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var18.b("trackingLineSpeed", 0.0333f, 0.5f);
        f20Var18.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var18.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var18.a("verticalJitterAmount", 1.0f, 16.0f);
        f20Var18.a("wobbleAmp", 0.002f, 0.04f);
        f20Var18.a("saturationMin", 0.8f, 0.3f);
        f20Var18.a("saturationMax", 1.0f, 4.4f);
        f20Var18.a("peakAmount", 1.0f, 10.0f);
        f20Var18.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var18.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var18.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var18.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var18.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var18.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var18.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var18.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var18.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var19 = new f20("interlace", "Interlaced");
        f20Var19.j(strArr);
        f20Var19.d(2);
        f20Var19.k();
        f20Var19.h();
        f20Var19.e(new z10(17));
        f20Var19.n(new z10(18));
        f20Var19.l(new z10(20));
        f20Var19.o(new z10(21));
        f20Var19.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var19.b("wobbleAmp", 0.002f, 0.005f);
        f20Var19.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var19.b("saturationMin", 1.1f, 0.4f);
        f20Var19.b("saturationMax", 1.15f, 0.9f);
        f20Var19.a("peakAmount", 1.0f, 10.0f);
        f20Var19.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var19.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var19.b("chromaTaps", 6.0f, 12.0f);
        f20Var19.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var19.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var19.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var19.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var19.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var19.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var19.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var19.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var19.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var19.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var19.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var19.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var19.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var19.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var19.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var20 = new f20("datamosh", "Datamosh");
        f20Var20.g = true;
        f20Var20.m = 2;
        f20Var20.e(new z10(22));
        f20Var20.n(new z10(24));
        f20Var20.l(new z10(25));
        f20Var20.o(new z10(26));
        f20Var20.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var20.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var20.r = new z10(27);
        f20Var20.s = new z10(28);
        f20 f20Var21 = new f20("datamosh_vhs", "Mosh Tape");
        f20Var21.j(strArr);
        f20Var21.i("vhs12");
        f20Var21.d(2);
        f20Var21.k();
        f20Var21.m = 2;
        f20Var21.m();
        f20Var21.e(new z10(29));
        f20Var21.n(new a20(1));
        f20Var21.l(new a20(2));
        f20Var21.o(new z10(26));
        f20Var21.r = new a20(3);
        f20Var21.s = new a20(5);
        f20Var21.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var21.b("wobbleAmp", 0.002f, 0.005f);
        f20Var21.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var21.b("saturationMin", 1.1f, 0.4f);
        f20Var21.b("saturationMax", 1.15f, 0.9f);
        f20Var21.a("peakAmount", 1.0f, 10.0f);
        f20Var21.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var21.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var21.b("chromaTaps", 6.0f, 12.0f);
        f20Var21.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var21.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var21.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var21.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var21.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var21.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var21.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var21.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var21.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var21.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var21.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var21.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var21.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var21.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var21.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var22 = new f20("super8", "Super 8");
        f20Var22.d(3);
        f20Var22.j = 24;
        f20Var22.g = true;
        f20Var22.e(new a20(6));
        f20Var22.b("super8Amount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20 f20Var23 = new f20("super8_pro", "Projector");
        f20Var23.k();
        f20Var23.d(3);
        f20Var23.j = 24;
        f20Var23.g = true;
        f20Var23.e(new a20(7));
        f20Var23.b("super8Amount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var23.b("s8pLeak", 1.6f, 1.6f);
        f20Var23.b("s8pFreq", 2.0f, 2.0f);
        f20Var23.b("s8pEdge", 1.6f, 1.6f);
        f20 f20Var24 = new f20("minidv", "MiniDV");
        f20Var24.j(strArr);
        f20Var24.i("vhs10");
        f20Var24.k();
        f20Var24.e(new a20(8));
        f20Var24.n(new a20(9));
        f20Var24.l(new a20(10));
        f20Var24.o(new a20(12));
        f20Var24.a("dvBlocks", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.85f);
        f20Var24.a("dvFreeze", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f);
        f20Var24.a("dvBlue", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f);
        f20Var24.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var24.b("highlightsToWhite", 0.1f, 0.1f);
        f20 f20Var25 = new f20("minidv_interlaced", "DV 60i");
        f20Var25.j(strArr);
        f20Var25.i("vhs10");
        f20Var25.k();
        f20Var25.e(new a20(13));
        f20Var25.n(new a20(14));
        f20Var25.l(new a20(15));
        f20Var25.o(new a20(17));
        f20Var25.a("dvBlocks", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.85f);
        f20Var25.a("dvFreeze", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f);
        f20Var25.a("dvBlue", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f);
        f20Var25.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var25.b("highlightsToWhite", 0.1f, 0.1f);
        f20 f20Var26 = new f20("vhs_pro", "Composite");
        f20Var26.j(strArr);
        f20Var26.i("vhs15");
        f20Var26.d(2);
        f20Var26.k();
        f20Var26.e(new a20(18));
        f20Var26.n(new a20(19));
        f20Var26.b("tbeAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var26.b("bleedStretch", 0.002833f, 0.004833f);
        f20Var26.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var26.a("wobbleAmp", 0.002f, 0.05f);
        f20Var26.a("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var26.a("peakAmount", 1.0f, 10.0f);
        f20Var26.b("saturationMin", 1.1f, 0.4f);
        f20Var26.b("saturationMax", 1.15f, 0.9f);
        f20Var26.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var26.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var26.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var26.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var26.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var26.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var26.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var26.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var26.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var26.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var26.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var26.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var26.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var26.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var27 = new f20("rgb_echo", "Trails");
        f20Var27.j(strArr);
        f20Var27.d(2);
        f20Var27.e(new a20(20));
        f20Var27.n(new a20(21));
        f20Var27.b("echoGain", 0.55f, 1.0f);
        f20Var27.a("verticalJitterAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30.0f);
        f20Var27.b("wobbleAmp", 0.002f, 0.005f);
        f20Var27.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var27.b("saturationMin", 1.1f, 1.1f);
        f20Var27.b("saturationMax", 1.15f, 1.15f);
        f20Var27.a("peakAmount", 1.0f, 10.0f);
        f20Var27.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var27.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var27.b("chromaTaps", 6.0f, 12.0f);
        f20Var27.b("chromaNoiseAmount", 0.06f, 0.2f);
        f20Var27.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var27.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var27.b("headSwitchColorLoss", 0.3f, 1.0f);
        f20Var27.b("headSwitchTintDrift", 0.2f, 10.5f);
        f20Var27.b("headSwitchGrain", 0.15f, 0.9f);
        f20Var27.b("headSwitchGrainHeight", 0.06f, 0.18f);
        f20Var27.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var27.b("dotCrawlAmount", 0.5f, 3.5f);
        f20Var27.b("lumaNoiseAmount", 0.02f, 0.06f);
        f20Var27.b("PARTICLE_COUNT", 1.0f, 25.0f);
        f20Var27.b("HORIZONTAL_LINES", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f);
        f20Var27.b("DOTS_COUNT", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 15.0f);
        f20Var27.b("LINE_ZONE", 0.1f, 0.9f);
        f20Var27.b("BOTTOM_FOCUS", 0.9f, 0.6f);
        f20 f20Var28 = new f20("colorwarp", "Bad Cable");
        f20Var28.j(strArr);
        f20Var28.d(2);
        f20Var28.e(new a20(23));
        f20Var28.n(new a20(24));
        f20Var28.l(new a20(25));
        f20Var28.o(new a20(26));
        f20Var28.a("trackingLineCount", 1.0f, 2.97f);
        f20Var28.b("trackingLineVisibility", 0.4f, 2.0f);
        f20Var28.b("trackingLineSpeed", 0.0333f, 0.5f);
        f20Var28.a("trackingLineDrops", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f);
        f20Var28.b("trackingLineDropWidth", 0.088f, 0.335f);
        f20Var28.b("trackingLineMono", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20Var28.a("saturationAmount", 0.9f, 1.0f);
        f20Var28.a("verticalJitterAmount", 1.0f, 5.0f);
        f20Var28.b("wobbleAmp", 0.002f, 0.005f);
        f20Var28.b("wobbleAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f);
        f20Var28.b("coaxChromaAmount", 1.0f, 1.0f);
        f20Var28.b("coaxChromaTaps", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 16.0f);
        f20Var28.b("coaxChromaTapStep", 0.011f, 0.011f);
        f20Var28.b("chromaBleed", 0.018556f, 0.043333f);
        f20Var28.b("chromaDelay", 0.002389f, 0.0125f);
        f20Var28.b("chromaTaps", 6.0f, 12.0f);
        f20Var28.b("coaxChromaSaturation", 1.0f, 1.8f);
        f20Var28.b("shadowsToBlack", 0.12f, 0.12f);
        f20Var28.b("highlightsToWhite", 0.1f, 0.1f);
        f20Var28.b("headSwitchAmount", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        f20[] f20VarArr = {f20Var, f20Var2, f20Var3, f20Var4, f20Var5, f20Var6, f20Var7, f20Var8, f20Var9, f20Var10, f20Var11, f20Var12, f20Var13, f20Var14, f20Var15, f20Var16, f20Var17, f20Var18, f20Var19, f20Var20, f20Var21, f20Var22, f20Var23, f20Var24, f20Var25, f20Var26, f20Var27, f20Var28};
        e = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(28);
        ArrayList arrayList2 = new ArrayList(28);
        ArrayList arrayList3 = new ArrayList(2);
        ArrayList arrayList4 = new ArrayList(10);
        for (int i = 0; i < 28; i++) {
            f20 f20Var29 = f20VarArr[i];
            e.put(f20Var29.a, f20Var29);
            arrayList.add(f20Var29.a);
            arrayList2.add(f20Var29.b);
            if (f20Var29.d) {
                arrayList3.add(f20Var29.a);
            }
            if (f20Var29.c) {
                arrayList4.add(f20Var29.a);
            }
            String str = f20Var29.f;
            if (str != null && !f20Var29.c && iv0.y(str)) {
                Log.e("FilterManager", "Filtro free '" + f20Var29.a + "' con layout OSD di fabbrica Pro: " + f20Var29.f);
            }
        }
        arrayList4.add("unlock");
        a = (String[]) arrayList.toArray(new String[0]);
        b = (String[]) arrayList2.toArray(new String[0]);
        c = (String[]) arrayList3.toArray(new String[0]);
        d = (String[]) arrayList4.toArray(new String[0]);
        f = 16;
        g = new String[0];
    }

    public static boolean a(String str, String str2) {
        String[] strArr;
        f20 c2 = c(str);
        if (c2 == null || (strArr = c2.e) == null) {
            strArr = g;
        }
        for (String str3 : strArr) {
            if (str3.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str) {
        f20 c2 = c(str);
        return c2 != null && c2.h && c2.m == 1;
    }

    public static f20 c(String str) {
        if (str == null) {
            return null;
        }
        return (f20) e.get(str);
    }

    public static ArrayList d(c30 c30Var, fl1 fl1Var, ze1 ze1Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        if (c30Var != null) {
            ArrayList o = c30Var.D0.o();
            int size = o.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = o.get(i2);
                i2++;
                k20 k20Var = (k20) obj;
                if (!linkedHashMap.containsKey(k20Var.a)) {
                    linkedHashMap.put(k20Var.a, k20Var);
                }
            }
        }
        if (fl1Var != null) {
            ArrayList o2 = fl1Var.t0.o();
            int size2 = o2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = o2.get(i3);
                i3++;
                k20 k20Var2 = (k20) obj2;
                if (!linkedHashMap.containsKey(k20Var2.a)) {
                    linkedHashMap.put(k20Var2.a, k20Var2);
                }
            }
        }
        if (ze1Var != null) {
            ArrayList arrayList = (ArrayList) ze1Var.N();
            int size3 = arrayList.size();
            while (i < size3) {
                Object obj3 = arrayList.get(i);
                i++;
                k20 k20Var3 = (k20) obj3;
                if (!linkedHashMap.containsKey(k20Var3.a)) {
                    linkedHashMap.put(k20Var3.a, k20Var3);
                }
            }
        }
        return us1.e0(linkedHashMap.values());
    }

    public static boolean e(String str) {
        return f(str) && iv0.A(k(str));
    }

    public static boolean f(String str) {
        String[] strArr;
        f20 c2 = c(str);
        if (c2 == null || (strArr = c2.e) == null) {
            strArr = g;
        }
        return strArr.length > 0;
    }

    public static boolean g(String str) {
        f20 c2 = c(str);
        return (c2 != null && c2.g) || f(str);
    }

    public static boolean h(String str) {
        int i;
        f20 c2 = c(str);
        if (c2 == null || (i = c2.l) == 0) {
            i = 1;
        }
        return (i != 1) && ((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str, "vintage_audio"), true);
    }

    public static boolean i(String str) {
        int i;
        f20 c2 = c(str);
        if (c2 == null || (i = c2.l) == 0) {
            i = 1;
        }
        return (i == 2) && !((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str, "zoom_audio"), true);
    }

    public static void j(String str, c30 c30Var, fl1 fl1Var, ze1 ze1Var) {
        e20 e20Var;
        f20 c2 = c(str);
        if (c2 == null || (e20Var = c2.s) == null) {
            return;
        }
        e20Var.b(ze1Var);
    }

    public static String k(String str) {
        String[] strArr;
        f20 c2;
        f20 c3 = c(str);
        if (c3 != null && c3.f != null) {
            String string = ((SharedPreferences) TapeeApp.v.q).getString(io1.v(str, "osd_layout"), null);
            if (string != null && a(str, string) && (((c2 = c(str)) != null && string.equals(c2.f) && dy0.e(str)) || !dy0.c(string))) {
                return string;
            }
            if (a(str, c3.f)) {
                String str2 = c3.f;
                f20 c4 = c(str);
                if ((c4 != null && str2 != null && str2.equals(c4.f) && dy0.e(str)) || !dy0.c(str2)) {
                    return c3.f;
                }
            }
        }
        String string2 = ((SharedPreferences) TapeeApp.v.q).getString("osd_layout", "vhs8");
        if (!a(str, string2) || dy0.c(string2)) {
            f20 c5 = c(str);
            if (c5 == null || (strArr = c5.e) == null) {
                strArr = g;
            }
            for (String str3 : strArr) {
                if (!dy0.c(str3)) {
                    return str3;
                }
            }
            if (strArr.length > 0) {
                return strArr[0];
            }
        }
        return string2;
    }

    public static void l(c30 c30Var, String str, float f2) {
        if (c30Var != null) {
            ax axVar = c30Var.X0;
            if (axVar != null) {
                int i = 0;
                while (true) {
                    String[] strArr = ax.u;
                    if (i >= 6) {
                        break;
                    }
                    if (strArr[i].equals(str)) {
                        axVar.a[i] = f2;
                        break;
                    }
                    i++;
                }
            }
            synchronized (c30Var.l0) {
                try {
                    int indexOf = c30Var.k0.indexOf(str);
                    if (indexOf >= 0 && indexOf < c30Var.l0.size()) {
                        c30Var.l0.set(indexOf, Float.valueOf(f2));
                        float[] fArr = c30Var.p0;
                        if (fArr != null && indexOf < fArr.length) {
                            fArr[indexOf] = f2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void m(fl1 fl1Var, String str, float f2) {
        if (fl1Var == null) {
            return;
        }
        if (fl1Var.c1 != null && "genCopies".equals(str)) {
            fl1Var.c1.Z = f2;
            return;
        }
        synchronized (fl1Var.c0) {
            try {
                int indexOf = fl1Var.b0.indexOf(str);
                if (indexOf >= 0 && indexOf < fl1Var.c0.size()) {
                    fl1Var.c0.set(indexOf, Float.valueOf(f2));
                    float[] fArr = fl1Var.g0;
                    if (fArr != null && indexOf < fArr.length) {
                        fArr[indexOf] = f2;
                    }
                    return;
                }
                aa0 aa0Var = fl1Var.c1;
                if (aa0Var == null) {
                    return;
                }
                int i = 0;
                while (true) {
                    String[] strArr = aa0.o0;
                    if (i >= 5) {
                        return;
                    }
                    if (strArr[i].equals(str)) {
                        float[] fArr2 = aa0Var.Y;
                        fArr2[i] = f2;
                        aa0Var.Y = fArr2;
                        return;
                    }
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void n(String str, String str2) {
        f20 c2 = c(str);
        if (c2 == null || c2.f == null) {
            ((SharedPreferences) TapeeApp.v.q).edit().putString("osd_layout", str2).apply();
        } else {
            ((SharedPreferences) TapeeApp.v.q).edit().putString(io1.v(str, "osd_layout"), str2).apply();
        }
    }

    public static float o(float f2, float f3) {
        if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 1.0f;
        }
        return Math.min(1.0f, f3 / f2);
    }

    public static float p(float f2, float f3) {
        if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 1.0f;
        }
        return Math.min(1.0f, f2 / f3);
    }

    public static boolean q(String str) {
        return f(str) && ((SharedPreferences) TapeeApp.v.q).getBoolean("show_osd", true);
    }

    public static void r(ze1 ze1Var, t00 t00Var) {
        ze1Var.P("previousFrame", ze1Var, 1);
        ze1Var.P("liveNow", t00Var, 0);
        ze1Var.P("snapA", t00Var, 1);
        ze1Var.P("snapB", t00Var, 2);
        ze1 ze1Var2 = ze1Var.Y;
        if (ze1Var2 != null) {
            ze1Var2.P("previousField", ze1Var2, 1);
            h21 h21Var = ze1Var2.X;
            t00 t00Var2 = h21Var != null ? h21Var.g : null;
            if (t00Var2 != null) {
                t00Var = t00Var2;
            }
            t00Var.V = false;
            ze1Var2.P("camNow", t00Var, 0);
            ze1Var2.P("snapA", t00Var, 1);
            ze1Var2.P("snapB", t00Var, 2);
        }
    }
}
