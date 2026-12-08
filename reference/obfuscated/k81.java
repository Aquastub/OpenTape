package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class k81 extends x0 {
    public final /* synthetic */ SwitchCompat d;

    public k81(SwitchCompat switchCompat) {
        this.d = switchCompat;
    }

    @Override // defpackage.x0
    public final void d(View view, l1 l1Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = l1Var.a;
        this.a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        l1Var.i(Switch.class.getName());
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.d.isChecked());
    }
}
