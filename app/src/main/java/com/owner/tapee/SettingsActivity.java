package com.owner.tapee;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.android.gms.internal.consent_sdk.zza;
import com.google.android.ump.ConsentInformation;
import com.owner.tapee.Premium.ProCtaButton;
import defpackage.af;
import defpackage.dy0;
import defpackage.fo;
import defpackage.fz;
import defpackage.g7;
import defpackage.gl;
import defpackage.h81;
import defpackage.hf;
import defpackage.i81;
import defpackage.io1;
import defpackage.j81;
import defpackage.k81;
import defpackage.kr1;
import defpackage.kv0;
import defpackage.ms;
import defpackage.n20;
import defpackage.pe;
import defpackage.pm1;
import defpackage.qd;
import defpackage.us1;
import defpackage.vs;
import defpackage.w1;
import defpackage.z4;
import java.util.Calendar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class SettingsActivity extends g7 {
    public static final /* synthetic */ int s = 0;
    public LinearLayout p;
    public gl q;
    public gl r;

    public static String l(String str) {
        Size K = af.K(TapeeApp.a(str), TapeeApp.v.B());
        return K.getWidth() + "×" + K.getHeight();
    }

    public final int dp(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void e(LinearLayout linearLayout, int i, String str, String str2, Runnable runnable) {
        View j = j(linearLayout, i, str, str2);
        j.findViewById(R.id.row_chevron).setVisibility(0);
        j.setOnClickListener(new kv0(1, runnable));
    }

    public final LinearLayout f(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(2, 12.5f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setLetterSpacing(0.1f);
        textView.setTextColor(getColor(R.color.settingsHeader));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dp(8), dp(20), dp(8), dp(8));
        this.p.addView(textView, layoutParams);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.settings_card_bg);
        linearLayout.setClipToOutline(true);
        this.p.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public final void g(LinearLayout linearLayout, String str, String str2, String str3, int i, int i2, String str4) {
        String[] stringArray = getResources().getStringArray(i);
        String[] stringArray2 = getResources().getStringArray(i2);
        View j = j(linearLayout, R.drawable.ic_pref_aspect, str2, str3);
        TextView textView = (TextView) j.findViewById(R.id.row_value);
        textView.setVisibility(0);
        String string = ((SharedPreferences) TapeeApp.v.q).getString(str, str4);
        if (string == null) {
            string = str4;
        }
        m(textView, kr1.r(string, stringArray, stringArray2));
        j.setOnClickListener(new n20(this, str2, str, stringArray, stringArray2, str4, textView));
    }

    public final void h(LinearLayout linearLayout, String str, int i, String str2, String str3, boolean z) {
        View j = j(linearLayout, i, str2, str3);
        SwitchCompat switchCompat = (SwitchCompat) j.findViewById(R.id.row_switch);
        int i2 = 0;
        switchCompat.setVisibility(0);
        qd.E(switchCompat);
        SharedPreferences sharedPreferences = (SharedPreferences) TapeeApp.v.q;
        switchCompat.setChecked(sharedPreferences.getBoolean(str, z));
        pm1.m(j, new k81(switchCompat));
        ms b = dy0.b(str);
        if (b != null && !fz.a()) {
            if (!TapeeApp.v.H((String) b.d)) {
                switchCompat.setChecked(!b.b);
                j.findViewById(R.id.row_pro_badge).setVisibility(0);
                j.setOnClickListener(new i81(this, b, i2));
                return;
            } else {
                n(j);
                TextView textView = (TextView) j.findViewById(R.id.row_summary);
                textView.setVisibility(0);
                textView.setText("Unlocked until your next recording");
                textView.setTextColor(getColor(R.color.proAccent));
            }
        }
        j.setOnClickListener(new pe(7, switchCompat, sharedPreferences, str));
    }

    public final void i() {
        boolean z;
        boolean z2;
        String y;
        PackageInfo packageInfo;
        String q;
        this.p.removeAllViews();
        int i = 2;
        int i2 = 0;
        if (!fz.a()) {
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            int dp = dp(10);
            frameLayout.setPadding(dp, dp, dp, dp);
            float min = Math.min(Math.max(1.0f, ((((getResources().getDisplayMetrics().widthPixels - this.p.getPaddingLeft()) - this.p.getPaddingRight()) - (dp * 2)) * 0.88f) / dp(240)), 1.5f);
            ProCtaButton proCtaButton = new ProCtaButton(this, null);
            proCtaButton.m(min);
            proCtaButton.Q = false;
            proCtaButton.R = false;
            proCtaButton.S = true;
            proCtaButton.setScaleX(1.0f);
            proCtaButton.setScaleY(1.0f);
            proCtaButton.invalidate();
            proCtaButton.setOnClickListener(new j81(this, i2));
            int[] g = ProCtaButton.g(this, min);
            frameLayout.addView(proCtaButton, new FrameLayout.LayoutParams(g[0], g[1], 1));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, dp(6), 0, 0);
            this.p.addView(frameLayout, layoutParams);
        }
        LinearLayout f = f("COMMUNITY");
        e(f, R.drawable.ic_discord, "Join Discord Community", "New features, bug report, suggestions", new h81(this, i2));
        e(f, R.drawable.ic_tiktok, "TikTok", "Follow for daily updates", new h81(this, r12));
        LinearLayout f2 = f("CAMERA & VIDEO");
        View j = j(f2, R.drawable.ic_pref_hd, "Resolution", "");
        TextView textView = (TextView) j.findViewById(R.id.row_value);
        textView.setVisibility(0);
        TextView textView2 = (TextView) j.findViewById(R.id.row_summary);
        textView2.setVisibility(0);
        ms b = dy0.b("high_resolution");
        if (!dy0.h("high_resolution")) {
            j.findViewById(R.id.row_pro_badge).setVisibility(0);
        } else if (!fz.a()) {
            n(j);
        }
        gl glVar = new gl(12, this, textView, textView2);
        this.q = glVar;
        glVar.run();
        j.setOnClickListener(new i81(this, b, r12));
        View j2 = j(f2, R.drawable.ic_pref_videocam, "Camera Framerate", null);
        TextView textView3 = (TextView) j2.findViewById(R.id.row_value);
        textView3.setVisibility(0);
        gl glVar2 = new gl(11, this, j2, textView3);
        this.r = glVar2;
        glVar2.run();
        g(f2, "aspect_ratio", "Aspect Ratio", "Applied in landscape only", R.array.aspect_entries, R.array.aspect_values, "1.333333");
        h(f2, "auto_orientation", R.drawable.ic_pref_rotation, "Auto Orientation", "Rotate preview between landscape and portrait", true);
        Boolean bool = hf.a;
        synchronized (hf.class) {
            Boolean bool2 = hf.b;
            if (bool2 != null) {
                z = bool2.booleanValue();
            } else {
                try {
                    CameraManager cameraManager = (CameraManager) getSystemService("camera");
                    if (cameraManager != null) {
                        for (String str : cameraManager.getCameraIdList()) {
                            if (hf.f((int[]) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 3)) {
                                z = true;
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    Log.w("CameraUtils", "Autofocus support not readable", th);
                }
                z = false;
                hf.b = Boolean.valueOf(z);
            }
        }
        if (z) {
            h(f2, "camera_autofocus", R.drawable.ic_target_focus, "Autofocus", "Off: tap the preview to focus manually", true);
        }
        synchronized (hf.class) {
            Boolean bool3 = hf.a;
            if (bool3 != null) {
                z2 = bool3.booleanValue();
            } else {
                try {
                    CameraManager cameraManager2 = (CameraManager) getSystemService("camera");
                    if (cameraManager2 != null) {
                        for (String str2 : cameraManager2.getCameraIdList()) {
                            CameraCharacteristics cameraCharacteristics = cameraManager2.getCameraCharacteristics(str2);
                            if (!hf.f((int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION), 1)) {
                                int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                                if (!hf.f(iArr, 1) && (Build.VERSION.SDK_INT < 33 || !hf.f(iArr, 2))) {
                                }
                            }
                            z2 = true;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    Log.w("CameraUtils", "Stabilization support not readable", th2);
                }
                z2 = false;
                hf.a = Boolean.valueOf(z2);
            }
        }
        if (z2) {
            h(f2, "camera_stabilization", R.drawable.ic_pref_stabilization, "Stabilization", "Reduce hand shake (may slightly crop the image)", false);
        }
        int i3 = 3;
        g(f("IMPORTED MEDIA"), "imported_media_aspect", "Imported Media Aspect Ratio", "Crop imported photos and videos", R.array.imported_aspect_entries, R.array.imported_aspect_values, "original");
        LinearLayout f3 = f("ON-SCREEN DISPLAY");
        h(f3, "toggle_watermark", R.drawable.ic_pref_watermark, "Tapee logo", "Remove Tapee logo", true);
        io1 io1Var = TapeeApp.v;
        boolean z3 = ((SharedPreferences) io1Var.q).getBoolean("change_year", false);
        int i4 = 5;
        if (z3) {
            y = us1.N();
        } else {
            Calendar calendar = Calendar.getInstance();
            y = us1.y(calendar.get(5), calendar.get(2) + 1, calendar.get(1));
        }
        View j3 = j(f3, R.drawable.ic_pref_custom_calendar, "Vintage date", y);
        SwitchCompat switchCompat = (SwitchCompat) j3.findViewById(R.id.row_switch);
        switchCompat.setVisibility(0);
        qd.E(switchCompat);
        switchCompat.setChecked(z3);
        j3.setOnClickListener(new pe(this, switchCompat, io1Var, (TextView) j3.findViewById(R.id.row_summary)));
        View j4 = j(f3, R.drawable.ic_pref_edit_calendar, "Custom date", "Pick any day, month and year for the date stamp");
        TextView textView4 = (TextView) j4.findViewById(R.id.row_value);
        textView4.setVisibility(0);
        m(textView4, us1.N());
        TextView textView5 = (TextView) j4.findViewById(R.id.row_summary);
        ms b2 = dy0.b("custom_date_full");
        if (b2 == null || dy0.h((String) b2.d)) {
            if (b2 != null && !fz.a()) {
                n(j4);
                textView5.setVisibility(0);
                textView5.setText("Unlocked until your next recording");
                textView5.setTextColor(getColor(R.color.proAccent));
            }
            j4.setOnClickListener(new j81(this, i));
        } else {
            j4.findViewById(R.id.row_pro_badge).setVisibility(0);
            j4.setOnClickListener(new i81(this, b2, i));
        }
        h(f("FILTERS"), "shake_amount", R.drawable.ic_pref_shake, "Shake to intensify", "Shake your phone to boost the filter", true);
        LinearLayout f4 = f("ABOUT");
        e(f4, R.drawable.ic_instagram, "Instagram", "Follow us on Instagram", new h81(this, i3));
        e(f4, R.drawable.ic_pref_privacy, "Privacy Policy", null, new h81(this, 4));
        e(f4, R.drawable.ic_pref_terms, "Terms of Use", null, new h81(this, i4));
        zzbtp zzbtpVar = z4.a;
        if ((zza.a(this).b().b() != ConsentInformation.PrivacyOptionsRequirementStatus.r ? 0 : 1) != 0) {
            e(f4, R.drawable.ic_pref_privacy, "Privacy choices", "Manage how ads use your data", new h81(this, 6));
        }
        try {
            packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            q = "Information unavailable";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(packageInfo.versionName);
            sb.append(" (Build ");
            q = fo.q(sb, Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode, ")");
        }
        j(f4, R.drawable.ic_pref_info, "App Version", q);
    }

    public final View j(LinearLayout linearLayout, int i, String str, String str2) {
        int childCount = linearLayout.getChildCount();
        if (childCount > 0 && "settings_row".equals(linearLayout.getChildAt(childCount - 1).getTag())) {
            View view = new View(this);
            view.setBackgroundColor(getColor(R.color.settingsDivider));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, dp(1)));
            layoutParams.setMarginStart(dp(54));
            linearLayout.addView(view, layoutParams);
        }
        View inflate = getLayoutInflater().inflate(R.layout.item_settings_row, (ViewGroup) linearLayout, false);
        inflate.setTag("settings_row");
        ImageView imageView = (ImageView) inflate.findViewById(R.id.row_icon);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(getColor(R.color.colorText)));
        ((TextView) inflate.findViewById(R.id.row_title)).setText(str);
        TextView textView = (TextView) inflate.findViewById(R.id.row_summary);
        if (str2 == null || str2.isEmpty()) {
            textView.setVisibility(8);
        } else {
            textView.setText(str2);
        }
        linearLayout.addView(inflate);
        return inflate;
    }

    public final void k(String str, String str2) {
        Uri parse = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW", parse);
        zzbtp zzbtpVar = z4.a;
        z4.o = SystemClock.elapsedRealtime();
        if (str2 != null) {
            intent.setPackage(str2);
        }
        try {
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(this, "No app available to open the link", 0).show();
            }
        } catch (ActivityNotFoundException unused2) {
            startActivity(new Intent("android.intent.action.VIEW", parse));
        }
    }

    public final void m(TextView textView, String str) {
        textView.setText(str);
        textView.setTextColor(getColor(R.color.settingsHeader));
    }

    public final void n(View view) {
        TextView textView = (TextView) view.findViewById(R.id.row_pro_badge);
        textView.setText("1×");
        textView.setBackgroundResource(R.drawable.pro_tag_once_bg);
        textView.setTextColor(getColor(R.color.proAccent));
        textView.setLetterSpacing(0.04f);
        textView.setContentDescription("Unlocked until your next recording");
        textView.setVisibility(0);
    }

    @Override // defpackage.m60, defpackage.qk, defpackage.pk, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w1 supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.f();
        }
        setContentView(R.layout.activity_settings);
        findViewById(R.id.content).setBackgroundColor(-16777216);
        vs.e0(this, findViewById(R.id.settings_root));
        this.p = (LinearLayout) findViewById(R.id.settings_container);
        int max = Math.max(0, (getResources().getDisplayMetrics().widthPixels - dp(640)) / 2);
        if (max > 0) {
            LinearLayout linearLayout = this.p;
            linearLayout.setPadding(linearLayout.getPaddingLeft() + max, this.p.getPaddingTop(), this.p.getPaddingRight() + max, this.p.getPaddingBottom());
            View findViewById = findViewById(R.id.settings_header);
            findViewById.setPadding(findViewById.getPaddingLeft() + max, findViewById.getPaddingTop(), findViewById.getPaddingRight() + max, findViewById.getPaddingBottom());
        }
        findViewById(R.id.settings_back).setOnClickListener(new j81(this, 1));
        zzbtp zzbtpVar = z4.a;
        if (fz.e() && z4.c) {
            z4.h(getApplicationContext());
        }
    }

    @Override // defpackage.m60, android.app.Activity
    public final void onResume() {
        super.onResume();
        dy0.a();
        i();
    }
}
