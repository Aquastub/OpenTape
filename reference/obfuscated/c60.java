package defpackage;

import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class c60 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float p;
    public final int q;
    public final int r;
    public final View s;
    public b60 t;
    public b60 u;
    public boolean v;
    public int w;
    public final int[] x = new int[2];

    public c60(View view) {
        this.s = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.p = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.q = tapTimeout;
        this.r = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        b60 b60Var = this.u;
        View view = this.s;
        if (b60Var != null) {
            view.removeCallbacks(b60Var);
        }
        b60 b60Var2 = this.t;
        if (b60Var2 != null) {
            view.removeCallbacks(b60Var2);
        }
    }

    public abstract h91 b();

    public abstract boolean c();

    public boolean f() {
        h91 b = b();
        if (b == null || !b.a()) {
            return true;
        }
        b.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c60.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.v = false;
        this.w = -1;
        b60 b60Var = this.t;
        if (b60Var != null) {
            this.s.removeCallbacks(b60Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
