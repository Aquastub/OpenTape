package defpackage;

import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class od0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ BottomSheetBehavior q;

    public /* synthetic */ od0(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.p = i;
        this.q = bottomSheetBehavior;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        BottomSheetBehavior bottomSheetBehavior = this.q;
        switch (i) {
            case 0:
                bottomSheetBehavior.d(5);
                break;
            default:
                bottomSheetBehavior.d(5);
                break;
        }
    }
}
