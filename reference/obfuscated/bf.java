package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.internal.ads.zzbtp;
import com.owner.tapee.Controls.AmountHintView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ MainActivity q;

    public /* synthetic */ bf(MainActivity mainActivity, int i) {
        this.p = i;
        this.q = mainActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String[] stringArray;
        String string;
        df dfVar;
        String str;
        int i;
        bi1 bi1Var;
        int i2 = 3;
        int i3 = 2;
        r5 = null;
        View findViewById = null;
        int i4 = 1;
        switch (this.p) {
            case 0:
                this.q.j();
                break;
            case 1:
                this.q.p();
                break;
            case 2:
                this.q.E0.l(true);
                break;
            case 3:
                this.q.E0.m();
                break;
            case 4:
                this.q.E0.l(false);
                break;
            case 5:
                this.q.E0.m();
                break;
            case 6:
                MainActivity mainActivity = this.q;
                df dfVar2 = mainActivity.E0;
                boolean z = dfVar2.h;
                if (z) {
                    if (dfVar2.g) {
                        dfVar2.g = false;
                        dfVar2.h(false);
                    } else {
                        dfVar2.g = true;
                        if (z) {
                            dfVar2.h(true);
                        }
                    }
                }
                mainActivity.v0();
                break;
            case 7:
                MainActivity mainActivity2 = this.q;
                if (mainActivity2.I0) {
                    mainActivity2.v();
                    break;
                } else {
                    df dfVar3 = mainActivity2.E0;
                    if (dfVar3.g) {
                        dfVar3.g = false;
                        dfVar3.h(false);
                    }
                    ro0 ro0Var = mainActivity2.F0;
                    ro0Var.getClass();
                    TapeeApp.u.b(null, "import_opened");
                    MainActivity mainActivity3 = ro0Var.a;
                    if (!mainActivity3.I0) {
                        mainActivity3.K0 = mainActivity3.H0;
                    }
                    mainActivity3.I0 = true;
                    mainActivity3.a0();
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.setType("*/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                    zzbtp zzbtpVar = z4.a;
                    z4.o = SystemClock.elapsedRealtime();
                    mainActivity3.startActivityForResult(Intent.createChooser(intent, "Choose a media"), 560);
                    break;
                }
            case 8:
                MainActivity mainActivity4 = this.q;
                if (mainActivity4.H0) {
                    mainActivity4.H0 = false;
                    mainActivity4.G.setVideo(false);
                    Bundle bundle = new Bundle();
                    bundle.putString("mode", "photo");
                    TapeeApp.u.b(bundle, "switch_mode");
                } else {
                    mainActivity4.H0 = true;
                    mainActivity4.G.setVideo(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("mode", MimeTypes.BASE_TYPE_VIDEO);
                    TapeeApp.u.b(bundle2, "switch_mode");
                }
                mainActivity4.B0();
                mainActivity4.D0();
                break;
            case 9:
                MainActivity mainActivity5 = this.q;
                if (mainActivity5.G0.b()) {
                    bi1 bi1Var2 = mainActivity5.G0;
                    if (bi1Var2.b()) {
                        bi1Var2.a(true);
                        break;
                    }
                } else if (mainActivity5.b1 != null || mainActivity5.c1 != null) {
                    mainActivity5.z0();
                    break;
                }
                break;
            case 10:
                MainActivity mainActivity6 = this.q;
                byte[] bArr = MainActivity.U1;
                if (!mainActivity6.I()) {
                    if (mainActivity6.I0) {
                        if (!mainActivity6.F0.f) {
                            stringArray = mainActivity6.getResources().getStringArray(R.array.imported_aspect_values);
                            string = ((SharedPreferences) TapeeApp.v.q).getString("imported_media_aspect", "original");
                        }
                    } else if (!mainActivity6.z1) {
                        stringArray = mainActivity6.getResources().getStringArray(R.array.aspect_values);
                        string = ((SharedPreferences) TapeeApp.v.q).getString("aspect_ratio", null);
                        if (string == null) {
                            float f = mainActivity6.A1;
                            String str2 = stringArray[0];
                            float f2 = Float.MAX_VALUE;
                            for (String str3 : stringArray) {
                                try {
                                    float abs = Math.abs(Float.parseFloat(str3) - f);
                                    if (abs < f2) {
                                        str2 = str3;
                                        f2 = abs;
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                            string = str2;
                        }
                    }
                    String str4 = stringArray[(kr1.A(string, stringArray) + 1) % stringArray.length];
                    if (mainActivity6.I0) {
                        ((SharedPreferences) TapeeApp.v.q).edit().putString("imported_media_aspect", str4).apply();
                        mainActivity6.F0.n();
                        mainActivity6.x0();
                        break;
                    } else {
                        ((SharedPreferences) TapeeApp.v.q).edit().putString("aspect_ratio", str4).apply();
                        mainActivity6.A1 = TapeeApp.v.B();
                        mainActivity6.h(false);
                        mainActivity6.x0();
                        break;
                    }
                }
                break;
            case 11:
                MainActivity mainActivity7 = this.q;
                if (mainActivity7.E1 && !mainActivity7.isFinishing() && !mainActivity7.isDestroyed() && !mainActivity7.G0.c && !mainActivity7.I()) {
                    mv0 c = nv0.c(mainActivity7);
                    if (c == null || nv0.g(c) == null) {
                        zzbtp zzbtpVar2 = z4.a;
                        if (((SharedPreferences) TapeeApp.v.q).getInt("ad_session", 1) > 1 && z4.j(mainActivity7)) {
                            z4.b(mainActivity7, new fn0(mainActivity7, i3));
                            break;
                        } else if (mainActivity7.J() && mc1.a && !fz.a() && !TapeeApp.v.G() && ((SharedPreferences) TapeeApp.v.q).getInt("active_days", 1) >= 2) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (currentTimeMillis >= ((SharedPreferences) TapeeApp.v.q).getLong("next_entry_paywall_time", 0L) && currentTimeMillis - ((SharedPreferences) TapeeApp.v.q).getLong("last_auto_paywall_time", 0L) >= 72000000 && !z4.l && System.currentTimeMillis() - z4.f(TapeeApp.v) >= 180000) {
                                a5 a5Var = new a5(5);
                                mc1.c(mainActivity7, "entry", a5Var, a5Var, new a5(6), null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                MainActivity mainActivity8 = this.q;
                if (!mainActivity8.I0 && !mainActivity8.I() && (dfVar = mainActivity8.E0) != null && (str = dfVar.c) != null) {
                    String[] i5 = hf.i(hf.j(mainActivity8, str, mainActivity8.w1));
                    if (i5.length != 0) {
                        Range o = hf.o(i5[(kr1.A(mainActivity8.S0 != null ? mainActivity8.S0.getLower() + "," + mainActivity8.S0.getUpper() : null, i5) + 1) % i5.length]);
                        hf.p(o);
                        mainActivity8.S0 = o;
                        af O = mainActivity8.O();
                        if (O != null) {
                            O.X(o);
                        }
                        mainActivity8.x0();
                        break;
                    }
                }
                break;
            case 13:
                MainActivity mainActivity9 = this.q;
                byte[] bArr2 = MainActivity.U1;
                if (!mainActivity9.I()) {
                    if (!mainActivity9.I0 || !mainActivity9.F0.f) {
                        if (dy0.h("high_resolution")) {
                            String[] strArr = TapeeApp.s;
                            TapeeApp.v.R(strArr[(Arrays.asList(strArr).indexOf(TapeeApp.v.D()) + 1) % strArr.length]);
                            mainActivity9.m();
                            break;
                        } else {
                            fu1.G(mainActivity9, dy0.b("high_resolution"), new fn0(mainActivity9, i4));
                            break;
                        }
                    }
                }
                break;
            case 14:
                MainActivity mainActivity10 = this.q;
                byte[] bArr3 = MainActivity.U1;
                mc1.b(mainActivity10, "main_pro_tag", null);
                break;
            case 15:
                MainActivity mainActivity11 = this.q;
                byte[] bArr4 = MainActivity.U1;
                mainActivity11.F();
                mainActivity11.w0.m();
                o00 o00Var = mainActivity11.C0;
                o00Var.u = null;
                o00Var.v = null;
                o00Var.s = Collections.EMPTY_LIST;
                o00Var.a(false);
                o00Var.e.setVisibility(0);
                o00Var.f.setVisibility(8);
                TextView textView = o00Var.g;
                textView.setText("Saving…");
                textView.setVisibility(0);
                o00Var.h.setVisibility(8);
                o00Var.i.setVisibility(8);
                o00Var.n.setVisibility(8);
                o00Var.m.setVisibility(8);
                o00Var.l.setVisibility(8);
                o00Var.c.setVisibility(0);
                mainActivity11.j0(3);
                break;
            case 16:
                MainActivity mainActivity12 = this.q;
                byte[] bArr5 = MainActivity.U1;
                mainActivity12.q0();
                break;
            case 17:
                MainActivity mainActivity13 = this.q;
                mainActivity13.W = false;
                Object[] objArr = mainActivity13.M() || !(TapeeApp.v.G() || (bi1Var = mainActivity13.G0) == null || bi1Var.c);
                if (!mainActivity13.E1 || mainActivity13.y() < 0 || objArr != true || (((i = mainActivity13.K1) != 0 && i != 1) || ((mainActivity13.L1 && !mainActivity13.I0) || mainActivity13.h1 || mainActivity13.V0 == null || !mainActivity13.J()))) {
                    mainActivity13.C(false);
                    break;
                } else {
                    int y = mainActivity13.y();
                    if (mainActivity13.U.getVisibility() != 0 || mainActivity13.U.getAlpha() <= 0.99f || mainActivity13.U.getMode() != y) {
                        mainActivity13.U.animate().cancel();
                        if (mainActivity13.U.getVisibility() != 0 || mainActivity13.U.getMode() != y) {
                            mainActivity13.r0();
                            mainActivity13.U.setMode(y);
                            mainActivity13.U.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            mainActivity13.U.setVisibility(0);
                            AmountHintView amountHintView = mainActivity13.U;
                            amountHintView.getClass();
                            amountHintView.A = SystemClock.uptimeMillis();
                            amountHintView.E = false;
                            amountHintView.invalidate();
                        }
                        mainActivity13.a0 = true;
                        mainActivity13.U.animate().alpha(1.0f).setDuration(180L);
                        break;
                    }
                }
                break;
            case 18:
                MainActivity mainActivity14 = this.q;
                if (MainActivity.G(mainActivity14.V0) == 1) {
                    ((SharedPreferences) TapeeApp.v.q).edit().putBoolean("hold_hint_done", true).apply();
                    mainActivity14.H(mainActivity14.p);
                    break;
                }
                break;
            case 19:
                MainActivity mainActivity15 = this.q;
                mainActivity15.p0.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(150L).withEndAction(new fn0(mainActivity15, i2)).start();
                break;
            case 20:
                MainActivity mainActivity16 = this.q;
                byte[] bArr6 = MainActivity.U1;
                mainActivity16.p();
                break;
            case 21:
                MainActivity mainActivity17 = this.q;
                byte[] bArr7 = MainActivity.U1;
                mainActivity17.e0();
                break;
            case 22:
                MainActivity mainActivity18 = this.q;
                if (mainActivity18.O1 && !mainActivity18.P1 && !mainActivity18.h1 && mainActivity18.J()) {
                    mainActivity18.E();
                    break;
                }
                break;
            case 23:
                MainActivity mainActivity19 = this.q;
                byte[] bArr8 = MainActivity.U1;
                if (!mainActivity19.isFinishing() && !mainActivity19.isDestroyed()) {
                    mainActivity19.P();
                    if ((mainActivity19.b1 == null && mainActivity19.c1 == null) || mainActivity19.I()) {
                        mainActivity19.u();
                        mainActivity19.B0.d();
                    } else {
                        mainActivity19.k0();
                    }
                    mainActivity19.v0.a();
                    mainActivity19.x0();
                    break;
                }
                break;
            case 24:
                this.q.U.setVisibility(8);
                break;
            case 25:
                this.q.b0();
                break;
            case 26:
                MainActivity mainActivity20 = this.q;
                if (!mainActivity20.s0) {
                    mainActivity20.r0.setVisibility(8);
                    break;
                }
                break;
            case 27:
                MainActivity mainActivity21 = this.q;
                byte[] bArr9 = MainActivity.U1;
                if (mainActivity21.s0) {
                    findViewById = mainActivity21.findViewById(R.id.filter_panel_frame);
                } else {
                    a30 a30Var = mainActivity21.w0;
                    if (a30Var != null && a30Var.m) {
                        findViewById = mainActivity21.findViewById(R.id.filter_options_frame);
                    }
                }
                if (findViewById != null) {
                    mainActivity21.f(findViewById, false);
                    break;
                }
                break;
            case 28:
                this.q.T.setVisibility(8);
                break;
            default:
                MainActivity mainActivity22 = this.q;
                ArrayList arrayList = mainActivity22.o1.h;
                Bitmap z2 = (arrayList.isEmpty() ? mainActivity22.o1.g : (t00) fo.g(1, arrayList)).z();
                if (z2 != null) {
                    mainActivity22.runOnUiThread(new p4(13, mainActivity22, z2));
                    break;
                } else {
                    mainActivity22.y1 = false;
                    mainActivity22.s0(2, mainActivity22.m1);
                    break;
                }
        }
    }
}
