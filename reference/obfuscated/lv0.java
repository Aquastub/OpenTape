package defpackage;

import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.owner.tapee.R;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lv0 {
    public final LinearLayout a;
    public final Context b;
    public final float c;

    public lv0(ContextThemeWrapper contextThemeWrapper) {
        this.b = contextThemeWrapper;
        this.c = contextThemeWrapper.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.overlay_dialog_bg);
        linearLayout.setClipToOutline(true);
    }

    public final void a(ViewGroup viewGroup) {
        ScrollView scrollView = new ScrollView(this.b);
        scrollView.setScrollbarFadingEnabled(true);
        scrollView.setOverScrollMode(2);
        scrollView.addView(viewGroup, new FrameLayout.LayoutParams(-1, -2));
        this.a.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
    }

    public final TextView b(String str, Runnable runnable) {
        Context context = this.b;
        TextView textView = new TextView(context);
        textView.setText(str.toUpperCase(Locale.ROOT));
        textView.setTextColor(context.getColor(R.color.colorText));
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(e31.a(context, R.font.figtree_semibold), 0);
        textView.setLetterSpacing(0.04f);
        textView.setGravity(17);
        textView.setMinHeight(d(48));
        textView.setMinWidth(d(64));
        textView.setPadding(d(14), 0, d(14), 0);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        textView.setBackgroundResource(typedValue.resourceId);
        textView.setOnClickListener(new kv0(0, runnable));
        return textView;
    }

    public final void c(String str, Runnable runnable, String str2, Runnable runnable2) {
        LinearLayout linearLayout = new LinearLayout(this.b);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(8388629);
        linearLayout.setPadding(d(8), d(4), d(8), d(8));
        linearLayout.addView(b(str, runnable));
        if (str2 != null) {
            linearLayout.addView(b(str2, runnable2));
        }
        this.a.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    public final int d(int i) {
        return Math.round(i * this.c);
    }

    public final void e(String str) {
        Context context = this.b;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(context.getColor(R.color.colorText));
        textView.setTextSize(2, 18.0f);
        textView.setTypeface(e31.a(context, R.font.montserrat_semibold));
        int d = d(22);
        textView.setPadding(d, d(20), d, d(10));
        this.a.addView(textView, new LinearLayout.LayoutParams(-1, -2));
    }
}
