package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cl0 implements View.OnTouchListener {
    public final /* synthetic */ dl0 p;

    public cl0(dl0 dl0Var) {
        this.p = dl0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        dl0 dl0Var = this.p;
        zk0 zk0Var = dl0Var.G;
        Handler handler = dl0Var.K;
        m8 m8Var = dl0Var.O;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && m8Var != null && m8Var.isShowing() && x >= 0 && x < m8Var.getWidth() && y >= 0 && y < m8Var.getHeight()) {
            handler.postDelayed(zk0Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(zk0Var);
        return false;
    }
}
