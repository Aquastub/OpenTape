package defpackage;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.owner.tapee.Controls.OptionsTab;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.owner.tapee.Utils.TweakSlider;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class a30 {
    public static final String[] q = {"Look", "Color", "Text", "Audio"};
    public final MainActivity a;
    public final OptionsTab b;
    public final View c;
    public final LinearLayout d;
    public final ScrollView e;
    public final LinearLayout f;
    public final View g;
    public final LinearLayout h;
    public final View i;
    public boolean l;
    public boolean m;
    public HashMap n;
    public String o;
    public int j = 0;
    public int k = -1;
    public final p20 p = new p20(this, 6);

    public a30(MainActivity mainActivity) {
        this.a = mainActivity;
        OptionsTab optionsTab = (OptionsTab) mainActivity.findViewById(R.id.filter_options);
        this.b = optionsTab;
        this.c = mainActivity.findViewById(R.id.filter_options_panel);
        this.d = (LinearLayout) mainActivity.findViewById(R.id.filter_options_tabs);
        this.e = (ScrollView) mainActivity.findViewById(R.id.filter_options_scroll);
        this.f = (LinearLayout) mainActivity.findViewById(R.id.filter_options_list);
        this.g = mainActivity.findViewById(R.id.lut_tab);
        this.h = (LinearLayout) mainActivity.findViewById(R.id.lut_intensity_slot);
        View findViewById = mainActivity.findViewById(R.id.filter_options_reset);
        this.i = findViewById;
        kr1.t(findViewById);
        kr1.t(optionsTab);
        optionsTab.setOnClickListener(new o20(this, 1));
        findViewById.setOnClickListener(new o20(this, 2));
    }

    public static String a(float f) {
        return Math.round(f * 100.0f) + "%";
    }

    public static void q(View view) {
        view.setContentDescription(((Object) ((TextView) view.findViewById(R.id.option_title)).getText()) + ", Tapee Pro, locked");
    }

    public static void t(TweakSlider tweakSlider, View view) {
        float f = tweakSlider.D;
        boolean z = f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Math.abs(tweakSlider.C - f) < 0.005f;
        view.setEnabled(!z);
        view.setAlpha(z ? 0.28f : 0.85f);
    }

    public static void u(View view) {
        view.setEnabled(false);
        view.setAlpha(0.4f);
    }

    public static void v(View view, boolean z) {
        view.findViewById(R.id.option_modified_dot).setVisibility(z ? 0 : 4);
    }

    public static void w(View view, boolean z) {
        view.setActivated(z);
        ((SwitchCompat) view.findViewById(R.id.option_switch)).setChecked(z);
    }

    public final LinearLayout b(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundResource(R.drawable.tweak_card_bg);
        linearLayout2.setClipToOutline(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int childCount = linearLayout.getChildCount();
        int i = 0;
        boolean z = childCount > 0 && "section".equals(linearLayout.getChildAt(childCount + (-1)).getTag());
        if (childCount > 0 && !z) {
            i = (int) (l() * 6.0f);
        }
        layoutParams.topMargin = i;
        linearLayout.addView(linearLayout2, layoutParams);
        return linearLayout2;
    }

    public final View c(LinearLayout linearLayout, String str, String str2, int i, boolean z, Runnable runnable) {
        View g = g(linearLayout, str2, i);
        g.findViewById(R.id.option_global).setVisibility(0);
        boolean equals = "toggle_watermark".equals(str);
        MainActivity mainActivity = this.a;
        w(g, equals ? dy0.j(mainActivity.V0) : ((SharedPreferences) TapeeApp.v.q).getBoolean(str, z));
        ms b = (equals && dy0.d(mainActivity.V0)) ? null : dy0.b(str);
        if (b != null) {
            i((String) b.d, g);
        }
        if (b == null || dy0.h((String) b.d)) {
            g.setOnClickListener(new pe(g, str, 4, runnable));
            return g;
        }
        q(g);
        g.setOnClickListener(new pe(3, this, b, runnable));
        return g;
    }

    public final void d(LinearLayout linearLayout, k20 k20Var) {
        int i;
        String[] strArr = us1.u;
        String str = k20Var.a;
        float f = k20Var.b;
        float f2 = k20Var.c;
        View[] viewArr = new View[1];
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= 21) {
                i2 = -1;
                break;
            } else if (strArr[i2].equals(str)) {
                break;
            } else {
                i2++;
            }
        }
        String str2 = i2 >= 0 ? us1.v[i2] : str;
        String str3 = k20Var.a;
        int i3 = 0;
        while (true) {
            if (i3 >= 21) {
                break;
            }
            if (strArr[i3].equals(str3)) {
                i = i3;
                break;
            }
            i3++;
        }
        int i4 = i >= 0 ? us1.w[i] : 0;
        String str4 = str2;
        float f3 = k20Var.d;
        MainActivity mainActivity = this.a;
        View f4 = f(linearLayout, str4, i4, f, f2, f3, us1.h0(mainActivity.V0, k20Var), new x20(this, str, f, f2, viewArr, k20Var));
        viewArr[0] = f4;
        v(f4, us1.I(mainActivity.V0, k20Var));
        if (dy0.b.contains(str) && !dy0.d(mainActivity.V0)) {
            i(str, viewArr[0]);
        }
        if (dy0.g(mainActivity.V0, str)) {
            r(viewArr[0], us1.O(str), str);
        }
    }

    public final void e(LinearLayout linearLayout, String str, View view) {
        MainActivity mainActivity = this.a;
        TextView textView = new TextView(mainActivity);
        textView.setText(str);
        textView.setTextColor(mainActivity.getColor(R.color.settingsHeader));
        textView.setTextSize(2, 11.0f);
        textView.setTypeface(e31.a(mainActivity, R.font.figtree_semibold));
        textView.setLetterSpacing(0.08f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTag("section");
        int l = (int) (l() * 6.0f);
        textView.setPadding(l, 0, l, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = linearLayout.getChildCount() > 0 ? (int) (l() * 14.0f) : (int) (l() * 2.0f);
        layoutParams.bottomMargin = (int) (l() * 6.0f);
        if (view == null) {
            linearLayout.addView(textView, layoutParams);
            return;
        }
        textView.setTag(null);
        LinearLayout linearLayout2 = new LinearLayout(mainActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setTag("section");
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginEnd((int) (l() * 2.0f));
        linearLayout2.addView(view, layoutParams2);
        linearLayout.addView(linearLayout2, layoutParams);
    }

    public final View f(LinearLayout linearLayout, String str, int i, float f, float f2, float f3, float f4, z20 z20Var) {
        MainActivity mainActivity = this.a;
        View inflate = mainActivity.getLayoutInflater().inflate(R.layout.item_filter_slider, (ViewGroup) linearLayout, false);
        ((TextView) inflate.findViewById(R.id.option_title)).setText(str);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.option_icon);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(mainActivity.getColor(R.color.colorText)));
        TextView textView = (TextView) inflate.findViewById(R.id.option_value);
        ImageButton imageButton = (ImageButton) inflate.findViewById(R.id.option_reset);
        kr1.t(imageButton);
        TweakSlider tweakSlider = (TweakSlider) inflate.findViewById(R.id.option_slider);
        float f5 = f2 > f ? f2 - f : 1.0f;
        tweakSlider.setDefaultFraction((f3 - f) / f5);
        tweakSlider.setFraction((f4 - f) / f5);
        textView.setText(z20Var.n(f4));
        t(tweakSlider, imageButton);
        tweakSlider.setListener(new x20(f, f2, textView, z20Var, tweakSlider, imageButton));
        imageButton.setOnClickListener(new iq(tweakSlider, 1));
        h(linearLayout, inflate);
        return inflate;
    }

    public final View g(LinearLayout linearLayout, String str, int i) {
        MainActivity mainActivity = this.a;
        View inflate = mainActivity.getLayoutInflater().inflate(R.layout.item_filter_option, (ViewGroup) linearLayout, false);
        ((TextView) inflate.findViewById(R.id.option_title)).setText(str);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.option_icon);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(mainActivity.getColor(R.color.colorText)));
        qd.E((SwitchCompat) inflate.findViewById(R.id.option_switch));
        inflate.setContentDescription(str);
        pm1.m(inflate, new w20(0));
        h(linearLayout, inflate);
        w(inflate, false);
        return inflate;
    }

    public final void h(LinearLayout linearLayout, View view) {
        if (linearLayout.getChildCount() > 0) {
            View view2 = new View(this.a);
            view2.setBackgroundColor(318767103);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, Math.round(l())));
            layoutParams.leftMargin = (int) (l() * 10.0f);
            layoutParams.rightMargin = (int) (l() * 10.0f);
            linearLayout.addView(view2, layoutParams);
        }
        linearLayout.addView(view);
    }

    public final void i(String str, View view) {
        TextView textView = (TextView) view.findViewById(R.id.option_pro_badge);
        ms[] msVarArr = dy0.a;
        if (fz.a()) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (TapeeApp.v.H(str)) {
            textView.setText("1×");
            textView.setBackgroundResource(R.drawable.pro_tag_once_bg);
            textView.setTextColor(this.a.getColor(R.color.proAccent));
            textView.setLetterSpacing(0.04f);
            textView.setContentDescription("Unlocked until your next recording");
            TextView textView2 = (TextView) view.findViewById(R.id.option_sub);
            if (textView2 != null) {
                textView2.setText("Unlocked until your next recording");
                textView2.setVisibility(0);
            }
        }
    }

    public final void j() {
        MainActivity mainActivity = this.a;
        mainActivity.P();
        mainActivity.k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        int i;
        int i2;
        int i3;
        LinearLayout linearLayout;
        View view;
        boolean z;
        int i4;
        int i5;
        int i6;
        Boolean bool;
        final a30 a30Var = this;
        String[] strArr = us1.u;
        View view2 = a30Var.g;
        ScrollView scrollView = a30Var.e;
        LinearLayout linearLayout2 = a30Var.f;
        MainActivity mainActivity = a30Var.a;
        String str = mainActivity.V0;
        ArrayList arrayList = new ArrayList(4);
        boolean z2 = false;
        if (!a30Var.s().isEmpty() || ((bool = ar0.q) != null && bool.booleanValue() && j20.b(a30Var.a.V0))) {
            arrayList.add(0);
        }
        boolean z3 = true;
        if (mainActivity.B0.b()) {
            arrayList.add(1);
        }
        int i7 = 2;
        if (j20.g(str) || j20.f(str) || j20.e(str)) {
            arrayList.add(2);
        }
        f20 c = j20.c(str);
        if (c == null || (i = c.l) == 0) {
            i = 1;
        }
        if (i != 1) {
            arrayList.add(3);
        }
        if (!arrayList.isEmpty() && !arrayList.contains(Integer.valueOf(a30Var.j))) {
            a30Var.j = ((Integer) arrayList.get(0)).intValue();
        }
        LinearLayout linearLayout3 = a30Var.d;
        linearLayout3.removeAllViews();
        linearLayout3.setVisibility(arrayList.size() > 1 ? 0 : 8);
        float l = a30Var.l();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            final int intValue = ((Integer) obj).intValue();
            boolean z4 = intValue == a30Var.j ? z3 : z2;
            TextView textView = new TextView(mainActivity);
            textView.setText(q[intValue]);
            textView.setGravity(17);
            textView.setMinHeight((int) (32.0f * l));
            textView.setTextColor(mainActivity.getColor(z4 ? R.color.toggleOnInk : R.color.settingsHeader));
            textView.setTextSize(i7, 12.0f);
            textView.setTypeface(e31.a(mainActivity, R.font.figtree_semibold));
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setBackgroundResource(z4 ? R.drawable.tweak_tab_selected_bg : 0);
            textView.setSelected(z4);
            textView.setOnClickListener(new View.OnClickListener() { // from class: r20
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    a30 a30Var2 = a30.this;
                    int i9 = a30Var2.j;
                    int i10 = intValue;
                    if (i9 == i10) {
                        return;
                    }
                    a30Var2.j = i10;
                    a30Var2.k();
                }
            });
            linearLayout3.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            z2 = false;
            z3 = true;
            i7 = 2;
        }
        boolean z5 = a30Var.j == 1;
        scrollView.setVisibility(z5 ? 8 : 0);
        view2.setVisibility(z5 ? 0 : 8);
        View view3 = null;
        if (z5) {
            if (a30Var.j != a30Var.k) {
                view2.scrollTo(0, 0);
            }
            LinearLayout linearLayout4 = a30Var.h;
            linearLayout4.removeAllViews();
            MainActivity mainActivity2 = a30Var.a;
            ArrayList d = j20.d(mainActivity2.b1, mainActivity2.c1, mainActivity2.d1);
            int size2 = d.size();
            LinearLayout linearLayout5 = null;
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = d.get(i9);
                i9++;
                k20 k20Var = (k20) obj2;
                if (a30Var.o(k20Var)) {
                    if (linearLayout5 == null) {
                        a30Var.e(linearLayout4, "ADJUST", null);
                        linearLayout5 = a30Var.b(linearLayout4);
                    }
                    a30Var.d(linearLayout5, k20Var);
                }
            }
            View inflate = mainActivity.getLayoutInflater().inflate(R.layout.view_reset_button, (ViewGroup) linearLayout4, false);
            kr1.t(inflate);
            inflate.setContentDescription("Reset color grade");
            inflate.setOnClickListener(new o20(a30Var, 3));
            boolean p = a30Var.p();
            inflate.setEnabled(p);
            inflate.setAlpha(p ? 1.0f : 0.35f);
            a30Var.e(linearLayout4, "COLOR GRADE", inflate);
            wz wzVar = mainActivity.B0;
            if (wzVar.b()) {
                wzVar.d();
                wzVar.e();
                wzVar.a = true;
                wm0 wm0Var = (wm0) wzVar.d;
                wm0Var.g = true;
                if (wm0Var.f == null) {
                    wm0Var.d();
                } else {
                    wm0Var.b();
                }
            } else {
                wm0 wm0Var2 = (wm0) wzVar.d;
                wm0Var2.g = false;
                wm0Var2.c.removeCallbacks(wm0Var2.k);
                wzVar.a = false;
            }
        } else {
            wz wzVar2 = mainActivity.B0;
            wm0 wm0Var3 = (wm0) wzVar2.d;
            wm0Var3.g = false;
            wm0Var3.c.removeCallbacks(wm0Var3.k);
            wzVar2.a = false;
            if (a30Var.j != a30Var.k) {
                scrollView.scrollTo(0, 0);
            }
            linearLayout2.removeAllViews();
            if (arrayList.contains(Integer.valueOf(a30Var.j))) {
                int i10 = a30Var.j;
                if (i10 == 0) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList s = a30Var.s();
                    int size3 = s.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        Object obj3 = s.get(i11);
                        i11++;
                        k20 k20Var2 = (k20) obj3;
                        ((k20Var2.c > k20Var2.b ? 1 : (k20Var2.c == k20Var2.b ? 0 : -1)) > 0 ? arrayList2 : arrayList3).add(k20Var2);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj4 = arrayList2.get(i12);
                        i12++;
                        k20 k20Var3 = (k20) obj4;
                        String K = us1.K(k20Var3.a);
                        int size5 = arrayList3.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 < size5) {
                                Object obj5 = arrayList3.get(i13);
                                i13++;
                                if (((k20) obj5).a.equals(K)) {
                                    arrayList4.add(k20Var3);
                                    break;
                                }
                            }
                        }
                    }
                    arrayList2.removeAll(arrayList4);
                    Boolean bool2 = ar0.q;
                    boolean z6 = bool2 != null && bool2.booleanValue() && j20.b(a30Var.a.V0);
                    if (!arrayList2.isEmpty()) {
                        a30Var.e(linearLayout2, "ADJUST", null);
                        LinearLayout b = a30Var.b(linearLayout2);
                        int size6 = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size6) {
                            Object obj6 = arrayList2.get(i14);
                            i14++;
                            a30Var.d(b, (k20) obj6);
                        }
                    }
                    int i15 = 5;
                    if (!arrayList3.isEmpty()) {
                        a30Var.e(linearLayout2, "EFFECTS", null);
                        LinearLayout b2 = a30Var.b(linearLayout2);
                        int size7 = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size7) {
                            Object obj7 = arrayList3.get(i16);
                            i16++;
                            k20 k20Var4 = (k20) obj7;
                            String str2 = k20Var4.a;
                            int i17 = 0;
                            while (true) {
                                i2 = 21;
                                if (i17 >= 21) {
                                    i17 = -1;
                                    break;
                                } else if (strArr[i17].equals(str2)) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                            String str3 = i17 >= 0 ? us1.v[i17] : str2;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= i2) {
                                    i18 = -1;
                                    break;
                                } else {
                                    if (strArr[i18].equals(str2)) {
                                        break;
                                    }
                                    i18++;
                                    i2 = 21;
                                }
                            }
                            View g = a30Var.g(b2, str3, i18 >= 0 ? us1.w[i18] : 0);
                            w(g, us1.G(mainActivity.V0, k20Var4));
                            v(g, us1.I(mainActivity.V0, k20Var4));
                            if (us1.E(str2)) {
                                if (dy0.b.contains(str2) && !dy0.d(mainActivity.V0)) {
                                    a30Var.i(str2, g);
                                }
                                if (dy0.g(mainActivity.V0, str2)) {
                                    q(g);
                                    g.setOnClickListener(new hq(4, a30Var, str2));
                                } else {
                                    g.setOnClickListener(new pe(i15, a30Var, g, k20Var4));
                                }
                            } else {
                                w(g, false);
                                TextView textView2 = (TextView) g.findViewById(R.id.option_sub);
                                textView2.setText("Not available");
                                textView2.setVisibility(0);
                                u(g);
                            }
                            int size8 = arrayList4.size();
                            int i19 = 0;
                            while (i19 < size8) {
                                Object obj8 = arrayList4.get(i19);
                                i19++;
                                k20 k20Var5 = (k20) obj8;
                                if (str2.equals(us1.K(k20Var5.a))) {
                                    a30Var.d(b2, k20Var5);
                                }
                            }
                        }
                    }
                    if (z6) {
                        a30Var.e(linearLayout2, "SHAKE", null);
                        LinearLayout b3 = a30Var.b(linearLayout2);
                        a30Var.c(b3, "shake_amount", "Shake to intensify", R.drawable.ic_pref_shake, true, new p20(a30Var, i15));
                        if (((SharedPreferences) TapeeApp.v.q).getBoolean("shake_amount", true)) {
                            View f = a30Var.f(b3, "Shake strength", R.drawable.ic_pref_strength, 0.25f, 2.0f, 2.0f, dy0.f("shake_strength") ? 2.0f : Math.max(0.25f, Math.min(2.0f, ((SharedPreferences) TapeeApp.v.q).getFloat("shake_strength", 2.0f))), new io1(a30Var, 28));
                            a30Var.i("shake_strength", f);
                            if (dy0.f("shake_strength")) {
                                a30Var.r(f, "Shake strength", "shake_strength");
                            }
                        }
                    }
                } else if (i10 == 2) {
                    String str4 = mainActivity.V0;
                    boolean g2 = j20.g(str4);
                    boolean f2 = j20.f(str4);
                    boolean e = j20.e(str4);
                    if (g2) {
                        a30Var.e(linearLayout2, "LOGO", null);
                        a30Var.c(a30Var.b(linearLayout2), "toggle_watermark", "Tapee logo", R.drawable.ic_pref_watermark, true, new p20(a30Var, 2));
                    }
                    if (f2) {
                        a30Var.e(linearLayout2, "DATE & TIME", null);
                        LinearLayout b4 = a30Var.b(linearLayout2);
                        a30Var.c(b4, "show_osd", "Show OSD", R.drawable.ic_pref_visibility, true, new p20(a30Var, 2));
                        boolean q2 = j20.q(str4);
                        String str5 = mainActivity.V0;
                        if (j20.f(str5)) {
                            int i20 = 0;
                            for (String str6 : mainActivity.getResources().getStringArray(R.array.osd_values)) {
                                if (j20.a(str5, str6)) {
                                    i20++;
                                }
                            }
                            if (i20 >= 2) {
                                String[] stringArray = mainActivity.getResources().getStringArray(R.array.osd_names);
                                String[] stringArray2 = mainActivity.getResources().getStringArray(R.array.osd_values);
                                ArrayList arrayList5 = new ArrayList(stringArray2.length);
                                ArrayList arrayList6 = new ArrayList(stringArray2.length);
                                for (int i21 = 0; i21 < stringArray2.length; i21++) {
                                    if (j20.a(mainActivity.V0, stringArray2[i21])) {
                                        arrayList5.add(stringArray[i21]);
                                        arrayList6.add(stringArray2[i21]);
                                    }
                                }
                                if (arrayList6.size() >= 2) {
                                    String[] strArr2 = (String[]) arrayList5.toArray(new String[0]);
                                    String[] strArr3 = (String[]) arrayList6.toArray(new String[0]);
                                    String k = j20.k(mainActivity.V0);
                                    View n = a30Var.n(b4, "OSD layout", R.drawable.ic_pref_layout);
                                    TextView textView3 = (TextView) n.findViewById(R.id.option_value);
                                    textView3.setText(kr1.r(k, strArr2, strArr3));
                                    String str7 = mainActivity.V0;
                                    ms[] msVarArr = dy0.a;
                                    boolean a = fz.a();
                                    CharSequence[] charSequenceArr = new CharSequence[strArr2.length];
                                    int i22 = 0;
                                    while (i22 < strArr2.length) {
                                        if (iv0.y(strArr3[i22])) {
                                            String str8 = strArr3[i22];
                                            view = n;
                                            f20 c2 = j20.c(str7);
                                            if (!(c2 != null && str8 != null && str8.equals(c2.f) && dy0.e(str7))) {
                                                z = true;
                                                charSequenceArr[i22] = (a && z) ? ey0.a(mainActivity, strArr2[i22]) : strArr2[i22];
                                                i22++;
                                                n = view;
                                            }
                                        } else {
                                            view = n;
                                        }
                                        z = false;
                                        charSequenceArr[i22] = (a && z) ? ey0.a(mainActivity, strArr2[i22]) : strArr2[i22];
                                        i22++;
                                        n = view;
                                    }
                                    view3 = n;
                                    a30Var = this;
                                    view3.setOnClickListener(new n20(this, charSequenceArr, strArr3, k, str7, strArr2, textView3));
                                }
                                View view4 = view3;
                                if (!(j20.g(str4) && (j20.q(str4) || ((j20.e(str4) && ((SharedPreferences) TapeeApp.v.q).getBoolean("camcorder_title", false)) || dy0.j(str4))))) {
                                    u(view4);
                                }
                            }
                        }
                        String k2 = j20.k(str4);
                        if (iv0.A(k2) && !"vhs3".equals(k2)) {
                            String str9 = mainActivity.V0;
                            View g3 = a30Var.g(b4, "Rec time", R.drawable.ic_pref_timer);
                            int i23 = 1;
                            w(g3, ((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str9, "rectime"), true));
                            v(g3, j20.f(str9) && !((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str9, "rectime"), true));
                            g3.setOnClickListener(new l20(a30Var, str9, g3, i23));
                            if (!q2) {
                                u(g3);
                            }
                        }
                        if (iv0.A(j20.k(str4))) {
                            linearLayout = b4;
                            View c3 = a30Var.c(linearLayout, "osd_zoom", "Zoom bar", R.drawable.ic_pref_zoom, true, new p20(a30Var, 2));
                            if (!q2) {
                                u(c3);
                            }
                        } else {
                            linearLayout = b4;
                        }
                        a30Var.c(linearLayout, "change_year", "Vintage date", R.drawable.ic_pref_custom_calendar, false, new p20(a30Var, 2));
                        View n2 = a30Var.n(linearLayout, "Custom date", R.drawable.ic_pref_edit_calendar);
                        ((TextView) n2.findViewById(R.id.option_value)).setText(us1.N());
                        final ms b5 = dy0.b("custom_date_full");
                        final boolean z7 = (b5 == null || dy0.h((String) b5.d)) ? false : true;
                        if (b5 != null) {
                            a30Var.i((String) b5.d, n2);
                        }
                        n2.setOnClickListener(new View.OnClickListener() { // from class: q20
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view5) {
                                a30 a30Var2 = a30.this;
                                MainActivity mainActivity3 = a30Var2.a;
                                if (!z7) {
                                    us1.c0(mainActivity3, new p20(a30Var2, 2));
                                } else {
                                    fu1.G(mainActivity3, b5, new p20(a30Var2, 1));
                                }
                            }
                        });
                        if (!((SharedPreferences) TapeeApp.v.q).getBoolean("change_year", false) && (dy0.b("custom_date_full") == null || dy0.h("custom_date_full"))) {
                            u(n2);
                        }
                    }
                    if (e) {
                        a30Var.e(linearLayout2, "TITLE", null);
                        LinearLayout b6 = a30Var.b(linearLayout2);
                        a30Var.c(b6, "camcorder_title", "Camcorder title", R.drawable.ic_pref_title, false, new p20(a30Var, 2));
                        View n3 = a30Var.n(b6, "Title text", R.drawable.ic_pref_edit_title);
                        TextView textView4 = (TextView) n3.findViewById(R.id.option_value);
                        textView4.setMaxEms(7);
                        textView4.setEllipsize(TextUtils.TruncateAt.END);
                        yf1 d2 = ag1.d(TapeeApp.v.y());
                        String P = iv0.P(((SharedPreferences) TapeeApp.v.q).getString("camcorder_title_text", null));
                        if (P == null) {
                            P = "Home Video";
                        }
                        String b7 = ag1.b(d2, P);
                        Typeface g4 = ag1.g(mainActivity, d2);
                        SpannableString spannableString = new SpannableString(b7);
                        if (g4 != null) {
                            i3 = 0;
                            spannableString.setSpan(new y20(g4), 0, b7.length(), 33);
                        } else {
                            i3 = 0;
                        }
                        textView4.setText(spannableString);
                        n3.setOnClickListener(new o20(a30Var, i3));
                        final String[] strArr4 = new String[13];
                        final CharSequence[] charSequenceArr2 = new CharSequence[13];
                        final boolean[] zArr = new boolean[13];
                        for (int i24 = 0; i24 < 13; i24++) {
                            yf1 yf1Var = ag1.a[i24];
                            strArr4[i24] = yf1Var.a;
                            String str10 = yf1Var.b;
                            Typeface g5 = ag1.g(mainActivity, yf1Var);
                            SpannableString spannableString2 = new SpannableString(str10);
                            if (g5 != null) {
                                spannableString2.setSpan(new y20(g5), 0, str10.length(), 33);
                            }
                            charSequenceArr2[i24] = spannableString2;
                            zArr[i24] = yf1Var.e;
                        }
                        View n4 = a30Var.n(b6, "Title font", R.drawable.ic_pref_title_font);
                        final TextView textView5 = (TextView) n4.findViewById(R.id.option_value);
                        String y = TapeeApp.v.y();
                        int i25 = 0;
                        while (true) {
                            if (i25 >= 13) {
                                i25 = 0;
                                break;
                            } else if (strArr4[i25].equals(y)) {
                                break;
                            } else {
                                i25++;
                            }
                        }
                        textView5.setText(charSequenceArr2[i25]);
                        a30Var = this;
                        n4.setOnClickListener(new View.OnClickListener() { // from class: m20
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.CharSequence[]] */
                            /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.CharSequence] */
                            /* JADX WARN: Type inference failed for: r14v0 */
                            /* JADX WARN: Type inference failed for: r14v1 */
                            /* JADX WARN: Type inference failed for: r14v5, types: [android.text.SpannableStringBuilder] */
                            /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence[]] */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view5) {
                                char c4;
                                ?? r14;
                                a30 a30Var2 = a30.this;
                                MainActivity mainActivity3 = a30Var2.a;
                                String y2 = TapeeApp.v.y();
                                char c5 = 5;
                                b20 b20Var = new b20(5);
                                TextView textView6 = textView5;
                                ?? r8 = charSequenceArr2;
                                String[] strArr5 = strArr4;
                                s20 s20Var = new s20(textView6, r8, strArr5);
                                ms[] msVarArr2 = dy0.a;
                                boolean a2 = fz.a();
                                ?? r11 = new CharSequence[13];
                                int i26 = 0;
                                for (int i27 = 13; i26 < i27; i27 = 13) {
                                    if (a2 || !zArr[i26]) {
                                        c4 = c5;
                                        r14 = r8[i26];
                                    } else {
                                        ?? r13 = r8[i26];
                                        int[] iArr = ey0.t;
                                        r14 = new SpannableStringBuilder(r13).append((CharSequence) "  ").append((CharSequence) "PRO");
                                        int length = r13.length();
                                        c4 = c5;
                                        r14.setSpan(new ey0(mainActivity3), length + 2, length + 5, 33);
                                    }
                                    r11[i26] = r14;
                                    i26++;
                                    c5 = c4;
                                }
                                kr1.J(mainActivity3, "Title font", r11, kr1.A(y2, strArr5), new oh(b20Var, strArr5, new u20(a30Var2), "camcorder_title_font", new l4(6, a30Var2, s20Var), r11));
                            }
                        });
                        View n5 = a30Var.n(b6, "Title style", R.drawable.ic_pref_title_color);
                        o4 o4Var = new o4((TextView) n5.findViewById(R.id.option_value), 15);
                        o4Var.run();
                        n5.setOnClickListener(new hq(3, a30Var, o4Var));
                        if (!((SharedPreferences) TapeeApp.v.q).getBoolean("camcorder_title", false)) {
                            u(n3);
                            u(n4);
                            u(n5);
                        }
                    }
                } else if (i10 == 3) {
                    String str11 = mainActivity.V0;
                    LinearLayout b8 = a30Var.b(linearLayout2);
                    String str12 = mainActivity.V0;
                    View g6 = a30Var.g(b8, "Vintage audio", R.drawable.ic_pref_audio);
                    w(g6, j20.h(str12));
                    f20 c4 = j20.c(str12);
                    if (c4 == null || (i4 = c4.l) == 0) {
                        i4 = 1;
                    }
                    v(g6, (i4 != 1) && !j20.h(str12));
                    g6.setOnClickListener(new l20(a30Var, str12, g6, 2));
                    f20 c5 = j20.c(str11);
                    if (c5 == null || (i5 = c5.l) == 0) {
                        i5 = 1;
                    }
                    if (i5 == 2) {
                        String str13 = mainActivity.V0;
                        View g7 = a30Var.g(b8, "Zoom audio", R.drawable.ic_pref_zoom);
                        f20 c6 = j20.c(str13);
                        if (c6 == null || (i6 = c6.l) == 0) {
                            i6 = 1;
                        }
                        w(g7, (i6 == 2) && j20.h(str13) && ((SharedPreferences) TapeeApp.v.q).getBoolean(io1.v(str13, "zoom_audio"), true));
                        v(g7, j20.i(str13));
                        g7.setOnClickListener(new l20(a30Var, g7, str13));
                        if (!j20.h(str11)) {
                            u(g7);
                        }
                    }
                }
            }
        }
        a30Var.k = a30Var.j;
    }

    public final float l() {
        return this.a.getResources().getDisplayMetrics().density;
    }

    public final void m() {
        MainActivity mainActivity = this.a;
        wz wzVar = mainActivity.B0;
        wm0 wm0Var = (wm0) wzVar.d;
        wm0Var.g = false;
        wm0Var.c.removeCallbacks(wm0Var.k);
        wzVar.a = false;
        if (this.c.getVisibility() == 0) {
            this.m = false;
            float[] X = mainActivity.X(40.0f);
            this.c.animate().translationX(X[0]).translationY(X[1]).alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(90L).withEndAction(new p20(this, 4));
            if (!mainActivity.s0) {
                mainActivity.f(null, true);
            }
            this.b.setOpen(false);
        }
    }

    public final View n(LinearLayout linearLayout, String str, int i) {
        MainActivity mainActivity = this.a;
        View inflate = mainActivity.getLayoutInflater().inflate(R.layout.item_filter_option, (ViewGroup) linearLayout, false);
        ((TextView) inflate.findViewById(R.id.option_title)).setText(str);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.option_icon);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(mainActivity.getColor(R.color.colorText)));
        inflate.findViewById(R.id.option_switch).setVisibility(8);
        inflate.findViewById(R.id.option_value).setVisibility(0);
        h(linearLayout, inflate);
        return inflate;
    }

    public final boolean o(k20 k20Var) {
        String str = k20Var.a;
        if ("lut_intensity".equals(str)) {
            return true;
        }
        return ("saturation".equals(str) || "blacks".equals(str) || "whites".equals(str)) && this.a.B0.b();
    }

    public final boolean p() {
        MainActivity mainActivity = this.a;
        c30 c30Var = mainActivity.b1;
        if (c30Var == null) {
            return false;
        }
        String str = mainActivity.V0;
        n8 n8Var = c30Var.a1;
        n8 a = xm0.a(str, n8Var);
        if (n8Var == null) {
            n8Var = xm0.a;
        }
        return a != n8Var;
    }

    public final void r(View view, String str, String str2) {
        view.findViewById(R.id.option_slider).setEnabled(false);
        view.findViewById(R.id.option_reset).setVisibility(4);
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        view.setBackgroundResource(typedValue.resourceId);
        view.setOnClickListener(new pe(this, str, 6, str2));
    }

    public final ArrayList s() {
        ArrayList arrayList = new ArrayList();
        MainActivity mainActivity = this.a;
        ArrayList d = j20.d(mainActivity.b1, mainActivity.c1, mainActivity.d1);
        int size = d.size();
        int i = 0;
        while (i < size) {
            Object obj = d.get(i);
            i++;
            k20 k20Var = (k20) obj;
            if (!o(k20Var)) {
                arrayList.add(k20Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0094, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a30.x():void");
    }
}
