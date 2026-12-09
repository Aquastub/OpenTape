package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController.RecycleListView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class u8 implements a9, DialogInterface.OnClickListener {
    public j5 p;
    public v8 q;
    public CharSequence r;
    public final /* synthetic */ b9 s;

    public u8(b9 b9Var) {
        this.s = b9Var;
    }

    @Override // defpackage.a9
    public final boolean a() {
        j5 j5Var = this.p;
        if (j5Var != null) {
            return j5Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.a9
    public final int b() {
        return 0;
    }

    @Override // defpackage.a9
    public final void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.a9
    public final void dismiss() {
        j5 j5Var = this.p;
        if (j5Var != null) {
            j5Var.dismiss();
            this.p = null;
        }
    }

    @Override // defpackage.a9
    public final CharSequence e() {
        return this.r;
    }

    @Override // defpackage.a9
    public final Drawable f() {
        return null;
    }

    @Override // defpackage.a9
    public final void g(CharSequence charSequence) {
        this.r = charSequence;
    }

    @Override // defpackage.a9
    public final void i(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.a9
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.a9
    public final void k(int i, int i2) {
        if (this.q == null) {
            return;
        }
        b9 b9Var = this.s;
        lw0 lw0Var = new lw0(b9Var.getPopupContext());
        e5 e5Var = (e5) lw0Var.c;
        CharSequence charSequence = this.r;
        if (charSequence != null) {
            e5Var.d = charSequence;
        }
        v8 v8Var = this.q;
        int selectedItemPosition = b9Var.getSelectedItemPosition();
        e5Var.p = v8Var;
        e5Var.q = this;
        e5Var.t = selectedItemPosition;
        e5Var.s = true;
        j5 c = lw0Var.c();
        this.p = c;
        AlertController.RecycleListView alertController$RecycleListView = c.u.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.p.show();
    }

    @Override // defpackage.a9
    public final int l() {
        return 0;
    }

    @Override // defpackage.a9
    public final void m(ListAdapter listAdapter) {
        this.q = (v8) listAdapter;
    }

    @Override // defpackage.a9
    public final void o(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        b9 b9Var = this.s;
        b9Var.setSelection(i);
        if (b9Var.getOnItemClickListener() != null) {
            b9Var.performItemClick(null, i, this.q.getItemId(i));
        }
        dismiss();
    }
}
