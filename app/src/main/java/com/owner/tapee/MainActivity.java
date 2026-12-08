package com.owner.tapee;

import android.animation.ValueAnimator;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.display.DisplayManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import com.github.javiersantos.piracychecker.PiracyChecker;
import com.github.javiersantos.piracychecker.PiracyCheckerDialog;
import com.google.android.gms.internal.ads.zzbtp;
import com.owner.tapee.Controls.AmountHintView;
import com.owner.tapee.Controls.CamKey;
import com.owner.tapee.Controls.ModeSwitch;
import com.owner.tapee.Controls.ProTagButton;
import com.owner.tapee.Controls.QuarterTurnFrame;
import com.owner.tapee.Controls.QuickPill;
import com.owner.tapee.Controls.ShutterButton;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.owner.tapee.Premium.ProCtaButton;
import com.owner.tapee.Premium.TwinkleStar;
import com.unity3d.services.UnityAdsConstants;
import defpackage.a30;
import defpackage.ab;
import defpackage.af;
import defpackage.ag1;
import defpackage.am1;
import defpackage.ao;
import defpackage.ar0;
import defpackage.bc;
import defpackage.bf;
import defpackage.bi1;
import defpackage.bn0;
import defpackage.bp0;
import defpackage.c20;
import defpackage.c30;
import defpackage.cf;
import defpackage.ci1;
import defpackage.df;
import defpackage.dm;
import defpackage.dy0;
import defpackage.e20;
import defpackage.e3;
import defpackage.ev;
import defpackage.f20;
import defpackage.f21;
import defpackage.ff;
import defpackage.fl1;
import defpackage.fn0;
import defpackage.fo;
import defpackage.fz;
import defpackage.g21;
import defpackage.g7;
import defpackage.g90;
import defpackage.gc;
import defpackage.h21;
import defpackage.hc;
import defpackage.hf;
import defpackage.hq;
import defpackage.hv0;
import defpackage.ii1;
import defpackage.io1;
import defpackage.iv0;
import defpackage.j20;
import defpackage.jn0;
import defpackage.k20;
import defpackage.kn0;
import defpackage.kr1;
import defpackage.lx;
import defpackage.mj0;
import defpackage.ms;
import defpackage.mv0;
import defpackage.n8;
import defpackage.nv0;
import defpackage.o00;
import defpackage.o01;
import defpackage.o4;
import defpackage.oi1;
import defpackage.p4;
import defpackage.p5;
import defpackage.qv0;
import defpackage.rm;
import defpackage.rm0;
import defpackage.ro0;
import defpackage.se;
import defpackage.t00;
import defpackage.tg1;
import defpackage.tn1;
import defpackage.us1;
import defpackage.vn1;
import defpackage.wb;
import defpackage.wm0;
import defpackage.wz;
import defpackage.xj0;
import defpackage.xm0;
import defpackage.xo0;
import defpackage.y10;
import defpackage.yf1;
import defpackage.yt;
import defpackage.z4;
import defpackage.ze1;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class MainActivity extends g7 implements hc, mv0 {
    public static final byte[] U1 = new byte[16];
    public CamKey A;
    public ProTagButton A0;
    public float A1;
    public CamKey B;
    public wz B0;
    public Size B1;
    public CamKey C;
    public o00 C0;
    public PiracyChecker C1;
    public Button D;
    public xo0 D0;
    public boolean D1;
    public Button E;
    public df E0;
    public boolean E1;
    public CamKey F;
    public ro0 F0;
    public long F1;
    public ModeSwitch G;
    public bi1 G0;
    public TextView G1;
    public ConstraintLayout H;
    public long H1;
    public rm I;
    public boolean I1;
    public rm J;
    public final ab J1;
    public rm K;
    public int K1;
    public Uri L0;
    public boolean L1;
    public View M;
    public String M0;
    public long M1;
    public ProCtaButton N;
    public final vn1 N0;
    public final bf N1;
    public View O;
    public tn1 O0;
    public boolean O1;
    public ProCtaButton P;
    public String P0;
    public boolean P1;
    public View Q;
    public boolean Q0;
    public long Q1;
    public ConstraintLayout R;
    public boolean R0;
    public final bf R1;
    public View S;
    public Range S0;
    public boolean S1;
    public View T;
    public String T0;
    public final bf T1;
    public AmountHintView U;
    public int U0;
    public boolean V;
    public String V0;
    public boolean W;
    public iv0 W0;
    public String X0;
    public int Y;
    public float Y0;
    public float Z0;
    public boolean a0;
    public float a1;
    public boolean b0;
    public c30 b1;
    public fl1 c1;
    public TextView d0;
    public ze1 d1;
    public View e0;
    public ar0 e1;
    public TwinkleStar f0;
    public int f1;
    public boolean g1;
    public View h0;
    public boolean h1;
    public TextView i0;
    public final bf i1;
    public TextView j0;
    public ValueAnimator j1;
    public TextView k0;
    public int k1;
    public TextView l0;
    public float l1;
    public boolean m0;
    public String m1;
    public e3 n0;
    public final ArrayDeque n1;
    public View o0;
    public h21 o1;
    public SurfaceFitView p;
    public ImageView p0;
    public af p1;
    public float q;
    public o01 q1;
    public float r;
    public View r0;
    public final Handler r1;
    public boolean s;
    public boolean s0;
    public int s1;
    public int t;
    public View t0;
    public final jn0 t1;
    public float u;
    public RecyclerView u0;
    public final ExecutorService u1;
    public y10 v0;
    public final HashSet v1;
    public boolean w;
    public a30 w0;
    public Size w1;
    public QuickPill x0;
    public g21 x1;
    public ShutterButton y;
    public QuickPill y0;
    public volatile boolean y1;
    public CamKey z;
    public QuickPill z0;
    public boolean z1;
    public float v = 1.0f;
    public final bf x = new bf(this, 16);
    public int L = 0;
    public final bf X = new bf(this, 17);
    public int Z = -1;
    public final bf c0 = new bf(this, 18);
    public boolean g0 = true;
    public final bf q0 = new bf(this, 19);
    public boolean H0 = true;
    public boolean I0 = false;
    public boolean J0 = false;
    public boolean K0 = true;

    public MainActivity() {
        vn1 vn1Var = new vn1();
        vn1Var.a = 1;
        this.N0 = vn1Var;
        this.U0 = 0;
        this.V0 = "";
        this.f1 = 20;
        this.i1 = new bf(this, 20);
        this.k1 = 0;
        this.l1 = 2.0f;
        this.m1 = null;
        this.n1 = new ArrayDeque();
        this.r1 = new Handler(Looper.getMainLooper());
        this.s1 = -1;
        this.t1 = new jn0(this);
        this.u1 = Executors.newSingleThreadExecutor();
        this.v1 = new HashSet();
        this.w1 = new Size(0, 0);
        this.y1 = false;
        this.z1 = false;
        this.A1 = 1.3333334f;
        this.J1 = new ab(this, 9);
        this.K1 = 0;
        this.N1 = new bf(this, 21);
        this.R1 = new bf(this, 22);
        this.T1 = new bf(this, 23);
    }

    public static int G(String str) {
        if (str == null) {
            return -1;
        }
        f20 c = j20.c(str);
        int i = c == null ? 1 : c.m;
        return i == 1 ? TapeeApp.v.F(str) ? -1 : 0 : (i != 2 || ((SharedPreferences) TapeeApp.v.q).getBoolean("hold_hint_done", false)) ? -1 : 1;
    }

    public static void Z(View view, float f, float f2, boolean z) {
        if (view == null) {
            return;
        }
        if (view.getScaleX() != f) {
            view.setScaleX(f);
            view.setScaleY(f);
        }
        float f3 = z ? f2 : 0.0f;
        if (z) {
            f2 = 0.0f;
        }
        if (view.getTranslationX() != f3) {
            view.setTranslationX(f3);
        }
        if (view.getTranslationY() != f2) {
            view.setTranslationY(f2);
        }
    }

    public static float d0(View view) {
        return view.isEnabled() ? 1.0f : 0.3f;
    }

    public static int w(float f, float f2) {
        float f3 = f2 * 0.95f;
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 100;
        }
        if (f >= f3) {
            return 0;
        }
        return (int) ((1.0f - (f / f3)) * 100.0f);
    }

    public final boolean A() {
        if (!this.V) {
            return false;
        }
        this.V = false;
        this.s = false;
        if (!M()) {
            return true;
        }
        bi1 bi1Var = this.G0;
        if (!bi1Var.c || !bi1Var.e || bi1Var.g) {
            return true;
        }
        bi1Var.c();
        return true;
    }

    public final void A0() {
        a0();
        ((SharedPreferences) TapeeApp.v.q).edit().putBoolean("instaunlock", true).apply();
        TapeeApp.u.b(null, "follow_instagram");
        zzbtp zzbtpVar = z4.a;
        z4.o = SystemClock.elapsedRealtime();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.instagram.com/glitchee.android/"));
        intent.setPackage("com.instagram.android");
        try {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                kr1.I(this, "No app available to open the link", false);
            }
        } catch (ActivityNotFoundException unused2) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.instagram.com/glitchee.android/")));
        }
    }

    public final File B(boolean z) {
        File file;
        File c = bp0.c(this);
        if (c == null) {
            kr1.I(this, "Can't find saving folder", true);
            file = null;
        } else {
            File[] listFiles = c.listFiles();
            if (listFiles != null) {
                long currentTimeMillis = System.currentTimeMillis() - 86400000;
                for (File file2 : listFiles) {
                    if (file2.getName().startsWith("Tapee_") && file2.lastModified() < currentTimeMillis) {
                        file2.delete();
                    }
                }
            }
            StringBuilder sb = new StringBuilder("Tapee_");
            sb.append(System.currentTimeMillis());
            sb.append(z ? ".mp4" : ".png");
            file = new File(c, sb.toString());
            Log.e("Output Path", file.getAbsolutePath());
        }
        this.m1 = file != null ? file.getAbsolutePath() : null;
        return file;
    }

    public final void B0() {
        this.G.setContentDescription(this.H0 ? "Video mode, switch to photo" : "Photo mode, switch to video");
    }

    public final void C(boolean z) {
        this.r1.removeCallbacks(this.X);
        this.W = false;
        r0();
        AmountHintView amountHintView = this.U;
        if (amountHintView == null || amountHintView.getVisibility() != 0) {
            return;
        }
        this.U.animate().cancel();
        AmountHintView amountHintView2 = this.U;
        if (z) {
            amountHintView2.setVisibility(8);
        } else {
            amountHintView2.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(160L).withEndAction(new bf(this, 24));
        }
    }

    public final void C0() {
        if (this.e1 == null) {
            return;
        }
        boolean z = false;
        if (this.E1) {
            String str = this.V0;
            k20 k20Var = null;
            ArrayList d = j20.d(this.b1, this.c1, null);
            int size = d.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = d.get(i);
                i++;
                k20 k20Var2 = (k20) obj;
                if (k20Var2.a.equals("motion")) {
                    k20Var = k20Var2;
                    break;
                }
            }
            if (k20Var != null && us1.G(str, k20Var) && (!this.I0 || this.J0)) {
                z = true;
            }
        }
        this.e1.b(z);
    }

    public final void D() {
        this.h0.setVisibility(8);
    }

    public final void D0() {
        o01 o01Var;
        int i = 0;
        boolean z = this.H0 && (o01Var = this.q1) != null && o01Var.D();
        if (this.I0 && this.J0 && this.H0) {
            this.y.setState(z ? 1 : 3);
        } else {
            ShutterButton shutterButton = this.y;
            if (z) {
                i = 1;
            } else if (!this.H0) {
                i = 2;
            }
            shutterButton.setState(i);
        }
        this.y.setContentDescription(!this.H0 ? "Take photo" : z ? "Stop recording" : "Start recording");
    }

    public final void E() {
        this.r1.removeCallbacks(this.R1);
        if (this.O1) {
            boolean z = this.P1;
            this.O1 = false;
            this.P1 = false;
            this.T.animate().cancel();
            this.T.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(180L).withEndAction(new bf(this, 28));
            if (z) {
                View[] viewArr = {this.O, this.M};
                for (int i = 0; i < 2; i++) {
                    viewArr[i].animate().translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(220L).setInterpolator(new DecelerateInterpolator());
                }
            }
        }
    }

    public final void F() {
        if (this.r0 == null || !this.s0) {
            return;
        }
        this.s0 = false;
        float[] X = X(24.0f);
        this.r0.animate().translationX(X[0]).translationY(X[1]).alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(146L).setInterpolator(new DecelerateInterpolator()).withEndAction(new bf(this, 26));
        f(null, true);
        this.w0.b.setVisibility(0);
        this.x0.setVisibility(0);
        x0();
    }

    public final void H(View view) {
        boolean z = this.U.getVisibility() == 0;
        C(false);
        if (z) {
            view.performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
        }
    }

    public final boolean I() {
        if (this.y1) {
            return true;
        }
        o01 o01Var = this.q1;
        return o01Var != null && o01Var.D();
    }

    public final boolean J() {
        if (!fz.b(this.V0)) {
            return false;
        }
        c30 c30Var = this.b1;
        if (c30Var == null) {
            return true;
        }
        n8 n8Var = c30Var.c1;
        if (n8Var == null) {
            n8Var = xm0.a(c30Var.E0, c30Var.a1);
        }
        return fz.c(n8Var, this.b1.a1, this.V0);
    }

    public final boolean K(View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float f = -this.t;
        return x >= f && y >= f && x < ((float) (view.getWidth() + this.t)) && y < ((float) (view.getHeight() + this.t));
    }

    public final boolean L() {
        if (this.S1) {
            for (String str : OnboardingActivity.t()) {
                if (kr1.k(this, str) != 0 && !shouldShowRequestPermissionRationale(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean M() {
        bi1 bi1Var = this.G0;
        return bi1Var != null && bi1Var.c && bi1Var.e;
    }

    public final boolean N() {
        return getResources().getConfiguration().orientation == 1;
    }

    public final af O() {
        h21 h21Var = this.o1;
        if (h21Var == null) {
            return null;
        }
        t00 t00Var = h21Var.g;
        if (t00Var instanceof af) {
            return (af) t00Var;
        }
        return null;
    }

    public final void P() {
        int indexOf;
        io1 io1Var = TapeeApp.v;
        dy0.a();
        SharedPreferences sharedPreferences = (SharedPreferences) io1Var.q;
        SharedPreferences sharedPreferences2 = (SharedPreferences) io1Var.q;
        if (sharedPreferences.contains("last_filter")) {
            this.U0 = Math.max(0, Math.min(j20.a.length - 1, sharedPreferences.getInt("last_filter", 0)));
        }
        if (io1Var.G() && (indexOf = Arrays.asList(j20.a).indexOf("broke")) >= 0) {
            this.U0 = indexOf;
        }
        this.Q0 = sharedPreferences2.getBoolean("change_year", false);
        this.R0 = sharedPreferences2.getBoolean("custom_date_full", false);
        String string = sharedPreferences2.getString("custom_date", null);
        this.P0 = string;
        if (string == null) {
            Calendar calendar = Calendar.getInstance();
            String y = us1.y(calendar.get(5), calendar.get(2) + 1, 1989);
            this.P0 = y;
            sharedPreferences.edit().putString("custom_date", y).apply();
        }
        this.l1 = dy0.f("shake_strength") ? 2.0f : Math.max(0.25f, Math.min(2.0f, ((SharedPreferences) TapeeApp.v.q).getFloat("shake_strength", 2.0f)));
        this.T0 = io1Var.D();
        this.A1 = io1Var.B();
        this.w1 = TapeeApp.a(this.T0);
    }

    public final void Q(float f, float f2, int i, int i2) {
        af O;
        ImageView imageView;
        if (this.I0 || i <= 0 || i2 <= 0 || (O = O()) == null || !O.O(Math.min(Math.max(f / i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), 1.0f), Math.min(Math.max(f2 / i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), 1.0f)) || (imageView = this.p0) == null) {
            return;
        }
        bf bfVar = this.q0;
        imageView.removeCallbacks(bfVar);
        this.p0.animate().cancel();
        this.p0.setTranslationX(f - (r6.getWidth() / 2.0f));
        this.p0.setTranslationY(f2 - (r4.getHeight() / 2.0f));
        this.p0.setAlpha(1.0f);
        this.p0.setScaleX(1.35f);
        this.p0.setScaleY(1.35f);
        this.p0.setVisibility(0);
        this.p0.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
        this.p0.postDelayed(bfVar, 1000L);
    }

    public final void R(bc bcVar, String str, Integer num, Integer num2) {
        Log.d("Billing", "event=" + bcVar + " | msg=" + str + " | code=" + num + " | subCode=" + num2);
        if (bcVar == bc.w) {
            qv0.b(this);
            kr1.I(this, "Purchase success!", false);
        } else if (bcVar == bc.x) {
            kr1.I(this, "Purchase didn't go through. Please try again.", true);
        }
    }

    public final void S(CameraDevice cameraDevice) {
        df dfVar = this.E0;
        Range k = hf.k(this, dfVar != null ? dfVar.c : null, this.w1, false);
        if (k == null) {
            k = new Range(30, 30);
        }
        this.S0 = k;
        Size size = this.B1;
        Size size2 = this.w1;
        int i = lx.a;
        se seVar = new se();
        seVar.f = cameraDevice;
        seVar.g = size;
        seVar.h = k;
        seVar.i = size2;
        seVar.d = "";
        seVar.b = true;
        seVar.c = true;
        this.o1 = seVar.c(this.p);
        this.p.setRenderMode(0);
        af O = O();
        if (O != null) {
            O.U(x());
            boolean z = ((SharedPreferences) TapeeApp.v.q).getBoolean("camera_stabilization", false);
            if (O.H0 != z) {
                O.H0 = z;
                CameraCaptureSession cameraCaptureSession = O.r0;
                CaptureRequest.Builder builder = O.o0;
                if (builder != null && cameraCaptureSession != null) {
                    try {
                        O.G(builder);
                        cameraCaptureSession.setRepeatingRequest(builder.build(), O.o1, O.m0);
                    } catch (CameraAccessException | RuntimeException e) {
                        e.printStackTrace();
                    }
                }
            }
            boolean z2 = ((SharedPreferences) TapeeApp.v.q).getBoolean("camera_autofocus", true);
            if (O.E0 != z2) {
                O.E0 = z2;
                Handler handler = O.m0;
                if (handler != null) {
                    handler.removeCallbacks(O.G0);
                }
                if (O.o0 != null && O.r0 != null) {
                    if (O.c0()) {
                        O.S();
                    } else {
                        O.O(0.5f, 0.5f);
                    }
                }
            }
            O.j1 = new fn0(this, 4);
        }
        boolean z3 = (!this.g0 || this.I0 || TapeeApp.v.G()) ? false : true;
        this.g0 = false;
        if (z3) {
            this.M1 = SystemClock.elapsedRealtime() + 1000;
        }
        m0();
        if (z3) {
            o0(j20.b[this.U0]);
        }
        g21 g21Var = this.x1;
        if (g21Var != null) {
            g21Var.a(g21Var.b);
        }
        this.E0.b();
        this.h1 = false;
        p();
        j();
    }

    public final void T() {
        if (y() < 0) {
            return;
        }
        this.r1.removeCallbacks(this.X);
        this.W = false;
        r0();
        if (this.U.getVisibility() == 0) {
            this.U.animate().cancel();
            this.U.animate().alpha(0.25f).setDuration(140L);
        }
    }

    public final void U() {
        this.r1.removeCallbacks(this.c0);
        if (y() < 0) {
            return;
        }
        C(false);
        g0(1500L);
    }

    public final void V(float f) {
        iv0 iv0Var = this.W0;
        if (iv0Var != null) {
            hv0 hv0Var = iv0Var.o0;
            Handler handler = iv0Var.c0;
            iv0Var.j0 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f));
            iv0Var.k0 = SystemClock.elapsedRealtime();
            if (iv0.A(iv0Var.b) && iv0Var.e && iv0Var.z() && ((SharedPreferences) TapeeApp.v.q).getBoolean("osd_zoom", true)) {
                if (!iv0Var.m0) {
                    iv0Var.m0 = true;
                    handler.postDelayed(iv0Var.n0, Math.max(0L, 80 - (iv0Var.k0 - iv0Var.l0)));
                }
                handler.removeCallbacks(hv0Var);
                handler.postDelayed(hv0Var, 1500L);
            }
        }
    }

    public final void W() {
        CameraManager cameraManager;
        u0(null);
        this.I0 = false;
        this.J0 = false;
        df dfVar = this.E0;
        dfVar.r++;
        CameraDevice cameraDevice = dfVar.d;
        if (cameraDevice != null) {
            cameraDevice.close();
        }
        dfVar.d = null;
        dfVar.g(false);
        dfVar.g = false;
        dfVar.m = 15.0f;
        dfVar.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        dfVar.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        dfVar.g(true);
        MainActivity mainActivity = dfVar.a;
        if (dfVar.b == null) {
            dfVar.b = (CameraManager) mainActivity.getSystemService("camera");
        }
        try {
            ff e = hf.e(mainActivity, dfVar.f, dfVar.j());
            if (e != null) {
                dfVar.c = e.a;
                dfVar.i = e.b;
            } else {
                int[] iArr = new int[1];
                String a = hf.a(mainActivity, iArr);
                dfVar.c = a;
                dfVar.i = 1.0f;
                if (a != null) {
                    dfVar.f = iArr[0] == 0;
                }
            }
            String str = dfVar.c;
            if (str == null) {
                Log.e("setupCamera", "No camera ID available");
            } else {
                dfVar.e = dfVar.b.getCameraCharacteristics(str);
                mainActivity.B1 = hf.d(mainActivity, dfVar.c, mainActivity.w1);
                Log.i("CamGeometry", "camera " + dfVar.c + " base=" + mainActivity.w1 + " capture=" + mainActivity.B1 + " fps=" + hf.j(mainActivity, dfVar.c, mainActivity.w1));
                dfVar.d();
            }
        } catch (Throwable th) {
            oi1.L("CameraController", "Lettura delle caratteristiche fallita (camera " + dfVar.c + ")", th);
            dfVar.c = null;
        }
        String str2 = dfVar.c;
        if (str2 == null || (cameraManager = dfVar.b) == null) {
            Log.e("openCamera", "Camera not ready, aborting open");
            p5.a("Camera not ready, aborting open");
            dfVar.g(false);
            mainActivity.n0(false);
            return;
        }
        try {
            cameraManager.openCamera(str2, new cf(dfVar, dfVar.r), new Handler(Looper.getMainLooper()));
        } catch (CameraAccessException e2) {
            oi1.L("CameraController", "openCamera fallita (camera " + dfVar.c + ")", e2);
            if (dfVar.f()) {
                return;
            }
            dfVar.g(false);
            mainActivity.n0(false);
        } catch (IllegalArgumentException e3) {
            Log.e("openCamera", "Invalid camera: " + e3.getMessage());
            p5.a("Invalid camera: " + e3.getMessage());
            if (dfVar.f()) {
                return;
            }
            dfVar.g(false);
            mainActivity.n0(false);
        } catch (SecurityException e4) {
            dfVar.g(false);
            Log.e("openCamera", "Camera permission revoked: " + e4.getMessage());
            p5.a("Camera permission revoked: " + e4.getMessage());
            mainActivity.n0(true);
        }
    }

    public final float[] X(float f) {
        float f2 = f * getResources().getDisplayMetrics().density;
        return this.L == 2 ? new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2} : new float[]{f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
    }

    public final void Y() {
        h21 h21Var;
        if (this.I0 && this.J0 && (h21Var = this.o1) != null) {
            t00 t00Var = h21Var.g;
            if (t00Var instanceof am1) {
                am1 am1Var = (am1) t00Var;
                u0(am1Var);
                try {
                    yt ytVar = am1Var.W;
                    if ((ytVar != null && ytVar.isPlaying()) || am1Var.D() > 0) {
                        yt ytVar2 = am1Var.W;
                        if (ytVar2 != null) {
                            try {
                                ytVar2.pause();
                            } catch (IllegalStateException e) {
                                e.printStackTrace();
                            }
                        }
                        if (am1Var.E()) {
                            this.F0.d = false;
                        }
                    }
                } catch (Exception e2) {
                    Log.d("VideoControl", "Video not ready for pause/seek: " + e2.getMessage());
                }
            }
        }
    }

    public final void a0() {
        df dfVar = this.E0;
        dfVar.r++;
        CameraDevice cameraDevice = dfVar.d;
        if (cameraDevice != null) {
            cameraDevice.close();
        }
        dfVar.d = null;
        dfVar.g(false);
    }

    public final void b0() {
        h21 h21Var;
        yt ytVar;
        if (this.I0) {
            if (this.J0 && (h21Var = this.o1) != null) {
                t00 t00Var = h21Var.g;
                if ((t00Var instanceof am1) && (ytVar = ((am1) t00Var).W) != null && ytVar.isPlaying()) {
                    return;
                }
            }
            this.p.c();
        }
    }

    public final void c0() {
        c30 c30Var;
        String str;
        if (this.W0 == null || (c30Var = this.b1) == null || !c30Var.F0) {
            return;
        }
        boolean z = this.Q0;
        String str2 = (z && this.R0) ? this.P0 : null;
        int i = (!z || this.R0) ? 0 : 1989;
        boolean q = j20.q(this.V0);
        boolean z2 = ((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(this.V0, "rectime"), true);
        if (j20.e(this.V0) && ((SharedPreferences) TapeeApp.v.q).getBoolean("camcorder_title", false)) {
            String P = iv0.P(((SharedPreferences) TapeeApp.v.q).getString("camcorder_title_text", null));
            if (P == null) {
                P = "Home Video";
            }
            str = P;
        } else {
            str = null;
        }
        iv0 iv0Var = this.W0;
        String y = TapeeApp.v.y();
        String x = TapeeApp.v.x();
        String e = ev.e(ag1.c(((SharedPreferences) TapeeApp.v.q).getString("camcorder_title_edge", "outline")));
        iv0Var.getClass();
        yf1 d = ag1.d(y);
        if (d != iv0Var.k) {
            iv0Var.k = d;
            iv0Var.n = null;
        }
        iv0Var.l = ag1.a(x);
        iv0Var.G0 = ag1.c(e);
        this.W0.g0 = dy0.j(this.V0);
        if (this.I0) {
            iv0 iv0Var2 = this.W0;
            int S = oi1.S(this.B1.getWidth(), this.B1.getHeight(), 30);
            if (S <= 0) {
                iv0Var2.getClass();
            } else if (S != iv0Var2.B0) {
                iv0Var2.B0 = S;
                iv0Var2.C0 = -1;
            }
            this.W0.L(this.B1.getWidth(), this.B1.getHeight(), q, z2, str2, i, str);
            return;
        }
        Size K = af.K(this.w1, this.z1 ? 0.5625f : this.A1);
        Range range = this.S0;
        int intValue = range != null ? ((Integer) range.getUpper()).intValue() : 30;
        iv0 iv0Var3 = this.W0;
        int S2 = oi1.S(K.getWidth(), K.getHeight(), intValue);
        if (S2 <= 0) {
            iv0Var3.getClass();
        } else if (S2 != iv0Var3.B0) {
            iv0Var3.B0 = S2;
            iv0Var3.C0 = -1;
        }
        this.W0.L(K.getWidth(), K.getHeight(), q, z2, str2, i, str);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o00 o00Var;
        if (motionEvent.getActionMasked() == 0 && (o00Var = this.C0) != null) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            Rect rect = o00Var.E;
            if (o00Var.D && !o00Var.b.c() && (!o00Var.d.getGlobalVisibleRect(rect) || !rect.contains(Math.round(rawX), Math.round(rawY)))) {
                o00Var.a(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(ze1 ze1Var) {
        if (ze1Var == null) {
            return;
        }
        e(ze1Var.Y);
        this.o1.c(ze1Var);
    }

    public final void e0() {
        if (isFinishing() || isDestroyed() || J() || this.R.getVisibility() == 0) {
            return;
        }
        this.P1 = this.O1;
        l0(true);
        this.S.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.S.animate().alpha(1.0f).setDuration(250L);
        (this.M.getVisibility() == 0 ? this.M : this.O).setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.R.getViewTreeObserver().addOnPreDrawListener(new ao(this, 1));
    }

    public final void f(View view, boolean z) {
        float f;
        float f2;
        int min;
        int paddingRight;
        int height;
        int paddingBottom;
        if (this.t0 == null) {
            return;
        }
        View findViewById = findViewById(R.id.render_view2);
        if (view == null || findViewById.getWidth() <= 0 || findViewById.getHeight() <= 0) {
            f = 0.0f;
            f2 = 0.0f;
        } else {
            View view2 = this.t0;
            float paddingLeft = view2.getPaddingLeft();
            boolean z2 = this.L == 2;
            if (z2) {
                min = view2.getWidth();
                paddingRight = view2.getPaddingRight();
            } else {
                min = Math.min(view2.getWidth(), view.getLeft() - view2.getLeft());
                paddingRight = view2.getPaddingRight();
            }
            float f3 = min - paddingRight;
            float paddingTop = view2.getPaddingTop();
            if (z2) {
                height = Math.min(view2.getHeight(), view.getTop() - view2.getTop());
                paddingBottom = view2.getPaddingBottom();
            } else {
                height = view2.getHeight();
                paddingBottom = view2.getPaddingBottom();
            }
            float f4 = height - paddingBottom;
            float min2 = Math.min(1.0f, Math.min((f3 - paddingLeft) / findViewById.getWidth(), (f4 - paddingTop) / findViewById.getHeight()));
            r1 = min2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? min2 : 1.0f;
            f = ((paddingLeft + f3) / 2.0f) - (((findViewById.getRight() + findViewById.getLeft()) / 2.0f) * r1);
            f2 = ((paddingTop + f4) / 2.0f) - (((findViewById.getBottom() + findViewById.getTop()) / 2.0f) * r1);
        }
        this.t0.setPivotX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.t0.setPivotY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.t0.animate().cancel();
        View view3 = this.t0;
        if (z) {
            view3.animate().scaleX(r1).scaleY(r1).translationX(f).translationY(f2).setDuration(220L).setInterpolator(new DecelerateInterpolator(1.6f)).withEndAction(null);
            return;
        }
        view3.setScaleX(r1);
        this.t0.setScaleY(r1);
        this.t0.setTranslationX(f);
        this.t0.setTranslationY(f2);
    }

    public final boolean f0(Runnable runnable) {
        try {
            this.u1.execute(runnable);
            return true;
        } catch (RejectedExecutionException unused) {
            return false;
        }
    }

    public final void g() {
        if (this.x1 == null) {
            return;
        }
        boolean z = ((SharedPreferences) TapeeApp.v.q).getBoolean("auto_orientation", true);
        g21 g21Var = this.x1;
        if (!z) {
            ((f21) g21Var.e).disable();
            this.x1.a(false);
        } else {
            f21 f21Var = (f21) g21Var.e;
            if (f21Var.canDetectOrientation()) {
                f21Var.enable();
            }
        }
    }

    public final void g0(long j) {
        Handler handler = this.r1;
        bf bfVar = this.X;
        handler.removeCallbacks(bfVar);
        this.W = true;
        handler.postDelayed(bfVar, j);
    }

    public final void h(final boolean z) {
        this.z1 = z;
        i(z);
        if (this.o1 == null || this.I0) {
            return;
        }
        this.p.e(z ? 0.5625f : this.A1);
        final af O = O();
        if (O != null) {
            O.U(x());
            final float f = z ? 0.5625f : this.A1;
            if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                Runnable runnable = new Runnable() { // from class: te
                    @Override // java.lang.Runnable
                    public final void run() {
                        af afVar = af.this;
                        afVar.h0 = z;
                        afVar.g0 = f;
                        afVar.R();
                        afVar.H();
                        afVar.F();
                        if (afVar.F) {
                            afVar.u();
                            afVar.F = false;
                        }
                    }
                };
                synchronized (O.G) {
                    O.G.add(runnable);
                }
            }
        }
        c0();
        this.p.f(z ? 3 : 0);
        this.p.requestLayout();
        this.p.c();
    }

    public final void h0(boolean z) {
        af O;
        if (this.I0 || this.o1 == null || (O = O()) == null) {
            return;
        }
        CameraCaptureSession cameraCaptureSession = O.r0;
        CaptureRequest.Builder builder = O.o0;
        if (cameraCaptureSession == null) {
            return;
        }
        try {
            if (z) {
                cameraCaptureSession.stopRepeating();
            } else if (builder != null) {
                cameraCaptureSession.setRepeatingRequest(builder.build(), O.o1, O.m0);
            }
        } catch (CameraAccessException | RuntimeException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final void i(boolean z) {
        int i;
        if (this.J == null) {
            return;
        }
        int i2 = N() ? 2 : z ? 1 : 0;
        if (i2 == this.L) {
            return;
        }
        this.L = i2;
        boolean z2 = i2 == 1;
        boolean z3 = i2 == 2;
        int r6 = (z2 || z3) ? 1 : 0;
        this.I.a(this.H);
        if (z2) {
            this.J.a(this.H);
        }
        if (z3) {
            this.K.a(this.H);
        }
        o();
        float f = z2 ? -90.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i3 = 1;
        View[] viewArr = {this.C, this.F, this.A, this.z, this.y, this.Q, this.G, this.B, this.A0};
        for (int i4 = 0; i4 < 9; i4++) {
            viewArr[i4].setRotation(f);
        }
        float f2 = z3 ? 90.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        findViewById(R.id.zoom_pill).setRotation(f2);
        findViewById(R.id.filter_options).setRotation(f2);
        this.x0.setRotation(f2);
        this.y0.setRotation(f2);
        this.z0.setRotation(f2);
        float f3 = r6 != 0 ? -90.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.D.setRotation(f3);
        this.E.setRotation(f3);
        this.o0.setBackgroundResource(z3 ? R.drawable.rec_horizontal : R.drawable.rec);
        this.O.setRotation(f);
        this.M.setRotation(f);
        this.T.setRotation(f);
        this.h0.setRotation(f);
        ((QuarterTurnFrame) findViewById(R.id.processing_frame)).setTurn(f);
        ((QuarterTurnFrame) findViewById(R.id.video_player_frame)).setTurn(f);
        ((QuarterTurnFrame) findViewById(R.id.record_limit_frame)).setTurn(f);
        ((QuarterTurnFrame) findViewById(R.id.amount_hint_frame)).setTurn(f);
        o00 o00Var = this.C0;
        ProCtaButton proCtaButton = o00Var.p;
        o00Var.t = r6 != 0;
        LinearLayout linearLayout = (LinearLayout) o00Var.m;
        linearLayout.setOrientation(r6);
        linearLayout.setGravity(r6 != 0 ? 1 : 16);
        o00Var.q.setGravity(r6 != 0 ? 17 : 8388611);
        float f4 = o00Var.a.getResources().getDisplayMetrics().density;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) proCtaButton.getLayoutParams();
        layoutParams.setMarginStart(r6 != 0 ? 0 : Math.round(14.0f * f4));
        layoutParams.topMargin = r6 != 0 ? Math.round(f4 * 10.0f) : 0;
        proCtaButton.setLayoutParams(layoutParams);
        if (this.R.getVisibility() == 0) {
            s(false);
        }
        ((QuarterTurnFrame) findViewById(R.id.filter_panel_frame)).setTurn(f);
        ((QuarterTurnFrame) findViewById(R.id.filter_options_frame)).setTurn(f);
        ((QuarterTurnFrame) findViewById(R.id.dialog_layer)).setTurn(f);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.dialog_layer);
        int i5 = 0;
        while (i5 < viewGroup.getChildCount()) {
            Object tag = viewGroup.getChildAt(i5).getTag();
            if (tag instanceof nv0) {
                nv0 nv0Var = (nv0) tag;
                View view = nv0Var.b;
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                i = i3;
                layoutParams2.width = nv0Var.b(viewGroup, ((MainActivity) nv0Var.a).L == i ? nv0Var.d : nv0Var.c);
                view.setLayoutParams(layoutParams2);
            } else {
                i = i3;
            }
            i5++;
            i3 = i;
        }
        int i6 = i3;
        ((LinearLayoutManager) this.u0.getLayoutManager()).c1(r6 ^ 1);
        y10 y10Var = this.v0;
        if (r6 != y10Var.i) {
            y10Var.i = r6;
            y10Var.notifyDataSetChanged();
        }
        int round = Math.round(getResources().getDisplayMetrics().density * 10.0f);
        RecyclerView recyclerView = this.u0;
        if (r6 != 0) {
            recyclerView.setPadding(round, 0, round, 0);
        } else {
            recyclerView.setPadding(0, round, 0, round);
        }
        a30 a30Var = this.w0;
        wz wzVar = a30Var.a.B0;
        MainActivity mainActivity = (MainActivity) wzVar.b;
        RecyclerView recyclerView2 = (RecyclerView) wzVar.c;
        e layoutManager = recyclerView2.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || (layoutManager instanceof GridLayoutManager)) {
            i6 = 0;
        }
        if (r6 != i6) {
            recyclerView2.setLayoutManager(r6 != 0 ? new LinearLayoutManager(0) : new GridLayoutManager());
            float f5 = mainActivity.getResources().getDisplayMetrics().density;
            rm0 rm0Var = (rm0) wzVar.e;
            int round2 = r6 != 0 ? Math.round(f5 * 76.0f) : 0;
            if (rm0Var.h != round2) {
                rm0Var.h = round2;
                rm0Var.notifyDataSetChanged();
            }
            if (r6 != 0 && wzVar.a) {
                wzVar.e();
            }
        }
        a30Var.b.setPortrait(r6);
        this.x0.setPortrait(r6);
        this.y0.setPortrait(r6);
        this.z0.setPortrait(r6);
        this.u0.g0(this.U0);
        this.G.setCompact(r6);
        findViewById(R.id.logo).setVisibility(r6 != 0 ? 4 : 0);
        findViewById(R.id.left).setVisibility(r6 != 0 ? 4 : 0);
        j();
    }

    public final void i0(View view, boolean z) {
        view.setEnabled(z);
        view.setAlpha(d0(view));
        if (view == this.A) {
            v0();
        }
    }

    public final void j() {
        ro0 ro0Var;
        ro0 ro0Var2;
        df dfVar;
        ShutterButton shutterButton = this.y;
        if (shutterButton == null) {
            return;
        }
        int i = this.K1;
        boolean z = i == 0;
        boolean z2 = i == 1;
        boolean z3 = i == 2;
        boolean z4 = !this.L1 || this.I0;
        boolean z5 = z || (z3 && !this.I0);
        i0(shutterButton, (z || z2 || z3) && z4);
        i0(this.z, (z || z2) && z4);
        i0(this.D, z5 && z4);
        i0(this.E, z5 && z4);
        i0(this.A, z5 && z4 && (dfVar = this.E0) != null && dfVar.h);
        i0(this.G, (z || (z2 && this.J0)) && z4);
        i0(this.B, z || z2);
        i0(this.F, z && z4);
        i0(this.C, (z || z2) && z4);
        a30 a30Var = this.w0;
        boolean z6 = z || z2;
        a30Var.a.i0(a30Var.b, z6);
        if (!z6) {
            a30Var.m();
        }
        i0(this.x0, (z && z4 && !this.z1) || !(!z2 || (ro0Var = this.F0) == null || ro0Var.f));
        i0(this.y0, z && z4);
        i0(this.z0, (z && z4) || !(!z2 || (ro0Var2 = this.F0) == null || ro0Var2.f));
        i0(this.A0, z || z2);
        x0();
        if ((!z && !z2) || !z4) {
            C(true);
            return;
        }
        AmountHintView amountHintView = this.U;
        if (amountHintView == null || this.W || amountHintView.getVisibility() == 0) {
            return;
        }
        g0(1500L);
    }

    public final void j0(int i) {
        this.K1 = i;
        j();
    }

    public final void k() {
        int i = this.Z;
        if (i < 0) {
            i = this.f1;
        }
        int round = Math.round(this.k1 * this.l1) + i;
        int i2 = 0;
        if (round > 150) {
            round = 150;
        } else if (round < 0) {
            round = 0;
        }
        String str = this.V0;
        c30 c30Var = this.b1;
        fl1 fl1Var = this.c1;
        ze1 ze1Var = this.d1;
        f20 c = j20.c(str);
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (c != null) {
            ArrayList arrayList = c.t;
            int size = arrayList.size();
            while (i2 < size) {
                c20 c20Var = (c20) arrayList.get(i2);
                float f2 = c20Var.e;
                String str2 = c20Var.a;
                float f3 = c20Var.c;
                float f4 = c20Var.b;
                float c2 = f2 > f ? fo.c(f3, f4, (float) Math.pow(round / 100.0d, f2), f4) : c20Var.d ? fo.c(f3, f4, (float) Math.pow(round / 100.0d, 4.5d), f4) : fo.c(f3, f4, round / 100.0f, f4);
                j20.l(c30Var, str2, c2);
                j20.m(fl1Var, str2, c2);
                if (ze1Var != null) {
                    ze1Var.S(str2, c2);
                }
                i2++;
                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        }
        vn1 vn1Var = this.N0;
        float f5 = round / 100.0f;
        vn1Var.getClass();
        if (Float.isNaN(f5)) {
            return;
        }
        vn1Var.b = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f5));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[Catch: all -> 0x004d, LOOP:1: B:24:0x008f->B:25:0x0091, LOOP_END, TryCatch #4 {all -> 0x004d, blocks: (B:7:0x0006, B:9:0x000d, B:11:0x0015, B:14:0x001f, B:15:0x002c, B:23:0x0088, B:25:0x0091, B:27:0x009d, B:28:0x00a4, B:43:0x00c3, B:48:0x004c, B:49:0x0050, B:50:0x006a, B:61:0x00c5, B:62:0x00c6, B:30:0x00a5, B:32:0x00b1, B:34:0x00b5, B:36:0x00bb, B:38:0x00bc, B:39:0x00c1, B:52:0x006b, B:54:0x0074, B:56:0x0087, B:17:0x002d, B:19:0x0036, B:21:0x0049), top: B:6:0x0006, outer: #0, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k0() {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.MainActivity.k0():void");
    }

    public final void l(int i) {
        r0();
        this.M1 = SystemClock.elapsedRealtime() + 1000;
        this.U0 = i;
        String[] strArr = j20.a;
        this.V0 = strArr[i];
        ((SharedPreferences) TapeeApp.v.q).edit().putInt("last_filter", i).apply();
        this.f1 = 200;
        df dfVar = this.E0;
        String str = dfVar != null ? dfVar.c : null;
        Size size = this.w1;
        f20 c = j20.c(this.V0);
        int i2 = c == null ? 60 : c.j;
        Boolean bool = hf.a;
        Range n = (str == null || i2 <= 0) ? null : hf.n(Math.min(i2, 60), hf.j(this, str, size));
        if (n != null) {
            String string = ((SharedPreferences) TapeeApp.v.q).getString("camera_framerate", null);
            if (!n.equals(string != null ? hf.o(string) : null)) {
                hf.p(n);
            }
            if (!n.equals(this.S0)) {
                this.S0 = n;
                af O = O();
                if (O != null) {
                    O.X(n);
                }
                x0();
            }
        }
        if (this.E0.a()) {
            this.g1 = true;
            this.h1 = true;
            Handler handler = this.r1;
            bf bfVar = this.i1;
            handler.removeCallbacks(bfVar);
            handler.postDelayed(bfVar, this.E0.l ? 1500L : 350L);
        } else {
            k0();
            p0();
        }
        o0(j20.b[this.U0]);
        C(false);
        g0(1200L);
        y10 y10Var = this.v0;
        int i3 = this.U0;
        int i4 = y10Var.h;
        if (i3 != i4) {
            y10Var.h = i3;
            y10Var.notifyItemChanged(i4);
            y10Var.notifyItemChanged(i3);
        }
        TapeeApp.u.b(tg1.i("filter_id", strArr[this.U0]), "filter_changed");
    }

    public final void l0(boolean z) {
        int i = z ? 0 : 8;
        this.R.animate().cancel();
        this.S.animate().cancel();
        this.R.setAlpha(1.0f);
        this.S.setAlpha(1.0f);
        View[] viewArr = {this.O, this.M};
        for (int i2 = 0; i2 < 2; i2++) {
            View view = viewArr[i2];
            view.animate().cancel();
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            if (!this.P1) {
                view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        this.R.setVisibility(i);
        this.S.setVisibility(i);
    }

    public final void m() {
        Uri uri;
        if (I()) {
            return;
        }
        if (!this.E1 && !this.I0) {
            P();
            x0();
            return;
        }
        P();
        if (this.I0) {
            ro0 ro0Var = this.F0;
            MainActivity mainActivity = ro0Var.a;
            if (mainActivity.I0 && (uri = ro0Var.b) != null) {
                if (mainActivity.J0) {
                    ro0Var.i(uri, null);
                } else {
                    ro0Var.g(uri, null);
                }
            }
        } else {
            W();
        }
        x0();
    }

    public final void m0() {
        wz wzVar = this.B0;
        if (wzVar != null) {
            wm0 wm0Var = (wm0) wzVar.d;
            wm0Var.j++;
            wm0Var.f = null;
            wm0Var.d.clear();
            if (wm0Var.g) {
                wm0Var.d();
            }
        }
        k0();
        u();
        h21 h21Var = this.o1;
        t00 t00Var = h21Var.g;
        if (t00Var instanceof af) {
            this.p1 = (af) t00Var;
        }
        ArrayList arrayList = h21Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g90 g90Var = (g90) obj;
            if (g90Var instanceof o01) {
                this.q1 = (o01) g90Var;
            }
        }
        this.q1.d0 = new kn0(this);
    }

    public final void n(boolean z) {
        this.D1 = z;
        if (N()) {
            z = false;
        }
        this.z1 = z;
        i(z);
        this.p.f(z ? 3 : 0);
        this.p.requestLayout();
    }

    public final void n0(boolean z) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.m0 = z;
        if (z) {
            boolean L = L();
            this.i0.setText("Camera access needed");
            this.j0.setText(L ? "Turn on Camera and Microphone in Settings > Permissions to record." : "Tapee needs the camera and microphone to record.");
            this.k0.setText(L ? "Open settings" : "Allow access");
        } else {
            this.i0.setText("Camera unavailable");
            this.j0.setText("Another app may be using the camera. Close it and try again.");
            this.k0.setText("Try again");
        }
        this.l0.setVisibility(8);
        this.h0.setVisibility(0);
    }

    public final void o() {
        int i;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (this.I == null || (i = displayMetrics.widthPixels) <= 0 || displayMetrics.heightPixels <= 0) {
            return;
        }
        float f = displayMetrics.density * 200.0f;
        float max = Math.max(this.Y0, f / i);
        float max2 = Math.max(this.Z0, f / displayMetrics.widthPixels);
        float max3 = Math.max(this.a1, f / displayMetrics.heightPixels);
        this.I.i(R.id.filter_options_frame).d.d0 = max;
        this.J.i(R.id.filter_options_frame).d.d0 = max2;
        this.K.i(R.id.filter_options_frame).d.e0 = max3;
        View findViewById = findViewById(R.id.filter_options_frame);
        dm dmVar = (dm) findViewById.getLayoutParams();
        int i2 = this.L;
        if (i2 != 2) {
            if (i2 == 1) {
                max = max2;
            }
            if (dmVar.R == max) {
                return;
            } else {
                dmVar.R = max;
            }
        } else if (dmVar.S == max3) {
            return;
        } else {
            dmVar.S = max3;
        }
        findViewById.setLayoutParams(dmVar);
    }

    public final void o0(String str) {
        Handler handler = this.r1;
        bf bfVar = this.R1;
        handler.removeCallbacks(bfVar);
        this.P1 = false;
        this.O1 = true;
        this.Q1 = SystemClock.elapsedRealtime() + 1000;
        this.T.animate().cancel();
        this.d0.setText(str);
        boolean z = Arrays.asList(j20.d).contains(this.V0) && !fz.b(this.V0);
        this.e0.setVisibility(z ? 0 : 8);
        if (z) {
            TwinkleStar twinkleStar = this.f0;
            Objects.requireNonNull(twinkleStar);
            twinkleStar.postDelayed(new o4(twinkleStar, 19), 160L);
        }
        this.T.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.T.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.T.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.T.setScaleX(0.92f);
        this.T.setScaleY(0.92f);
        this.T.setVisibility(0);
        this.T.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new DecelerateInterpolator());
        handler.postDelayed(bfVar, 1000L);
    }

    @Override // defpackage.m60, defpackage.qk, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ro0 ro0Var = this.F0;
        MainActivity mainActivity = ro0Var.a;
        if (i != 560) {
            return;
        }
        if (i2 == -1) {
            mainActivity.I0 = true;
            ro0Var.h(intent != null ? intent.getData() : null, null);
        } else if (i2 == 0) {
            TapeeApp.u.b(null, "import_cancelled");
            mainActivity.I0 = false;
        }
    }

    @Override // defpackage.g7, defpackage.qk, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o();
        if (this.I0) {
            if (this.z1 != (this.D1 && !N())) {
                n(this.D1);
            }
        }
        i(this.z1);
        if (this.E1 && !this.I0 && this.h0.getVisibility() == 0 && !this.m0) {
            D();
            W();
            return;
        }
        if (this.o1 == null || this.I0) {
            SurfaceFitView surfaceFitView = this.p;
            if (surfaceFitView != null) {
                surfaceFitView.requestLayout();
                return;
            }
            return;
        }
        if (I()) {
            af O = O();
            if (O != null) {
                O.U(x());
            }
        } else {
            boolean z = this.z1;
            if (z && configuration.orientation == 1) {
                this.x1.a(false);
            } else {
                h(z);
            }
        }
        this.p.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x05d7, code lost:
    
        if (r6 >= r13.length) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x06d5, code lost:
    
        if (r5.contains(r4) != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05bf A[SYNTHETIC] */
    @Override // defpackage.m60, defpackage.qk, defpackage.pk, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r32) {
        /*
            Method dump skipped, instructions count: 2601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.MainActivity.onCreate(android.os.Bundle):void");
    }

    @Override // defpackage.g7, defpackage.m60, android.app.Activity
    public final void onDestroy() {
        HashSet hashSet = this.v1;
        View view = this.t0;
        if (view != null) {
            view.animate().cancel();
        }
        if (!this.I0) {
            a0();
        }
        o01 o01Var = this.q1;
        if (o01Var != null && o01Var.D()) {
            this.q1.E();
            zzbtp zzbtpVar = z4.a;
            if (fz.e() && z4.c) {
                z4.g(getApplicationContext());
            }
            runOnUiThread(new bf(this, 15));
            this.o0.setVisibility(8);
        }
        bi1 bi1Var = this.G0;
        int i = 0;
        if (bi1Var != null) {
            bi1Var.d = -1;
            bi1Var.c = false;
            bi1Var.e = false;
            bi1Var.f = false;
            bi1Var.g = false;
            ii1 ii1Var = bi1Var.h;
            if (ii1Var != null) {
                ii1Var.w.animate().cancel();
                ii1Var.setClickable(false);
                ci1 ci1Var = new ci1(ii1Var, i);
                if (ii1Var.O && ii1Var.isAttachedToWindow()) {
                    ii1Var.v.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(150L).start();
                    ii1Var.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(150L).withEndAction(ci1Var).start();
                } else {
                    ci1Var.run();
                }
                bi1Var.h = null;
            }
        }
        this.r1.removeCallbacksAndMessages(null);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = bp0.a;
            if (str != null) {
                bp0.c.execute(new p4(14, getApplicationContext(), str));
            }
        }
        hashSet.clear();
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            this.j1 = null;
            valueAnimator.cancel();
        }
        o00 o00Var = this.C0;
        o00Var.c.removeCallbacks(o00Var.w);
        this.p0.removeCallbacks(this.q0);
        this.D0.d();
        wm0 wm0Var = (wm0) this.B0.d;
        wm0Var.g = false;
        wm0Var.c.removeCallbacks(wm0Var.k);
        wm0Var.f = null;
        wm0Var.d.clear();
        this.u1.shutdown();
        iv0 iv0Var = this.W0;
        if (iv0Var != null) {
            iv0Var.K();
            this.W0 = null;
        }
        super.onDestroy();
        PiracyChecker piracyChecker = this.C1;
        PiracyCheckerDialog piracyCheckerDialog = piracyChecker.n;
        if (piracyCheckerDialog != null) {
            piracyCheckerDialog.L(false, false);
        }
        piracyChecker.n = null;
        piracyChecker.a();
        piracyChecker.o = null;
    }

    @Override // defpackage.qk, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        y0(intent);
    }

    @Override // defpackage.m60, android.app.Activity
    public final void onPause() {
        g21 g21Var = this.x1;
        if (g21Var != null) {
            ((f21) g21Var.e).disable();
        }
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            this.j1 = null;
            valueAnimator.end();
        }
        this.D0.a();
        C(true);
        this.r1.removeCallbacks(this.x);
        this.E1 = false;
        DisplayManager displayManager = (DisplayManager) getSystemService("display");
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.t1);
        }
        ar0 ar0Var = this.e1;
        if (ar0Var != null) {
            ar0Var.a(false);
            ar0Var.b(false);
            this.k1 = 0;
        }
        iv0 iv0Var = this.W0;
        if (iv0Var != null) {
            iv0Var.R(false);
            this.W0.Q(false);
        }
        wm0 wm0Var = (wm0) this.B0.d;
        wm0Var.g = false;
        wm0Var.c.removeCallbacks(wm0Var.k);
        o01 o01Var = this.q1;
        if (o01Var != null && o01Var.D()) {
            this.q1.E();
            zzbtp zzbtpVar = z4.a;
            if (fz.e() && z4.c) {
                z4.g(getApplicationContext());
            }
            runOnUiThread(new bf(this, 15));
            this.o0.setVisibility(8);
        }
        this.y1 = false;
        super.onPause();
        if (!this.I0) {
            a0();
        } else if (this.J0) {
            Y();
        }
    }

    @Override // defpackage.m60, android.app.Activity
    public final void onResume() {
        Handler handler = this.r1;
        P();
        super.onResume();
        this.E1 = true;
        DisplayManager displayManager = (DisplayManager) getSystemService("display");
        if (displayManager != null) {
            this.s1 = x();
            displayManager.registerDisplayListener(this.t1, handler);
        }
        q();
        C0();
        iv0 iv0Var = this.W0;
        if (iv0Var != null) {
            iv0Var.Q(true);
        }
        wz wzVar = this.B0;
        if (wzVar.a) {
            wm0 wm0Var = (wm0) wzVar.d;
            wm0Var.g = true;
            if (wm0Var.f == null) {
                wm0Var.d();
            } else {
                wm0Var.b();
            }
        }
        try {
            if (this.L0 != null && !I()) {
                Uri uri = this.L0;
                this.L0 = null;
                ro0 ro0Var = this.F0;
                String str = this.M0;
                ro0Var.getClass();
                TapeeApp.u.b(null, "import_from_share");
                MainActivity mainActivity = ro0Var.a;
                if (!mainActivity.I0) {
                    mainActivity.K0 = mainActivity.H0;
                }
                mainActivity.I0 = true;
                mainActivity.a0();
                ro0Var.h(uri, str);
            }
            if (this.I0) {
                boolean z = this.F0.f;
                g21 g21Var = this.x1;
                if (!z) {
                    if (g21Var != null) {
                        ((f21) g21Var.e).disable();
                        g21 g21Var2 = this.x1;
                        g21Var2.b = false;
                        g21Var2.a = -1L;
                    }
                    this.F0.n();
                    if (this.J0) {
                        Y();
                    } else {
                        this.p.c();
                    }
                    m0();
                } else if (g21Var != null) {
                    ((f21) g21Var.e).disable();
                    g21 g21Var3 = this.x1;
                    g21Var3.b = false;
                    g21Var3.a = -1L;
                }
            } else {
                s0(10, this.m1);
                if (OnboardingActivity.l(this)) {
                    if (this.m0) {
                        D();
                    }
                    W();
                } else {
                    n0(true);
                }
                if (!TapeeApp.v.G()) {
                    g();
                }
            }
            boolean z2 = z4.p;
            z4.p = false;
            if (!z2 || this.G0.c || TapeeApp.v.G()) {
                return;
            }
            handler.postDelayed(new bf(this, 11), 1200L);
        } catch (Exception e) {
            oi1.L("MainActivity", "onResume fallita", e);
            kr1.I(this, "Something went wrong, try reopening the camera", true);
        }
    }

    @Override // defpackage.qk, defpackage.pk, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("currentFilterIndex", this.U0);
        bundle.putString("currentFilter", this.V0);
        bundle.putBoolean("isVideo", this.H0);
    }

    @Override // defpackage.g7, defpackage.m60, android.app.Activity
    public final void onStart() {
        super.onStart();
        gc gcVar = TapeeApp.t;
        gcVar.getClass();
        ArrayList arrayList = gcVar.e;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        bf bfVar = this.T1;
        fz.c = bfVar;
        if (bfVar != null && fz.d) {
            fz.d = false;
            fz.b.post(bfVar);
        }
        qv0.b(this);
    }

    @Override // defpackage.g7, defpackage.m60, android.app.Activity
    public final void onStop() {
        super.onStop();
        gc gcVar = TapeeApp.t;
        gcVar.getClass();
        gcVar.e.remove(this);
        if (fz.c == this.T1) {
            fz.c = null;
        }
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z) {
        super.onTopResumedActivityChanged(z);
        if (!z || this.I0 || this.h0.getVisibility() != 0 || this.m0) {
            return;
        }
        D();
        W();
    }

    public final void p() {
        if (this.g1 || this.h1) {
            Handler handler = this.r1;
            bf bfVar = this.i1;
            handler.removeCallbacks(bfVar);
            if (isFinishing() || isDestroyed()) {
                return;
            }
            if (I()) {
                handler.postDelayed(bfVar, 500L);
                return;
            }
            boolean z = this.h1;
            boolean z2 = this.g1;
            this.h1 = false;
            this.g1 = false;
            if (this.o1 == null) {
                return;
            }
            if (z) {
                k0();
            }
            if (z2) {
                p0();
            }
        }
    }

    public final void p0() {
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            this.j1 = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(200, 20);
        ofInt.setDuration(400L);
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new wb(this, 2));
        this.j1 = ofInt;
        ofInt.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r0.c == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (defpackage.j20.b(r4.V0) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            r4 = this;
            ar0 r0 = r4.e1
            if (r0 != 0) goto L5
            goto L4a
        L5:
            boolean r0 = r4.E1
            r1 = 0
            if (r0 == 0) goto L40
            io1 r0 = com.owner.tapee.TapeeApp.v
            java.lang.Object r0 = r0.q
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0
            java.lang.String r2 = "shake_amount"
            r3 = 1
            boolean r0 = r0.getBoolean(r2, r3)
            if (r0 == 0) goto L40
            io1 r0 = com.owner.tapee.TapeeApp.v
            boolean r0 = r0.G()
            if (r0 != 0) goto L40
            bi1 r0 = r4.G0
            if (r0 == 0) goto L29
            boolean r0 = r0.c
            if (r0 != 0) goto L40
        L29:
            io1 r0 = com.owner.tapee.TapeeApp.v
            java.lang.Object r0 = r0.q
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0
            java.lang.String r2 = "amount_hint_count"
            int r0 = r0.getInt(r2, r1)
            if (r0 < r3) goto L40
            java.lang.String r0 = r4.V0
            boolean r0 = defpackage.j20.b(r0)
            if (r0 == 0) goto L40
            goto L41
        L40:
            r3 = r1
        L41:
            ar0 r0 = r4.e1
            r0.a(r3)
            if (r3 != 0) goto L4a
            r4.k1 = r1
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.MainActivity.q():void");
    }

    public final void q0() {
        e20 e20Var;
        this.r1.removeCallbacks(this.x);
        if (this.w) {
            return;
        }
        if (this.b1 == null && this.c1 == null) {
            return;
        }
        f20 c = j20.c(this.V0);
        if ((c == null ? 1 : c.m) != 2) {
            return;
        }
        this.w = true;
        String str = this.V0;
        ze1 ze1Var = this.d1;
        f20 c2 = j20.c(str);
        if (c2 != null && (e20Var = c2.r) != null) {
            e20Var.b(ze1Var);
        }
        b0();
    }

    public final void r() {
        final int i;
        int i2;
        f20 c;
        String str = this.V0;
        if (!j20.h(str) || (c = j20.c(str)) == null || (i = c.l) == 0) {
            i = 1;
        }
        String str2 = this.V0;
        f20 c2 = j20.c(str2);
        if (c2 == null || (i2 = c2.l) == 0) {
            i2 = 1;
        }
        final boolean z = (i2 == 2) && j20.h(str2) && ((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str2, "zoom_audio"), true);
        vn1 vn1Var = this.N0;
        vn1Var.getClass();
        vn1Var.a = i == 0 ? 1 : i;
        vn1 vn1Var2 = this.N0;
        vn1Var2.c = z;
        if (!z) {
            vn1Var2.d = 0;
        }
        if (i != 1) {
            f0(new Runnable() { // from class: gn0
                @Override // java.lang.Runnable
                public final void run() {
                    byte[] bArr = MainActivity.U1;
                    int i3 = i;
                    if (i3 == 3) {
                        fc1.f(Math.max(8000, 44100));
                    }
                    if (i3 == 1 || !z) {
                        return;
                    }
                    ts1.d(Math.max(8000, 44100));
                }
            });
        }
    }

    public final void r0() {
        this.a0 = false;
        if (this.b0) {
            this.b0 = false;
            j20.j(this.V0, this.b1, this.c1, this.d1);
            b0();
        }
        if (this.Z < 0) {
            return;
        }
        this.Z = -1;
        k();
        b0();
    }

    public final void s(boolean z) {
        View view = this.M.getVisibility() == 0 ? this.M : this.O;
        boolean z2 = this.P1 && this.O1;
        float f = getResources().getDisplayMetrics().density;
        float f2 = 10.0f * f;
        float height = z2 ? ((view == this.O ? this.P.getHeight() : view.getHeight()) + f2) / 2.0f : 0.0f;
        float height2 = z2 ? (this.T.getHeight() + f2) / 2.0f : 0.0f;
        double radians = Math.toRadians(view.getRotation());
        float f3 = (float) (-Math.sin(radians));
        float cos = (float) Math.cos(radians);
        if (z) {
            if (z2) {
                float f4 = -height;
                this.T.animate().translationX(f4 * f3).translationY(f4 * cos).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(new DecelerateInterpolator(2.0f));
            }
            float f5 = (f * 28.0f) + height2;
            view.setTranslationX(f5 * f3);
            view.setTranslationY(f5 * cos);
            view.setScaleX(0.85f);
            view.setScaleY(0.85f);
            view.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            view.animate().translationX(f3 * height2).translationY(height2 * cos).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(z2 ? 120L : 0L).setDuration(380L).setInterpolator(new OvershootInterpolator(1.2f));
            return;
        }
        view.animate().cancel();
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(height2 * f3);
        view.setTranslationY(height2 * cos);
        if (z2) {
            this.T.animate().cancel();
            this.T.setAlpha(1.0f);
            this.T.setScaleX(1.0f);
            this.T.setScaleY(1.0f);
            float f6 = -height;
            this.T.setTranslationX(f3 * f6);
            this.T.setTranslationY(f6 * cos);
        }
    }

    public final void s0(int i, String str) {
        runOnUiThread(new bn0(this, (i == 1 || i == 2) && str != null, str, i, 0));
    }

    public final void t(View view, final Runnable runnable) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: dn0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                MainActivity mainActivity = MainActivity.this;
                bi1 bi1Var = mainActivity.G0;
                if (bi1Var.c && (view2 != mainActivity.B || !bi1Var.b())) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    view2.setAlpha(0.3f);
                    return true;
                }
                if (actionMasked == 1) {
                    if (mainActivity.K(view2, motionEvent)) {
                        view2.performHapticFeedback(1);
                        runnable.run();
                    }
                    view2.setAlpha(MainActivity.d0(view2));
                    return true;
                }
                if (actionMasked == 2) {
                    view2.setAlpha(mainActivity.K(view2, motionEvent) ? 0.3f : MainActivity.d0(view2));
                    return true;
                }
                if (actionMasked != 3) {
                    return true;
                }
                view2.setAlpha(MainActivity.d0(view2));
                return true;
            }
        });
        view.setOnClickListener(new hq(7, this, runnable));
    }

    public final void t0() {
        o01 o01Var = this.q1;
        if (o01Var != null) {
            o01Var.E();
        }
        iv0 iv0Var = this.W0;
        if (iv0Var != null) {
            iv0Var.R(false);
        }
        D0();
        Y();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (defpackage.fz.c(r7, r10.b1.a1, r10.V0) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u() {
        /*
            r10 = this;
            java.lang.String r0 = r10.V0
            boolean r0 = defpackage.fz.b(r0)
            r1 = 1
            bf r2 = r10.N1
            android.os.Handler r3 = r10.r1
            r4 = 8
            r5 = 0
            if (r0 == 0) goto L61
            c30 r6 = r10.b1
            if (r6 == 0) goto L2d
            n8 r7 = r6.c1
            if (r7 == 0) goto L19
            goto L21
        L19:
            java.lang.String r7 = r6.E0
            n8 r6 = r6.a1
            n8 r7 = defpackage.xm0.a(r7, r6)
        L21:
            c30 r6 = r10.b1
            n8 r6 = r6.a1
            java.lang.String r8 = r10.V0
            boolean r6 = defpackage.fz.c(r7, r6, r8)
            if (r6 == 0) goto L61
        L2d:
            r3.removeCallbacks(r2)
            boolean r0 = r10.O1
            if (r0 == 0) goto L45
            boolean r0 = r10.P1
            if (r0 != 0) goto L42
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r6 = r10.Q1
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto L45
        L42:
            r10.E()
        L45:
            r10.l0(r5)
            android.view.View r0 = r10.Q
            r0.setVisibility(r4)
            com.owner.tapee.Controls.AmountHintView r0 = r10.U
            if (r0 == 0) goto L60
            boolean r2 = r10.W
            if (r2 != 0) goto L60
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L60
            r2 = 600(0x258, double:2.964E-321)
            r10.g0(r2)
        L60:
            return r1
        L61:
            long r6 = r10.M1
            long r8 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r8
            r3.removeCallbacks(r2)
            r8 = 0
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 <= 0) goto L78
            r10.l0(r5)
            r3.postDelayed(r2, r6)
            goto L88
        L78:
            boolean r2 = r10.O1
            if (r2 == 0) goto L85
            androidx.constraintlayout.widget.ConstraintLayout r2 = r10.R
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L85
            goto L89
        L85:
            r10.l0(r1)
        L88:
            r1 = r5
        L89:
            r2 = -872415232(0xffffffffcc000000, float:-3.3554432E7)
            if (r0 != 0) goto Lb0
            java.lang.String[] r0 = defpackage.j20.c
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.lang.String r3 = r10.V0
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto Lb0
            android.view.View r0 = r10.O
            r0.setVisibility(r4)
            android.view.View r0 = r10.M
            r0.setVisibility(r5)
            android.view.View r0 = r10.S
            r0.setBackgroundColor(r2)
            android.view.View r0 = r10.Q
            r0.setVisibility(r4)
            goto Lc4
        Lb0:
            android.view.View r0 = r10.O
            r0.setVisibility(r5)
            android.view.View r0 = r10.M
            r0.setVisibility(r4)
            android.view.View r0 = r10.S
            r0.setBackgroundColor(r2)
            android.view.View r0 = r10.Q
            r0.setVisibility(r5)
        Lc4:
            if (r1 == 0) goto Lc9
            r10.e0()
        Lc9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.MainActivity.u():boolean");
    }

    public final void u0(am1 am1Var) {
        tn1 tn1Var = this.O0;
        if (tn1Var != null) {
            tn1Var.d = false;
            AudioTrack audioTrack = tn1Var.f;
            if (audioTrack != null) {
                try {
                    audioTrack.pause();
                    audioTrack.flush();
                } catch (IllegalStateException unused) {
                }
            }
            Thread thread = tn1Var.e;
            if (thread != null) {
                thread.interrupt();
                tn1Var.e = null;
            }
            this.O0 = null;
        }
        if (am1Var != null) {
            am1Var.j0 = 1.0f;
            am1Var.k0 = 1.0f;
            yt ytVar = am1Var.W;
            if (ytVar != null) {
                ytVar.setVolume(1.0f, 1.0f);
            }
        }
    }

    public final void v() {
        TapeeApp.u.b(null, "close_imported");
        ro0 ro0Var = this.F0;
        ro0Var.e++;
        ro0Var.f = false;
        this.I0 = false;
        this.J0 = false;
        runOnUiThread(new fn0(this, 0));
        W();
        if (TapeeApp.v.G()) {
            return;
        }
        g();
    }

    public final void v0() {
        df dfVar = this.E0;
        boolean z = dfVar != null && dfVar.g && this.A.isEnabled();
        this.A.setOn(z);
        this.A.setContentDescription(z ? "Flash on" : "Flash off");
    }

    public final void w0() {
        if (this.A0 == null || this.H == null) {
            return;
        }
        ms[] msVarArr = dy0.a;
        boolean z = !fz.a() && this.L == 0;
        if (z && this.H.getHeight() > 0) {
            float f = getResources().getDisplayMetrics().density;
            z = ((float) ((this.H.getHeight() - this.H.getPaddingTop()) - this.H.getPaddingBottom())) >= (((float) (this.A0.getMeasuredHeight() > 0 ? this.A0.getMeasuredHeight() : Math.round(48.0f * f))) / 2.0f) + (f * 320.0f);
        }
        int i = z ? 0 : 8;
        if (this.A0.getVisibility() != i) {
            this.A0.setVisibility(i);
        }
        this.A0.setTwinkle(z && !I());
    }

    public final int x() {
        int rotation;
        Display display;
        if (Build.VERSION.SDK_INT >= 30) {
            display = getDisplay();
            rotation = display != null ? display.getRotation() : 1;
        } else {
            rotation = getWindowManager().getDefaultDisplay().getRotation();
        }
        if (rotation == 0) {
            return 0;
        }
        if (rotation != 2) {
            return rotation != 3 ? 90 : 270;
        }
        return 180;
    }

    public final void x0() {
        QuickPill quickPill = this.x0;
        if (quickPill == null) {
            return;
        }
        this.y0.setVisibility(this.I0 ? 4 : quickPill.getVisibility());
        this.z0.setVisibility(this.x0.getVisibility());
        String D = TapeeApp.v.D();
        boolean equals = "sd".equals(D);
        boolean z = !equals;
        QuickPill quickPill2 = this.z0;
        String b = !equals ? TapeeApp.b(D) : "HD";
        if (!quickPill2.B || !b.equals(quickPill2.z)) {
            quickPill2.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            quickPill2.B = true;
            quickPill2.z = b;
            quickPill2.A = "";
            quickPill2.invalidate();
        }
        this.z0.setOn(z);
        QuickPill quickPill3 = this.z0;
        ms[] msVarArr = dy0.a;
        quickPill3.setTwinkle(!fz.a());
        this.z0.setContentDescription(fz.a() ? "Resolution ".concat(TapeeApp.b(D)) : "HD recording, Tapee Pro");
        w0();
        if (this.I0) {
            String string = ((SharedPreferences) TapeeApp.v.q).getString("imported_media_aspect", "original");
            Size size = this.B1;
            float width = (size == null || size.getHeight() <= 0) ? 1.0f : this.B1.getWidth() / this.B1.getHeight();
            if (this.z1 && width > 1.0f) {
                width = 1.0f / width;
            }
            String r = "original".equals(string) ? "ORIG" : kr1.r(string, getResources().getStringArray(R.array.imported_aspect_entries), getResources().getStringArray(R.array.imported_aspect_values));
            QuickPill quickPill4 = this.x0;
            String str = r.isEmpty() ? "ORIG" : r;
            if (width != quickPill4.y || !str.equals(quickPill4.A)) {
                quickPill4.y = width;
                quickPill4.z = "";
                quickPill4.A = str;
                quickPill4.invalidate();
            }
            this.x0.setContentDescription("Imported media aspect ratio ".concat(r));
        } else {
            float f = this.z1 ? 0.5625f : this.A1;
            String str2 = Math.abs(f - 1.0f) < 0.02f ? "1:1" : Math.abs(f - 1.3333334f) < 0.02f ? "4:3" : Math.abs(f - 1.7777778f) < 0.02f ? "16:9" : Math.abs(f - 0.5625f) < 0.02f ? "9:16" : Math.abs(f - 0.75f) < 0.02f ? "3:4" : f >= 1.0f ? "WIDE" : "TALL";
            QuickPill quickPill5 = this.x0;
            if (f != quickPill5.y || !str2.equals(quickPill5.A)) {
                quickPill5.y = f;
                quickPill5.z = "";
                quickPill5.A = str2;
                quickPill5.invalidate();
            }
            this.x0.setContentDescription("Aspect ratio ".concat(str2));
        }
        Range range = this.S0;
        int intValue = range != null ? ((Integer) range.getUpper()).intValue() : 30;
        QuickPill quickPill6 = this.y0;
        String num = Integer.toString(intValue);
        if (quickPill6.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || quickPill6.B || !num.equals(quickPill6.z) || !"FPS".equals(quickPill6.A)) {
            quickPill6.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            quickPill6.B = false;
            quickPill6.z = num;
            quickPill6.A = "FPS";
            quickPill6.invalidate();
        }
        this.y0.setContentDescription("Frame rate " + intValue + " FPS");
    }

    public final int y() {
        if (M()) {
            return 0;
        }
        return G(this.V0);
    }

    public final void y0(Intent intent) {
        if (intent == null || !"com.owner.tapee.action.IMPORT_MEDIA".equals(intent.getAction()) || intent.getData() == null) {
            return;
        }
        if ((intent.getFlags() & 1048576) != 0) {
            intent.setAction(null);
            return;
        }
        this.L0 = intent.getData();
        this.M0 = intent.getType();
        intent.setAction(null);
    }

    public final void z(int i, boolean z) {
        if (I()) {
            return;
        }
        j0(this.I0 ? 1 : 0);
        Uri uri = this.L0;
        mj0 mj0Var = mj0.t;
        if (uri != null && ((xj0) getLifecycle()).i.compareTo(mj0Var) >= 0) {
            Uri uri2 = this.L0;
            this.L0 = null;
            ro0 ro0Var = this.F0;
            String str = this.M0;
            ro0Var.getClass();
            TapeeApp.u.b(null, "import_from_share");
            MainActivity mainActivity = ro0Var.a;
            if (!mainActivity.I0) {
                mainActivity.K0 = mainActivity.H0;
            }
            mainActivity.I0 = true;
            mainActivity.a0();
            ro0Var.h(uri2, str);
        }
        D0();
        u();
        if (i == 1 && z) {
            ms[] msVarArr = dy0.a;
            io1 io1Var = TapeeApp.v;
            ms[] msVarArr2 = dy0.a;
            int i2 = 0;
            boolean z2 = false;
            while (i2 < 3) {
                ms msVar = msVarArr2[i2];
                if (io1Var.H((String) msVar.d)) {
                    io1Var.Q((String) msVar.d, false);
                    z2 = true;
                }
                i2++;
                z2 = z2;
            }
            for (String str2 : dy0.i()) {
                if (io1Var.H(str2)) {
                    io1Var.Q(str2, false);
                    z2 = true;
                }
            }
            if (!z2 || fz.a()) {
                return;
            }
            dy0.a();
            P();
            if (this.I0) {
                k0();
            } else if (((xj0) getLifecycle()).i.compareTo(mj0Var) >= 0) {
                W();
            }
        }
    }

    public final void z0() {
        if (this.s0) {
            F();
            return;
        }
        this.s0 = true;
        y10 y10Var = this.v0;
        int i = this.U0;
        int i2 = y10Var.h;
        if (i != i2) {
            y10Var.h = i;
            y10Var.notifyItemChanged(i2);
            y10Var.notifyItemChanged(i);
        }
        this.u0.g0(this.U0);
        this.r0.animate().cancel();
        this.r0.setVisibility(0);
        this.r0.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float[] X = X(24.0f);
        this.r0.setTranslationX(X[0]);
        this.r0.setTranslationY(X[1]);
        this.r0.animate().translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).alpha(1.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator(1.6f)).withEndAction(null);
        f(findViewById(R.id.filter_panel_frame), true);
        this.w0.m();
        this.w0.b.setVisibility(4);
        this.x0.setVisibility(8);
        x0();
    }
}
