package defpackage;

import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class b8 extends rk implements k7 {
    public z7 s;
    public final a8 t;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [a8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b8(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130968974(0x7f04018e, float:1.7546617E38)
            if (r6 != 0) goto L15
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L16
        L15:
            r2 = r6
        L16:
            r4.<init>(r5, r2)
            a8 r2 = new a8
            r2.<init>()
            r4.t = r2
            o7 r4 = r4.c()
            if (r6 != 0) goto L34
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L34:
            r5 = r4
            z7 r5 = (defpackage.z7) r5
            r5.h0 = r6
            r4.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b8.<init>(android.content.Context, int):void");
    }

    @Override // defpackage.rk, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        z7 z7Var = (z7) c();
        z7Var.x();
        ((ViewGroup) z7Var.P.findViewById(R.id.content)).addView(view, layoutParams);
        z7Var.B.a(z7Var.A.getCallback());
    }

    public final o7 c() {
        if (this.s == null) {
            d71 d71Var = o7.p;
            this.s = new z7(getContext(), getWindow(), this, this);
        }
        return this.s;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return zu0.L(this.t, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        z7 z7Var = (z7) c();
        z7Var.x();
        return z7Var.A.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().b();
    }

    @Override // defpackage.rk, android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().a();
        super.onCreate(bundle);
        c().d();
    }

    @Override // defpackage.rk, android.app.Dialog
    public final void onStop() {
        super.onStop();
        z7 z7Var = (z7) c();
        z7Var.B();
        w1 w1Var = z7Var.D;
        if (w1Var != null) {
            w1Var.o(false);
        }
    }

    @Override // defpackage.k7
    public final r2 onWindowStartingSupportActionMode(q2 q2Var) {
        return null;
    }

    @Override // defpackage.rk, android.app.Dialog
    public void setContentView(int i) {
        b();
        c().h(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        c().l(getContext().getString(i));
    }

    @Override // defpackage.rk, android.app.Dialog
    public void setContentView(View view) {
        b();
        c().j(view);
    }

    @Override // defpackage.rk, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        c().k(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().l(charSequence);
    }

    @Override // defpackage.k7
    public final void onSupportActionModeFinished(r2 r2Var) {
    }

    @Override // defpackage.k7
    public final void onSupportActionModeStarted(r2 r2Var) {
    }
}
