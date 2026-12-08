package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fu0 implements OnBackAnimationCallback {
    public final /* synthetic */ du0 a;
    public final /* synthetic */ du0 b;
    public final /* synthetic */ eu0 c;
    public final /* synthetic */ eu0 d;

    public fu0(du0 du0Var, du0 du0Var2, eu0 eu0Var, eu0 eu0Var2) {
        this.a = du0Var;
        this.b = du0Var2;
        this.c = eu0Var;
        this.d = eu0Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new ib(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new ib(backEvent));
    }
}
