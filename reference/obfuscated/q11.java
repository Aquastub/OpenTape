package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class q11 extends x0 {
    public final r11 d;
    public final WeakHashMap e = new WeakHashMap();

    public q11(r11 r11Var) {
        this.d = r11Var;
    }

    @Override // defpackage.x0
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        x0 x0Var = (x0) this.e.get(view);
        return x0Var != null ? x0Var.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // defpackage.x0
    public final io1 b(View view) {
        x0 x0Var = (x0) this.e.get(view);
        return x0Var != null ? x0Var.b(view) : super.b(view);
    }

    @Override // defpackage.x0
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        x0 x0Var = (x0) this.e.get(view);
        if (x0Var != null) {
            x0Var.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // defpackage.x0
    public final void d(View view, l1 l1Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = l1Var.a;
        r11 r11Var = this.d;
        RecyclerView recyclerView = r11Var.d;
        RecyclerView recyclerView2 = r11Var.d;
        boolean O = recyclerView.O();
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        if (O || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().W(view, l1Var);
        x0 x0Var = (x0) this.e.get(view);
        if (x0Var != null) {
            x0Var.d(view, l1Var);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // defpackage.x0
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        x0 x0Var = (x0) this.e.get(view);
        if (x0Var != null) {
            x0Var.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // defpackage.x0
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        x0 x0Var = (x0) this.e.get(viewGroup);
        return x0Var != null ? x0Var.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.x0
    public final boolean g(View view, int i, Bundle bundle) {
        r11 r11Var = this.d;
        RecyclerView recyclerView = r11Var.d;
        RecyclerView recyclerView2 = r11Var.d;
        if (recyclerView.O() || recyclerView2.getLayoutManager() == null) {
            return super.g(view, i, bundle);
        }
        x0 x0Var = (x0) this.e.get(view);
        if (x0Var != null) {
            if (x0Var.g(view, i, bundle)) {
                return true;
            }
        } else if (super.g(view, i, bundle)) {
            return true;
        }
        f fVar = recyclerView2.getLayoutManager().b.r;
        return false;
    }

    @Override // defpackage.x0
    public final void h(View view, int i) {
        x0 x0Var = (x0) this.e.get(view);
        if (x0Var != null) {
            x0Var.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // defpackage.x0
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        x0 x0Var = (x0) this.e.get(view);
        if (x0Var != null) {
            x0Var.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
