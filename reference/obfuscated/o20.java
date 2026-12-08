package defpackage;

import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.protobuf.CodedOutputStream;
import com.owner.tapee.MainActivity;
import com.owner.tapee.R;
import com.owner.tapee.TapeeApp;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o20 implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ a30 q;

    public /* synthetic */ o20(a30 a30Var, int i) {
        this.p = i;
        this.q = a30Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        a30 a30Var = this.q;
        switch (i) {
            case 0:
                MainActivity mainActivity = a30Var.a;
                p20 p20Var = new p20(a30Var, 2);
                mv0 c = nv0.c(mainActivity);
                ContextThemeWrapper d = c != null ? nv0.d(mainActivity, c) : mainActivity;
                float f = mainActivity.getResources().getDisplayMetrics().density;
                int color = mainActivity.getColor(R.color.colorText);
                LinearLayout linearLayout = new LinearLayout(d);
                linearLayout.setOrientation(1);
                int i2 = (int) (22.0f * f);
                int i3 = (int) (6.0f * f);
                linearLayout.setPadding(i2, i3, i2, 0);
                yf1 d2 = ag1.d(TapeeApp.v.y());
                Typeface g = ag1.g(mainActivity, d2);
                final boolean z = d2.d;
                EditText editText = new EditText(d);
                editText.setSingleLine(true);
                editText.setInputType((z ? CodedOutputStream.DEFAULT_BUFFER_SIZE : 8192) | 524289);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new InputFilter() { // from class: re
                    @Override // android.text.InputFilter
                    public final CharSequence filter(CharSequence charSequence, int i4, int i5, Spanned spanned, int i6, int i7) {
                        StringBuilder sb = null;
                        for (int i8 = i4; i8 < i5; i8++) {
                            char charAt = charSequence.charAt(i8);
                            char c2 = (charAt < ' ' || charAt > '~') ? (char) 0 : charAt;
                            if (z && c2 >= 'a' && c2 <= 'z') {
                                c2 = (char) (c2 - ' ');
                            }
                            if (c2 != charAt && sb == null) {
                                sb = new StringBuilder(i5 - i4);
                                sb.append(charSequence, i4, i8);
                            }
                            if (sb != null && c2 != 0) {
                                sb.append(c2);
                            }
                        }
                        return sb;
                    }
                }, new InputFilter.LengthFilter(20)});
                editText.setTypeface(g);
                editText.setTextColor(color);
                editText.setHintTextColor(mainActivity.getColor(R.color.colorTextSecondary));
                editText.setHint(ag1.b(d2, "Home Video"));
                String P = iv0.P(((SharedPreferences) TapeeApp.v.q).getString("camcorder_title_text", null));
                editText.setText(ag1.b(d2, P != null ? P : "Home Video"));
                editText.setSelection(editText.length());
                linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
                TextView textView = new TextView(d);
                textView.setText("PRESETS");
                textView.setTextColor(mainActivity.getColor(R.color.settingsHeader));
                textView.setTextSize(2, 10.0f);
                textView.setTypeface(textView.getTypeface(), 1);
                textView.setLetterSpacing(0.08f);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = (int) (f * 12.0f);
                layoutParams.bottomMargin = i3;
                linearLayout.addView(textView, layoutParams);
                HorizontalScrollView horizontalScrollView = new HorizontalScrollView(d);
                horizontalScrollView.setHorizontalScrollBarEnabled(false);
                LinearLayout linearLayout2 = new LinearLayout(d);
                linearLayout2.setOrientation(0);
                String[] strArr = oi1.a;
                int i4 = 0;
                while (i4 < 7) {
                    String str = strArr[i4];
                    String[] strArr2 = strArr;
                    TextView textView2 = new TextView(d);
                    int i5 = i4;
                    textView2.setText(ag1.b(d2, str));
                    textView2.setTextColor(color);
                    float f2 = f;
                    textView2.setTextSize(2, 12.0f);
                    if (g != null) {
                        textView2.setTypeface(g);
                    }
                    textView2.setBackgroundResource(R.drawable.reset_chip_bg);
                    int i6 = (int) (f2 * 10.0f);
                    textView2.setPadding(i6, i3, i6, i3);
                    textView2.setOnClickListener(new pe(0, editText, d2, str));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.rightMargin = i3;
                    linearLayout2.addView(textView2, layoutParams2);
                    i4 = i5 + 1;
                    f = f2;
                    strArr = strArr2;
                }
                float f3 = f;
                horizontalScrollView.addView(linearLayout2);
                linearLayout.addView(horizontalScrollView);
                p4 p4Var = new p4(4, editText, p20Var);
                if (c != null) {
                    linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), (int) (8.0f * f3));
                    lv0 lv0Var = new lv0(d);
                    lv0Var.e("Camcorder title");
                    int h = nv0.h(d, CommonGatewayClient.CODE_400, nv0.e(d));
                    nv0 nv0Var = new nv0(c, lv0Var.a, h, h);
                    lv0Var.a(linearLayout);
                    lv0Var.c("Cancel", new o4(nv0Var, 24), "Save", new p4(5, nv0Var, p4Var));
                    nv0Var.f();
                    break;
                } else {
                    lw0 lw0Var = new lw0(mainActivity, R.style.dialogTheme);
                    e5 e5Var = (e5) lw0Var.c;
                    e5Var.d = "Camcorder title";
                    e5Var.r = linearLayout;
                    lw0Var.h("Save", new qe(p4Var, 0));
                    lw0Var.g("Cancel", null);
                    lw0Var.i();
                    break;
                }
            case 1:
                MainActivity mainActivity2 = a30Var.a;
                if (mainActivity2.b1 != null || mainActivity2.c1 != null) {
                    bi1 bi1Var = mainActivity2.G0;
                    if (bi1Var == null || !bi1Var.c) {
                        view.performHapticFeedback(1);
                        View view2 = a30Var.c;
                        if (view2.getVisibility() == 0) {
                            a30Var.m();
                            break;
                        } else {
                            mainActivity2.F();
                            wm0 wm0Var = (wm0) mainActivity2.B0.d;
                            wm0Var.j++;
                            wm0Var.f = null;
                            wm0Var.d.clear();
                            if (wm0Var.g) {
                                wm0Var.d();
                            }
                            a30Var.k();
                            a30Var.m = true;
                            view2.animate().cancel();
                            view2.setVisibility(0);
                            view2.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            float[] X = mainActivity2.X(40.0f);
                            view2.setTranslationX(X[0]);
                            view2.setTranslationY(X[1]);
                            view2.animate().translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).alpha(1.0f).setDuration(90L).withEndAction(null);
                            mainActivity2.f(mainActivity2.findViewById(R.id.filter_options_frame), true);
                            a30Var.b.setOpen(true);
                            break;
                        }
                    }
                }
                break;
            case 2:
                p20 p20Var2 = a30Var.p;
                View view3 = a30Var.i;
                MainActivity mainActivity3 = a30Var.a;
                HashMap hashMap = a30Var.n;
                if (hashMap != null) {
                    String str2 = a30Var.o;
                    a30Var.n = null;
                    a30Var.o = null;
                    view3.removeCallbacks(p20Var2);
                    if (str2 != null && str2.equals(mainActivity3.V0)) {
                        SharedPreferences.Editor edit = ((SharedPreferences) TapeeApp.v.q).edit();
                        for (Map.Entry entry : hashMap.entrySet()) {
                            Object value = entry.getValue();
                            if (value instanceof Boolean) {
                                edit.putBoolean((String) entry.getKey(), ((Boolean) value).booleanValue());
                            } else if (value instanceof Float) {
                                edit.putFloat((String) entry.getKey(), ((Float) value).floatValue());
                            } else if (value instanceof Integer) {
                                edit.putInt((String) entry.getKey(), ((Integer) value).intValue());
                            } else if (value instanceof Long) {
                                edit.putLong((String) entry.getKey(), ((Long) value).longValue());
                            } else if (value instanceof String) {
                                edit.putString((String) entry.getKey(), (String) value);
                            }
                        }
                        edit.apply();
                        a30Var.j();
                    }
                    a30Var.x();
                    break;
                } else {
                    String str3 = mainActivity3.V0;
                    io1 io1Var = TapeeApp.v;
                    io1Var.getClass();
                    String str4 = "fx_" + str3 + "_";
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry<String, ?> entry2 : ((SharedPreferences) io1Var.q).getAll().entrySet()) {
                        if (entry2.getKey().startsWith(str4) && entry2.getValue() != null) {
                            hashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    c30 c30Var = mainActivity3.b1;
                    fl1 fl1Var = mainActivity3.c1;
                    ze1 ze1Var = mainActivity3.d1;
                    String[] strArr3 = j20.a;
                    if (str3 != null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        if (c30Var != null) {
                            linkedHashSet.addAll(Collections.unmodifiableSet(((LinkedHashMap) c30Var.D0.q).keySet()));
                        }
                        if (fl1Var != null) {
                            linkedHashSet.addAll(Collections.unmodifiableSet(((LinkedHashMap) fl1Var.t0.q).keySet()));
                        }
                        if (ze1Var != null) {
                            linkedHashSet.addAll(ze1Var.M());
                        }
                        linkedHashSet.add("rectime");
                        linkedHashSet.add("vintage_audio");
                        linkedHashSet.add("zoom_audio");
                        linkedHashSet.add("osd_layout");
                        SharedPreferences.Editor edit2 = ((SharedPreferences) TapeeApp.v.q).edit();
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            edit2.remove(io1.v(str3, (String) it.next()));
                        }
                        edit2.apply();
                    }
                    if (str3 != null) {
                        TapeeApp.v.O(str3, null);
                    }
                    a30Var.n = hashMap2.isEmpty() ? null : hashMap2;
                    a30Var.o = str3;
                    a30Var.j();
                    view3.removeCallbacks(p20Var2);
                    if (a30Var.n != null) {
                        view3.postDelayed(p20Var2, 4000L);
                    }
                    a30Var.x();
                    break;
                }
                break;
            default:
                MainActivity mainActivity4 = a30Var.a;
                if (a30Var.p()) {
                    String str5 = mainActivity4.V0;
                    if (str5 != null) {
                        TapeeApp.v.O(str5, null);
                    }
                    mainActivity4.k0();
                    break;
                }
                break;
        }
    }
}
