package com.owner.tapee;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import com.gun0912.tedpermission.TedPermissionActivity;
import com.gun0912.tedpermission.provider.TedPermissionProvider;
import com.owner.tapee.Onboarding.OnboardingActivity;
import defpackage.fo;
import defpackage.g7;
import defpackage.gm1;
import defpackage.io1;
import defpackage.la1;
import defpackage.o4;
import defpackage.pe1;
import defpackage.pm1;
import defpackage.t0;
import defpackage.w31;
import defpackage.xc;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class SplashActivity extends g7 {
    public static final /* synthetic */ int s = 0;
    public long p;
    public final Handler q = new Handler(Looper.getMainLooper());
    public final la1 r = new la1(this);

    public static void e(SplashActivity splashActivity) {
        splashActivity.q.postDelayed(new o4(splashActivity, 28), Math.max(0L, 1500 - (SystemClock.elapsedRealtime() - splashActivity.p)));
    }

    @Override // defpackage.m60, defpackage.qk, defpackage.pk, android.app.Activity
    public final void onCreate(Bundle bundle) {
        PackageInfo packageInfo;
        String q;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!isTaskRoot() && intent != null && "android.intent.action.MAIN".equals(intent.getAction()) && intent.hasCategory("android.intent.category.LAUNCHER")) {
            finish();
            return;
        }
        io1 io1Var = TapeeApp.v;
        if (io1Var.G() && !((SharedPreferences) io1Var.q).getBoolean("onboarding_done", false)) {
            startActivity(new Intent(this, (Class<?>) OnboardingActivity.class));
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            finish();
            return;
        }
        setContentView(R.layout.activity_splash);
        TextView textView = (TextView) findViewById(R.id.splash_version);
        if (textView != null) {
            try {
                packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            } catch (Exception unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                q = null;
            } else {
                StringBuilder sb = new StringBuilder("v");
                sb.append(packageInfo.versionName);
                sb.append(" (");
                q = fo.q(sb, Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode, ")");
            }
            if (q == null) {
                textView.setVisibility(8);
            } else {
                textView.setText(q);
                w31 w31Var = new w31(6);
                WeakHashMap weakHashMap = pm1.a;
                gm1.c(textView, w31Var);
            }
        }
        this.p = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.CAMERA");
        arrayList.add("android.permission.RECORD_AUDIO");
        if (Build.VERSION.SDK_INT <= 28) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        Context context = TedPermissionProvider.p;
        String string = context.getString(R.string.tedpermission_close);
        String string2 = context.getString(R.string.tedpermission_confirm);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        la1 la1Var = this.r;
        if (la1Var == null) {
            t0.k("You must setPermissionListener() on TedPermission");
            return;
        }
        if (xc.G(strArr)) {
            t0.k("You must setPermissions() on TedPermission");
            return;
        }
        Intent intent2 = new Intent(context, (Class<?>) TedPermissionActivity.class);
        intent2.putExtra("permissions", strArr);
        intent2.putExtra("rationale_title", (CharSequence) null);
        intent2.putExtra("rationale_message", (CharSequence) null);
        intent2.putExtra("deny_title", (CharSequence) null);
        intent2.putExtra("deny_message", (CharSequence) "If you reject permission, you can not use Tapee\nPlease turn on permissions at Setting > Permission");
        intent2.putExtra("package_name", context.getPackageName());
        intent2.putExtra("setting_button", true);
        intent2.putExtra("denied_dialog_close_text", (CharSequence) string);
        intent2.putExtra("rationale_confirm_text", (CharSequence) string2);
        intent2.putExtra("setting_button_text", (CharSequence) null);
        intent2.putExtra("screen_orientation", -1);
        intent2.addFlags(268435456);
        intent2.addFlags(262144);
        if (TedPermissionActivity.B == null) {
            TedPermissionActivity.B = new ArrayDeque();
        }
        TedPermissionActivity.B.push(la1Var);
        context.startActivity(intent2);
        Context context2 = pe1.a;
        for (String str : strArr) {
            pe1.a.getSharedPreferences("PREFS_NAME_PERMISSION", 0).edit().putBoolean("IS_FIRST_REQUEST_" + str, false).apply();
        }
    }

    @Override // defpackage.g7, defpackage.m60, android.app.Activity
    public final void onDestroy() {
        this.q.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
