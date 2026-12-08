package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandlerKt;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lk implements kk, ViewTreeObserver.OnDrawListener, Runnable {
    public final long p = SystemClock.uptimeMillis() + PaywallMessageHandlerKt.TEMPLATE_OPEN_WAIT_MS;
    public Runnable q;
    public boolean r;
    public final /* synthetic */ qk s;

    public lk(qk qkVar) {
        this.s = qkVar;
    }

    public final void a(View view) {
        if (this.r) {
            return;
        }
        this.r = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.q = runnable;
        View decorView = this.s.getWindow().getDecorView();
        decorView.getClass();
        if (!this.r) {
            decorView.postOnAnimation(new o4(this, 7));
        } else if (ef0.J(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.q;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.p) {
                this.r = false;
                this.s.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.q = null;
        c80 fullyDrawnReporter = this.s.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.a) {
            z = fullyDrawnReporter.b;
        }
        if (z) {
            this.r = false;
            this.s.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
