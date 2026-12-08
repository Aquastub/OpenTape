package com.owner.tapee.Onboarding;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.internal.ads.zzbtp;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import defpackage.a5;
import defpackage.d3;
import defpackage.e3;
import defpackage.ev;
import defpackage.g7;
import defpackage.hq;
import defpackage.kr1;
import defpackage.mc1;
import defpackage.n4;
import defpackage.o4;
import defpackage.oi1;
import defpackage.p4;
import defpackage.qu0;
import defpackage.ru0;
import defpackage.tg1;
import defpackage.u60;
import defpackage.ur;
import defpackage.us1;
import defpackage.vs;
import defpackage.vu0;
import defpackage.wu0;
import defpackage.z4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class OnboardingActivity extends g7 {
    public static final /* synthetic */ int L = 0;
    public TextView A;
    public View B;
    public TextView C;
    public TextView D;
    public e3 E;
    public boolean I;
    public boolean J;
    public float K;
    public int q;
    public boolean r;
    public LoopingVideoView s;
    public LoopingVideoView t;
    public LoopingVideoView u;
    public BeforeAfterView v;
    public boolean w;
    public View x;
    public View y;
    public TextView z;
    public final ArrayList p = new ArrayList();
    public final ArrayList F = new ArrayList();
    public final HashSet G = new HashSet();
    public final HashSet H = new HashSet();

    public static boolean l(Context context) {
        for (String str : t()) {
            if (kr1.k(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static String n(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < arrayList.size()) {
            if (i > 0) {
                sb.append(i == arrayList.size() + (-1) ? " and " : ", ");
            }
            sb.append((String) arrayList.get(i));
            i++;
        }
        return sb.toString();
    }

    public static void p(Activity activity) {
        try {
            zzbtp zzbtpVar = z4.a;
            z4.o = SystemClock.elapsedRealtime();
            activity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", activity.getPackageName(), null)));
        } catch (Exception e) {
            oi1.L("Permissions", "Impostazioni dell'app non apribili", e);
        }
    }

    public static void q(View view) {
        view.animate().cancel();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.animate().scaleX(1.15f).scaleY(1.15f).setDuration(110L).setInterpolator(new DecelerateInterpolator()).withEndAction(new ur(view, 2)).start();
    }

    public static String[] t() {
        return Build.VERSION.SDK_INT <= 28 ? new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE"} : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
    }

    public static void v(LoopingVideoView loopingVideoView, boolean z) {
        int i;
        if (!z || (i = loopingVideoView.p) == 0) {
            loopingVideoView.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(280L).withEndAction(new o4(loopingVideoView, 21)).start();
            return;
        }
        loopingVideoView.q = true;
        if (i != 0) {
            MediaPlayer mediaPlayer = loopingVideoView.r;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            } else if (loopingVideoView.s != null) {
                loopingVideoView.d();
            }
        }
        if (!loopingVideoView.w || loopingVideoView.r == null) {
            return;
        }
        loopingVideoView.animate().alpha(1.0f).setDuration(280L).start();
    }

    public final void e(int i, String str, String str2) {
        ImageView imageView = (ImageView) findViewById(i);
        wu0 wu0Var = new wu0(str, str2, imageView);
        imageView.setOnClickListener(new hq(9, this, wu0Var));
        this.F.add(wu0Var);
    }

    public final void f() {
        if (this.J) {
            return;
        }
        this.J = true;
        TapeeApp.u.b(tg1.i("result", "granted"), "onboarding_permission");
        g(vu0.PERMISSIONS);
        this.C.postDelayed(new qu0(this, 3), 550L);
    }

    public final void g(vu0 vu0Var) {
        String str;
        this.D.setVisibility(8);
        this.C.animate().cancel();
        this.C.setAlpha(1.0f);
        this.C.setVisibility(0);
        this.B.setVisibility(vu0Var == vu0.PERMISSIONS ? 0 : 8);
        int ordinal = vu0Var.ordinal();
        if (ordinal == 0) {
            this.z.setText("Welcome\nto Tapee");
            this.A.setText("The most realistic vintage camera on Android.");
            k();
            this.C.setText("Continue");
            return;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                return;
            }
            this.z.setText("Edit your\nown footage");
            this.A.setText("Turn any video or photo vintage.");
            k();
            this.C.setText("Continue");
            return;
        }
        r(null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.F;
        int size = arrayList4.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            wu0 wu0Var = (wu0) obj;
            String str2 = wu0Var.a;
            String str3 = wu0Var.b;
            if (kr1.k(this, str2) == 0) {
                z = true;
            } else if (this.H.contains(str2)) {
                arrayList.add(str3);
            } else if (this.G.contains(str2)) {
                arrayList2.add(str3);
            } else {
                arrayList3.add(str3);
            }
        }
        if (!arrayList.isEmpty()) {
            str = "Turn on " + n(arrayList) + " in Settings.";
        } else if (!arrayList2.isEmpty()) {
            str = "Tapee can't film without the " + n(arrayList2) + ".";
        } else if (!z || arrayList3.isEmpty()) {
            str = arrayList3.isEmpty() ? "All set." : Build.VERSION.SDK_INT <= 28 ? "Allow camera, microphone and storage." : "Allow camera and microphone.";
        } else {
            str = "Now allow the " + n(arrayList3) + ".";
        }
        this.z.setText("Ready\nto film?");
        this.A.setText(str);
        k();
        if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
            this.C.setText(arrayList2.isEmpty() ? "Allow access" : "Try again");
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        TextView textView = this.C;
        if (isEmpty) {
            textView.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(120L).withEndAction(new qu0(this, 1)).start();
            return;
        }
        textView.setText("Open settings");
        this.D.setText("Try again");
        this.D.setVisibility(0);
    }

    public final vu0 h() {
        return (vu0) this.p.get(this.q);
    }

    public final void i() {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        if (isDestroyed()) {
            intent.addFlags(268468224);
            getApplicationContext().startActivity(intent);
        } else {
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
        }
    }

    public final void j(LoopingVideoView loopingVideoView, vu0 vu0Var) {
        if (h() == vu0Var) {
            loopingVideoView.animate().alpha(1.0f).setDuration(280L).start();
        }
    }

    public final void k() {
        float f = this.K;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.K = this.z.getTextSize();
        }
        View view = (View) this.z.getParent();
        int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        if (width <= 0) {
            view.post(new p4(16, this, view));
            return;
        }
        Paint paint = new Paint(this.z.getPaint());
        paint.setTextSize(this.K);
        for (String str : this.z.getText().toString().split("\\s+")) {
            f2 = Math.max(f2, paint.measureText(str));
        }
        float f3 = width;
        float f4 = this.K;
        if (f2 > f3) {
            f4 = (f4 * f3) / f2;
        }
        if (this.z.getTextSize() != f4) {
            this.z.setTextSize(0, f4);
        }
    }

    public final boolean m(String str) {
        return kr1.k(this, str) == 0;
    }

    public final void o() {
        OnboardingActivity onboardingActivity;
        int i = this.q;
        int i2 = i + 1;
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        vu0 vu0Var = vu0.PERMISSIONS;
        if (i2 < size && arrayList.get(i2) == vu0Var && l(this)) {
            i2 = i + 2;
        }
        if (i2 < arrayList.size()) {
            u(i2, true);
            return;
        }
        if (this.r) {
            return;
        }
        int indexOf = arrayList.indexOf(vu0Var);
        if (!l(this) && indexOf >= 0) {
            u(indexOf, true);
            return;
        }
        this.r = true;
        ((SharedPreferences) TapeeApp.v.q).edit().putBoolean("onboarding_done", true).apply();
        TapeeApp.u.b(null, "onboarding_complete");
        qu0 qu0Var = new qu0(this, 2);
        boolean z = mc1.a;
        boolean z2 = false;
        if (((SharedPreferences) TapeeApp.v.q).getBoolean("onboarding_paywall_shown", false)) {
            onboardingActivity = this;
        } else {
            onboardingActivity = this;
            z2 = mc1.c(onboardingActivity, "onboarding", new a5(4), null, null, qu0Var);
        }
        if (z2) {
            return;
        }
        onboardingActivity.i();
    }

    @Override // defpackage.m60, defpackage.qk, defpackage.pk, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Shape shape;
        char c;
        super.onCreate(bundle);
        setContentView(com.owner.tapee.R.layout.activity_onboarding);
        vs.e0(this, findViewById(com.owner.tapee.R.id.onb_content));
        this.s = (LoopingVideoView) findViewById(com.owner.tapee.R.id.onb_video_welcome);
        this.t = (LoopingVideoView) findViewById(com.owner.tapee.R.id.onb_video_import);
        this.u = (LoopingVideoView) findViewById(com.owner.tapee.R.id.onb_video_permissions);
        this.v = (BeforeAfterView) findViewById(com.owner.tapee.R.id.onb_compare);
        this.x = findViewById(com.owner.tapee.R.id.onb_text);
        this.y = findViewById(com.owner.tapee.R.id.onb_actions);
        this.z = (TextView) findViewById(com.owner.tapee.R.id.onb_title);
        this.A = (TextView) findViewById(com.owner.tapee.R.id.onb_subtitle);
        this.B = findViewById(com.owner.tapee.R.id.onb_perm_icons);
        this.C = (TextView) findViewById(com.owner.tapee.R.id.onb_cta);
        this.D = (TextView) findViewById(com.owner.tapee.R.id.onb_secondary);
        e(com.owner.tapee.R.id.onb_perm_camera, "android.permission.CAMERA", "camera");
        e(com.owner.tapee.R.id.onb_perm_mic, "android.permission.RECORD_AUDIO", "microphone");
        int i = Build.VERSION.SDK_INT;
        final int i2 = 0;
        if (i <= 28) {
            findViewById(com.owner.tapee.R.id.onb_perm_storage).setVisibility(0);
            e(com.owner.tapee.R.id.onb_perm_storage, "android.permission.WRITE_EXTERNAL_STORAGE", "storage");
        }
        ArrayList arrayList = this.F;
        if (i >= 28) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                wu0 wu0Var = (wu0) obj;
                wu0Var.c.setOutlineSpotShadowColor(-1);
                wu0Var.c.setOutlineAmbientShadowColor(-1);
            }
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (true) {
            boolean z = true;
            c = 1;
            if (i4 >= size2) {
                break;
            }
            Object obj2 = arrayList.get(i4);
            i4++;
            wu0 wu0Var2 = (wu0) obj2;
            if (kr1.k(this, wu0Var2.a) != 0) {
                z = false;
            }
            wu0Var2.d = z;
        }
        r(null);
        TextView textView = this.C;
        float f = 16.0f * getResources().getDisplayMetrics().density;
        ShapeDrawable shapeDrawable = new ShapeDrawable(us1.R(f));
        shapeDrawable.getPaint().setColor(-1);
        ColorStateList valueOf = ColorStateList.valueOf(855638016);
        Shape R = us1.R(f);
        RoundRectShape R2 = us1.R(f - ((getResources().getDisplayMetrics().density * 1.2f) / 2.0f));
        float f2 = getResources().getDisplayMetrics().density * 1.2f;
        ShapeDrawable i0 = us1.i0(R, new int[]{-14003, -739520, -1861090}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.55f, 1.0f});
        try {
            shape = R.clone();
        } catch (CloneNotSupportedException unused) {
            shape = R;
        }
        int i5 = 2;
        ShapeDrawable i02 = us1.i0(shape, new int[]{1392508927, 0}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f});
        try {
            R = R.clone();
        } catch (CloneNotSupportedException unused2) {
        }
        ShapeDrawable i03 = us1.i0(R, new int[]{0, 947406336}, new float[]{0.6f, 1.0f});
        ShapeDrawable i04 = us1.i0(R2, new int[]{-1711276033, 0, 0, 1081624064}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.4f, 0.7f, 1.0f});
        i04.getPaint().setStyle(Paint.Style.STROKE);
        i04.getPaint().setStrokeWidth(f2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{i0, i02, i03, i04});
        int round = Math.round(f2 / 2.0f);
        layerDrawable.setLayerInset(3, round, round, round, round);
        textView.setBackground(new RippleDrawable(valueOf, layerDrawable, shapeDrawable));
        this.C.getPaint().setTextSkewX(-0.22f);
        this.E = registerForActivityResult(new d3(i2), new n4(this, 16));
        LoopingVideoView loopingVideoView = this.s;
        int identifier = getResources().getIdentifier("onb_welcome", "raw", getPackageName());
        qu0 qu0Var = new qu0(this, 4);
        loopingVideoView.p = identifier;
        loopingVideoView.t = qu0Var;
        LoopingVideoView loopingVideoView2 = this.t;
        int identifier2 = getResources().getIdentifier("onb_import", "raw", getPackageName());
        qu0 qu0Var2 = new qu0(this, 5);
        loopingVideoView2.p = identifier2;
        loopingVideoView2.t = qu0Var2;
        LoopingVideoView loopingVideoView3 = this.u;
        int identifier3 = getResources().getIdentifier("onb_permissions", "raw", getPackageName());
        qu0 qu0Var3 = new qu0(this, 6);
        loopingVideoView3.p = identifier3;
        loopingVideoView3.t = qu0Var3;
        this.v.setCornerRadiusDp(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (this.t.p == 0) {
            final int identifier4 = getResources().getIdentifier("onb_before", "drawable", getPackageName());
            final int identifier5 = getResources().getIdentifier("onb_after", "drawable", getPackageName());
            if (identifier4 != 0 && identifier5 != 0) {
                this.w = true;
                final int i6 = getResources().getDisplayMetrics().heightPixels;
                new Thread(new Runnable() { // from class: tu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = OnboardingActivity.L;
                        OnboardingActivity onboardingActivity = OnboardingActivity.this;
                        Resources resources = onboardingActivity.getResources();
                        int i8 = identifier4;
                        int i9 = i6;
                        Bitmap c0 = ef0.c0(resources, i8, i9);
                        Bitmap c02 = ef0.c0(onboardingActivity.getResources(), identifier5, i9);
                        if (c02 == null || c0 == null) {
                            return;
                        }
                        onboardingActivity.runOnUiThread(new gl(6, onboardingActivity, c0, c02));
                    }
                }, "onboarding-compare").start();
            }
        }
        vu0 vu0Var = vu0.WELCOME;
        ArrayList arrayList2 = this.p;
        arrayList2.add(vu0Var);
        if (!l(this)) {
            arrayList2.add(vu0.PERMISSIONS);
        }
        arrayList2.add(vu0.IMPORT);
        this.C.setOnClickListener(new View.OnClickListener(this) { // from class: uu0
            public final /* synthetic */ OnboardingActivity q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i2;
                vu0 vu0Var2 = vu0.PERMISSIONS;
                OnboardingActivity onboardingActivity = this.q;
                switch (i7) {
                    case 0:
                        int i8 = OnboardingActivity.L;
                        if (onboardingActivity.h() != vu0Var2 || OnboardingActivity.l(onboardingActivity)) {
                            onboardingActivity.o();
                            break;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            for (String str : OnboardingActivity.t()) {
                                if (!onboardingActivity.m(str) && !onboardingActivity.H.contains(str)) {
                                    arrayList3.add(str);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                OnboardingActivity.p(onboardingActivity);
                                break;
                            } else {
                                onboardingActivity.s((String[]) arrayList3.toArray(new String[0]));
                                break;
                            }
                        }
                        break;
                    default:
                        int i9 = OnboardingActivity.L;
                        if (onboardingActivity.h() == vu0Var2 && !OnboardingActivity.l(onboardingActivity)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (String str2 : OnboardingActivity.t()) {
                                if (!onboardingActivity.m(str2)) {
                                    arrayList4.add(str2);
                                }
                            }
                            onboardingActivity.s((String[]) arrayList4.toArray(new String[0]));
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView2 = this.D;
        final char c2 = c == true ? 1 : 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: uu0
            public final /* synthetic */ OnboardingActivity q;

            {
                this.q = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = c2;
                vu0 vu0Var2 = vu0.PERMISSIONS;
                OnboardingActivity onboardingActivity = this.q;
                switch (i7) {
                    case 0:
                        int i8 = OnboardingActivity.L;
                        if (onboardingActivity.h() != vu0Var2 || OnboardingActivity.l(onboardingActivity)) {
                            onboardingActivity.o();
                            break;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            for (String str : OnboardingActivity.t()) {
                                if (!onboardingActivity.m(str) && !onboardingActivity.H.contains(str)) {
                                    arrayList3.add(str);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                OnboardingActivity.p(onboardingActivity);
                                break;
                            } else {
                                onboardingActivity.s((String[]) arrayList3.toArray(new String[0]));
                                break;
                            }
                        }
                        break;
                    default:
                        int i9 = OnboardingActivity.L;
                        if (onboardingActivity.h() == vu0Var2 && !OnboardingActivity.l(onboardingActivity)) {
                            ArrayList arrayList4 = new ArrayList();
                            for (String str2 : OnboardingActivity.t()) {
                                if (!onboardingActivity.m(str2)) {
                                    arrayList4.add(str2);
                                }
                            }
                            onboardingActivity.s((String[]) arrayList4.toArray(new String[0]));
                            break;
                        }
                        break;
                }
            }
        });
        getOnBackPressedDispatcher().a(this, new u60(this, i5));
        u(Math.max(0, Math.min(arrayList2.size() - 1, bundle != null ? bundle.getInt("onb_index", 0) : 0)), false);
    }

    @Override // defpackage.m60, android.app.Activity
    public final void onPause() {
        this.v.f();
        this.s.b();
        this.t.b();
        this.u.b();
        super.onPause();
    }

    @Override // defpackage.m60, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (!this.r && !this.I) {
            vu0 h = h();
            vu0 vu0Var = vu0.PERMISSIONS;
            if (h == vu0Var) {
                for (String str : t()) {
                    if (m(str)) {
                        this.G.remove(str);
                        this.H.remove(str);
                    }
                }
                r(Collections.EMPTY_SET);
                if (l(this)) {
                    f();
                } else {
                    g(vu0Var);
                }
            }
        }
        w(h());
    }

    @Override // defpackage.qk, defpackage.pk, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("onb_index", this.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final void r(Set set) {
        int i;
        boolean z;
        int color = getColor(com.owner.tapee.R.color.onboardingPermInk);
        ArrayList arrayList = this.F;
        int size = arrayList.size();
        ?? r5 = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            int i3 = i2 + 1;
            wu0 wu0Var = (wu0) obj;
            String str = wu0Var.a;
            String str2 = wu0Var.b;
            ImageView imageView = wu0Var.c;
            boolean z2 = kr1.k(this, str) == 0 ? true : r5;
            boolean z3 = (z2 || !this.G.contains(str)) ? r5 : true;
            boolean z4 = (z2 || !this.H.contains(str)) ? r5 : true;
            imageView.setActivated(z2);
            imageView.setSelected(z3);
            imageView.setImageTintList(ColorStateList.valueOf(z2 ? color : z3 ? -19533 : -1));
            float f = z2 ? 10.0f * getResources().getDisplayMetrics().density : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (imageView.getTranslationZ() != f) {
                Property property = View.TRANSLATION_Z;
                float[] fArr = new float[1];
                fArr[r5] = f;
                i = i3;
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr).setDuration(280L).start();
            } else {
                i = i3;
            }
            StringBuilder w = ev.w(Character.toUpperCase(str2.charAt(0)) + str2.substring(1), ", ");
            w.append(z2 ? "allowed" : z4 ? "blocked, opens Settings" : "tap to allow");
            imageView.setContentDescription(w.toString());
            if (set != 0) {
                if (z2 && !wu0Var.d) {
                    q(imageView);
                    imageView.performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
                } else if (!z2 && set.contains(str)) {
                    float f2 = 6.0f * getResources().getDisplayMetrics().density;
                    imageView.animate().cancel();
                    imageView.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    z = false;
                    imageView.animate().translationX(-f2).setDuration(50L).setInterpolator(new DecelerateInterpolator()).withEndAction(new ru0(imageView, f2, 0)).start();
                    wu0Var.d = z2;
                    r5 = z;
                    i2 = i;
                }
            }
            z = false;
            wu0Var.d = z2;
            r5 = z;
            i2 = i;
        }
    }

    public final void s(String[] strArr) {
        if (this.I || strArr.length == 0) {
            return;
        }
        this.I = true;
        this.E.a(strArr, null);
    }

    public final void u(int i, boolean z) {
        this.q = i;
        final vu0 h = h();
        w(h);
        TapeeApp.u.b(null, h.p);
        if (!z) {
            g(h);
            return;
        }
        final float f = 14.0f * getResources().getDisplayMetrics().density;
        this.y.animate().cancel();
        float f2 = -f;
        this.y.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationX(f2).setDuration(140L).start();
        this.x.animate().cancel();
        this.x.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationX(f2).setDuration(140L).withEndAction(new Runnable() { // from class: su0
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = OnboardingActivity.L;
                OnboardingActivity onboardingActivity = OnboardingActivity.this;
                onboardingActivity.g(h);
                View[] viewArr = {onboardingActivity.x, onboardingActivity.y};
                for (int i3 = 0; i3 < 2; i3++) {
                    View view = viewArr[i3];
                    view.setTranslationX(f);
                    view.animate().alpha(1.0f).translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(280L).setInterpolator(new DecelerateInterpolator()).start();
                }
            }
        }).start();
    }

    public final void w(vu0 vu0Var) {
        v(this.s, vu0Var == vu0.WELCOME);
        LoopingVideoView loopingVideoView = this.t;
        vu0 vu0Var2 = vu0.IMPORT;
        v(loopingVideoView, vu0Var == vu0Var2);
        v(this.u, vu0Var == vu0.PERMISSIONS);
        if (vu0Var != vu0Var2 || !this.w) {
            if (this.v.getVisibility() == 0) {
                this.v.f();
                this.v.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(280L).withEndAction(new qu0(this, 0)).start();
                return;
            }
            return;
        }
        this.v.setVisibility(0);
        this.v.animate().alpha(1.0f).setDuration(280L).start();
        BeforeAfterView beforeAfterView = this.v;
        beforeAfterView.F = true;
        beforeAfterView.e();
    }
}
