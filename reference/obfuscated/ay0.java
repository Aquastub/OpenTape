package defpackage;

import android.app.Activity;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements Runnable {
    public final /* synthetic */ u70 p;
    public final /* synthetic */ View q;
    public final /* synthetic */ TextView r;
    public final /* synthetic */ View s;
    public final /* synthetic */ CharSequence t;
    public final /* synthetic */ String u;

    public /* synthetic */ ay0(u70 u70Var, View view, TextView textView, View view2, CharSequence charSequence, String str) {
        this.p = u70Var;
        this.q = view;
        this.r = textView;
        this.s = view2;
        this.t = charSequence;
        this.u = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u70 u70Var = this.p;
        u70Var.getClass();
        Activity activity = (Activity) u70Var.q;
        long i = z4.i();
        View view = this.q;
        TextView textView = this.r;
        View view2 = this.s;
        if (i > 0) {
            view.setVisibility(8);
            long j = (i + 999) / 1000;
            long j2 = j / 60;
            long j3 = j % 60;
            StringBuilder sb = new StringBuilder();
            tg1.w(sb, j2 < 10 ? "0" : "", j2, ":");
            sb.append(j3 < 10 ? "0" : "");
            sb.append(j3);
            String concat = "Free unlock in ".concat(sb.toString());
            textView.setText(concat);
            view2.setContentDescription(concat);
            view2.setEnabled(false);
            view2.setAlpha(0.6f);
            return;
        }
        if (z4.b != null || z4.j(activity)) {
            view.setVisibility(8);
            textView.setText(this.t);
            view2.setContentDescription(this.u);
            view2.setEnabled(true);
            view2.setAlpha(1.0f);
            return;
        }
        if (fz.e() && z4.c && z4.b == null && !z4.k && SystemClock.elapsedRealtime() >= z4.r) {
            Log.d("AdsManager", "Rewarded: tentativo di caricamento con il dialog aperto");
            z4.h(activity.getApplicationContext());
        }
        view.setVisibility(0);
        textView.setText("Loading ad…");
        view2.setContentDescription("Loading ad");
        view2.setEnabled(false);
        view2.setAlpha(0.6f);
    }
}
