package defpackage;

import android.hardware.display.DisplayManager;
import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jn0 implements DisplayManager.DisplayListener {
    public final /* synthetic */ MainActivity a;

    public jn0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        af O;
        byte[] bArr = MainActivity.U1;
        MainActivity mainActivity = this.a;
        int x = mainActivity.x();
        if (x == mainActivity.s1) {
            return;
        }
        mainActivity.s1 = x;
        if (mainActivity.I0 || (O = mainActivity.O()) == null) {
            return;
        }
        O.U(x);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
