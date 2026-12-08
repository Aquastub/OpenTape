package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.google.protobuf.CodedOutputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ng1 implements View.OnClickListener {
    public final f2 p;
    public final /* synthetic */ pg1 q;

    public ng1(pg1 pg1Var) {
        this.q = pg1Var;
        Context context = pg1Var.a.getContext();
        CharSequence charSequence = pg1Var.h;
        f2 f2Var = new f2();
        f2Var.e = CodedOutputStream.DEFAULT_BUFFER_SIZE;
        f2Var.g = CodedOutputStream.DEFAULT_BUFFER_SIZE;
        f2Var.l = null;
        f2Var.m = null;
        f2Var.n = false;
        f2Var.o = false;
        f2Var.p = 16;
        f2Var.i = context;
        f2Var.a = charSequence;
        this.p = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        pg1 pg1Var = this.q;
        Window.Callback callback = pg1Var.k;
        if (callback == null || !pg1Var.l) {
            return;
        }
        callback.onMenuItemSelected(0, this.p);
    }
}
