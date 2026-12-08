package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.DefaultLifecycleObserver;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cy implements DefaultLifecycleObserver {
    public final /* synthetic */ nj0 p;

    public cy(EmojiCompatInitializer emojiCompatInitializer, nj0 nj0Var) {
        this.p = nj0Var;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(uj0 uj0Var) {
        (Build.VERSION.SDK_INT >= 28 ? al.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ey(0), 500L);
        this.p.b(this);
    }
}
