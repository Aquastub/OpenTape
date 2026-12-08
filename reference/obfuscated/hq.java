package defpackage;

import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.ScrollView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.customercenter.CustomerCenterActivity;
import com.superwall.sdk.customercenter.PurchasePresentation;
import com.superwall.sdk.debug.localizations.LocaleAdapter;
import com.superwall.sdk.debug.localizations.LocalizationOption;
import com.superwall.sdk.review.MockReviewManager;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ hq(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinearLayout linearLayout;
        final boolean z;
        zf1 zf1Var;
        zf1[] zf1VarArr;
        float f;
        int i;
        int i2 = this.p;
        int i3 = 1;
        Object obj = this.r;
        Object obj2 = this.q;
        switch (i2) {
            case 0:
                ((CustomerCenterActivity) obj2).openDetail((PurchasePresentation) obj);
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) obj;
                Runnable runnable = ((o00) obj2).v;
                if (runnable != null) {
                    runnable.run();
                    break;
                } else {
                    mc1.b(mainActivity, "export_watermark", "No Tapee logo");
                    break;
                }
            case 2:
                y10 y10Var = (y10) obj2;
                int bindingAdapterPosition = ((x10) obj).getBindingAdapterPosition();
                if (bindingAdapterPosition != -1) {
                    MainActivity mainActivity2 = y10Var.g.p;
                    if ((mainActivity2.b1 != null || mainActivity2.c1 != null) && !mainActivity2.G0.c && bindingAdapterPosition != mainActivity2.U0) {
                        mainActivity2.l(bindingAdapterPosition);
                        break;
                    }
                }
                break;
            case 3:
                a30 a30Var = (a30) obj2;
                o4 o4Var = (o4) obj;
                MainActivity mainActivity3 = a30Var.a;
                String x = TapeeApp.v.x();
                String e = ev.e(ag1.c(((SharedPreferences) TapeeApp.v.q).getString("camcorder_title_edge", "outline")));
                yf1 d = ag1.d(TapeeApp.v.y());
                boolean a = fz.a();
                final t20 t20Var = new t20(a30Var, o4Var, r4);
                final t20 t20Var2 = new t20(a30Var, o4Var, i3);
                final u20 u20Var = new u20(a30Var);
                mv0 c = nv0.c(mainActivity3);
                ContextThemeWrapper d2 = c != null ? nv0.d(mainActivity3, c) : mainActivity3;
                float f2 = d2.getResources().getDisplayMetrics().density;
                Typeface g = ag1.g(mainActivity3, d);
                String b = ag1.b(d, "Aa");
                zf1 a2 = ag1.a(x);
                int c2 = ag1.c(e);
                Runnable[] runnableArr = new Runnable[1];
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                LinearLayout linearLayout2 = new LinearLayout(d2);
                linearLayout2.setOrientation(1);
                int round = Math.round(18.0f * f2);
                linearLayout2.setPadding(round, 0, round, Math.round(6.0f * f2));
                linearLayout2.addView(ef0.n0(d2, "EDGE", f2));
                LinearLayout linearLayout3 = new LinearLayout(d2);
                linearLayout3.setOrientation(0);
                linearLayout2.addView(linearLayout3);
                int i4 = 2;
                int[] B = fo.B(2);
                int length = B.length;
                ContextThemeWrapper contextThemeWrapper = d2;
                int i5 = 0;
                while (true) {
                    boolean z2 = a;
                    if (i5 >= length) {
                        int i6 = c2;
                        final Runnable[] runnableArr2 = runnableArr;
                        ContextThemeWrapper contextThemeWrapper2 = contextThemeWrapper;
                        zf1 zf1Var2 = a2;
                        for (int size = arrayList.size(); size < 5; size++) {
                            linearLayout3.addView(new View(contextThemeWrapper2), new LinearLayout.LayoutParams(0, 1, 1.0f));
                        }
                        int[] B2 = fo.B(2);
                        int length2 = B2.length;
                        int i7 = 0;
                        while (i7 < length2) {
                            int i8 = B2[i7];
                            linearLayout2.addView(ef0.n0(contextThemeWrapper2, i8 == i4 ? "FADES" : "COLORS", f2));
                            zf1[] zf1VarArr2 = ag1.b;
                            int length3 = zf1VarArr2.length;
                            int[] iArr = B2;
                            int i9 = length2;
                            int i10 = 0;
                            LinearLayout linearLayout4 = null;
                            int i11 = 0;
                            while (i10 < length3) {
                                int i12 = i10;
                                final zf1 zf1Var3 = zf1VarArr2[i12];
                                int i13 = i7;
                                int i14 = zf1Var3.c;
                                int i15 = length3;
                                boolean z3 = zf1Var3.f;
                                String str = zf1Var3.a;
                                if (i14 != i8) {
                                    zf1Var = zf1Var2;
                                    f = f2;
                                    i = i8;
                                    linearLayout = linearLayout2;
                                    zf1VarArr = zf1VarArr2;
                                } else {
                                    if (linearLayout4 == null || i11 == 5) {
                                        linearLayout4 = new LinearLayout(contextThemeWrapper2);
                                        linearLayout4.setOrientation(0);
                                        linearLayout2.addView(linearLayout4);
                                        i11 = 0;
                                    }
                                    ms[] msVarArr = dy0.a;
                                    if (!ag1.a(str).f || dy0.h("camcorder_title_style")) {
                                        linearLayout = linearLayout2;
                                        z = false;
                                    } else {
                                        linearLayout = linearLayout2;
                                        z = true;
                                    }
                                    dg1 dg1Var = new dg1(contextThemeWrapper2, zf1Var3, i6, g, b, str.equals(zf1Var2.a), !z2 && z3, null);
                                    zf1Var = zf1Var2;
                                    StringBuilder sb = new StringBuilder();
                                    zf1VarArr = zf1VarArr2;
                                    sb.append(zf1Var3.b);
                                    sb.append((z2 || !z3) ? "" : ", Pro");
                                    dg1Var.setContentDescription(sb.toString());
                                    f = f2;
                                    i = i8;
                                    dg1Var.setOnClickListener(new View.OnClickListener() { // from class: cg1
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            Runnable runnable2 = runnableArr2[0];
                                            if (runnable2 != null) {
                                                runnable2.run();
                                            }
                                            String str2 = zf1Var3.a;
                                            if (!z) {
                                                t20Var2.a(str2);
                                            } else {
                                                a30 a30Var2 = u20Var.p;
                                                fu1.H(a30Var2.a, new v20(a30Var2, "camcorder_title_color", str2, 1), "Pro title styles", "camcorder_title_style");
                                            }
                                        }
                                    });
                                    arrayList2.add(dg1Var);
                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                    int round2 = Math.round(f * 3.0f);
                                    layoutParams.setMargins(round2, round2, round2, round2);
                                    linearLayout4.addView(dg1Var, layoutParams);
                                    i11++;
                                }
                                i8 = i;
                                linearLayout2 = linearLayout;
                                i10 = i12 + 1;
                                zf1VarArr2 = zf1VarArr;
                                i7 = i13;
                                length3 = i15;
                                f2 = f;
                                zf1Var2 = zf1Var;
                            }
                            zf1 zf1Var4 = zf1Var2;
                            int i16 = i7;
                            float f3 = f2;
                            LinearLayout linearLayout5 = linearLayout2;
                            while (linearLayout4 != null && i11 < 5) {
                                linearLayout4.addView(new View(contextThemeWrapper2), new LinearLayout.LayoutParams(0, 1, 1.0f));
                                i11++;
                            }
                            f2 = f3;
                            linearLayout2 = linearLayout5;
                            i4 = 2;
                            zf1Var2 = zf1Var4;
                            B2 = iArr;
                            length2 = i9;
                            i7 = i16 + 1;
                        }
                        LinearLayout linearLayout6 = linearLayout2;
                        if (c != null) {
                            lv0 lv0Var = new lv0(contextThemeWrapper2);
                            lv0Var.e("Title style");
                            int h = nv0.h(contextThemeWrapper2, CommonGatewayClient.CODE_400, nv0.e(contextThemeWrapper2));
                            nv0 nv0Var = new nv0(c, lv0Var.a, h, h);
                            int i17 = 24;
                            runnableArr2[0] = new o4(nv0Var, i17);
                            lv0Var.a(linearLayout6);
                            lv0Var.c("Done", new o4(nv0Var, i17), null, null);
                            nv0Var.f();
                            break;
                        } else {
                            ScrollView scrollView = new ScrollView(contextThemeWrapper2);
                            scrollView.addView(linearLayout6);
                            lw0 lw0Var = new lw0(mainActivity3, R.style.dialogTheme);
                            e5 e5Var = (e5) lw0Var.c;
                            e5Var.d = "Title style";
                            e5Var.r = scrollView;
                            lw0Var.g("Done", null);
                            j5 c3 = lw0Var.c();
                            runnableArr2[0] = new df1(c3, 1);
                            c3.show();
                            break;
                        }
                    } else {
                        final int i18 = B[i5];
                        dg1 dg1Var2 = new dg1(contextThemeWrapper, a2, i18, g, b, i18 == c2, false, ev.f(i18));
                        int i19 = c2;
                        zf1 zf1Var5 = a2;
                        int i20 = i5;
                        dg1Var2.setContentDescription(ev.f(i18));
                        dg1Var2.setOnClickListener(new View.OnClickListener() { // from class: bg1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i21;
                                ArrayList arrayList3 = arrayList;
                                int size2 = arrayList3.size();
                                int i22 = 0;
                                int i23 = 0;
                                while (true) {
                                    i21 = i18;
                                    if (i23 >= size2) {
                                        break;
                                    }
                                    Object obj3 = arrayList3.get(i23);
                                    i23++;
                                    dg1 dg1Var3 = (dg1) obj3;
                                    dg1Var3.t = dg1Var3.q == i21;
                                    dg1Var3.invalidate();
                                }
                                ArrayList arrayList4 = arrayList2;
                                int size3 = arrayList4.size();
                                while (i22 < size3) {
                                    Object obj4 = arrayList4.get(i22);
                                    i22++;
                                    dg1 dg1Var4 = (dg1) obj4;
                                    dg1Var4.q = i21;
                                    dg1Var4.invalidate();
                                }
                                t20Var.a(ev.e(i21));
                            }
                        });
                        arrayList.add(dg1Var2);
                        ArrayList arrayList3 = arrayList;
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                        int round3 = Math.round(3.0f * f2);
                        layoutParams2.setMargins(round3, round3, round3, round3);
                        linearLayout3.addView(dg1Var2, layoutParams2);
                        i5 = i20 + 1;
                        a2 = zf1Var5;
                        arrayList = arrayList3;
                        length = length;
                        c2 = i19;
                        t20Var = t20Var;
                        runnableArr = runnableArr;
                        contextThemeWrapper = contextThemeWrapper;
                        a = z2;
                    }
                }
                break;
            case 4:
                a30 a30Var2 = (a30) obj2;
                String str2 = (String) obj;
                fu1.H(a30Var2.a, new p20(a30Var2, 3), us1.O(str2), str2);
                break;
            case 5:
                LocaleAdapter.LocaleViewHolder.bind$lambda$0((o80) obj2, (LocalizationOption) obj, view);
                break;
            case 6:
                rm0 rm0Var = (rm0) obj2;
                int bindingAdapterPosition2 = ((qm0) obj).getBindingAdapterPosition();
                if (bindingAdapterPosition2 != -1) {
                    sm0 sm0Var = rm0Var.b;
                    n8 n8Var = xm0.m[bindingAdapterPosition2];
                    wz wzVar = sm0Var.a;
                    MainActivity mainActivity4 = (MainActivity) wzVar.b;
                    if (n8Var != ((rm0) wzVar.e).e) {
                        if (mainActivity4.b1 != null) {
                            String str3 = mainActivity4.V0;
                            if ((!dy0.e(str3) || fz.b(str3)) && !fz.c(n8Var, mainActivity4.b1.a1, mainActivity4.V0)) {
                                mainActivity4.M1 = SystemClock.elapsedRealtime() + 1000;
                            }
                        }
                        String str4 = mainActivity4.V0;
                        if (str4 != null && n8Var != null) {
                            TapeeApp.v.O(str4, (String) n8Var.q);
                        }
                        mainActivity4.k0();
                        break;
                    }
                }
                break;
            case 7:
                MainActivity mainActivity5 = (MainActivity) obj2;
                Runnable runnable2 = (Runnable) obj;
                bi1 bi1Var = mainActivity5.G0;
                if ((!bi1Var.c || (view == mainActivity5.B && bi1Var.b())) && view.isEnabled()) {
                    runnable2.run();
                    view.setAlpha(MainActivity.d0(view));
                    break;
                }
                break;
            case 8:
                MockReviewManager.createMockReviewView$lambda$5((RatingBar) obj2, (o80) obj, view);
                break;
            default:
                OnboardingActivity onboardingActivity = (OnboardingActivity) obj2;
                wu0 wu0Var = (wu0) obj;
                int i21 = OnboardingActivity.L;
                String str5 = wu0Var.a;
                r4 = kr1.k(onboardingActivity, str5) == 0 ? 1 : 0;
                ImageView imageView = wu0Var.c;
                if (r4 != 0) {
                    OnboardingActivity.q(imageView);
                    break;
                } else {
                    imageView.performHapticFeedback(1);
                    if (onboardingActivity.H.contains(str5)) {
                        OnboardingActivity.p(onboardingActivity);
                        break;
                    } else {
                        onboardingActivity.s(new String[]{str5});
                        break;
                    }
                }
        }
    }
}
