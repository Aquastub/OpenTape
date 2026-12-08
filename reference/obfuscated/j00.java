package defpackage;

import android.os.Bundle;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class j00 extends io1 {
    public final /* synthetic */ k00 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j00(k00 k00Var) {
        super(3);
        this.s = k00Var;
    }

    @Override // defpackage.io1
    public final boolean K(int i, int i2, Bundle bundle) {
        int i3;
        k00 k00Var = this.s;
        Chip chip = k00Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = pm1.a;
            return chip.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return k00Var.s(i);
        }
        if (i2 == 2) {
            return k00Var.j(i);
        }
        if (i2 != 64) {
            if (i2 != 128) {
                return k00Var.o(i, i2);
            }
            if (k00Var.k != i) {
                return false;
            }
            k00Var.k = Integer.MIN_VALUE;
            chip.invalidate();
            k00Var.t(i, 65536);
            return true;
        }
        AccessibilityManager accessibilityManager = k00Var.h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = k00Var.k) == i) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            k00Var.k = Integer.MIN_VALUE;
            chip.invalidate();
            k00Var.t(i3, 65536);
        }
        k00Var.k = i;
        chip.invalidate();
        k00Var.t(i, 32768);
        return true;
    }

    @Override // defpackage.io1
    public final l1 t(int i) {
        return new l1(AccessibilityNodeInfo.obtain(this.s.n(i).a));
    }

    @Override // defpackage.io1
    public final l1 w(int i) {
        k00 k00Var = this.s;
        int i2 = i == 2 ? k00Var.k : k00Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return t(i2);
    }
}
