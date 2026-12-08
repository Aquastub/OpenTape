package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.google.protobuf.DescriptorProtos;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class k00 extends x0 {
    public static final Rect n = new Rect(DescriptorProtos.Edition.EDITION_MAX_VALUE, DescriptorProtos.Edition.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final po o = new po(9);
    public static final po p = new po(10);
    public final AccessibilityManager h;
    public final Chip i;
    public j00 j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    public k00(Chip chip) {
        this.i = chip;
        this.h = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap weakHashMap = pm1.a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    @Override // defpackage.x0
    public final io1 b(View view) {
        if (this.j == null) {
            this.j = new j00(this);
        }
        return this.j;
    }

    @Override // defpackage.x0
    public final void d(View view, l1 l1Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, l1Var.a);
        p(l1Var);
    }

    public final boolean j(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        r(i, false);
        t(i, 8);
        return true;
    }

    public final l1 k(int i) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        l1 l1Var = new l1(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        l1Var.i("android.view.View");
        Rect rect = n;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        Chip chip = this.i;
        obtain.setParent(chip);
        q(i, l1Var);
        if (l1Var.g() == null && obtain.getContentDescription() == null) {
            t0.r("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        Rect rect2 = this.e;
        l1Var.f(rect2);
        if (rect2.equals(rect)) {
            t0.r("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            t0.r("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((actions & 128) != 0) {
            t0.r("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        obtain.setPackageName(chip.getContext().getPackageName());
        l1Var.b = i;
        obtain.setSource(chip, i);
        if (this.k == i) {
            obtain.setAccessibilityFocused(true);
            l1Var.a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            l1Var.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            l1Var.a(2);
        } else if (obtain.isFocusable()) {
            l1Var.a(1);
        }
        obtain.setFocused(z);
        int[] iArr = this.g;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            l1Var.f(rect3);
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                obtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view = (View) parent;
                            if (view.getAlpha() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || view.getVisibility() != 0) {
                                break;
                            }
                            parent = view.getParent();
                        } else if (parent != null) {
                            obtain.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return l1Var;
    }

    public abstract void l(ArrayList arrayList);

    public final boolean m(int i, Rect rect) {
        Object obj;
        l1 l1Var;
        int i2;
        Object obj2;
        l1 l1Var2;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        ga1 ga1Var = new ga1();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ga1Var.b(((Integer) arrayList.get(i3)).intValue(), k(((Integer) arrayList.get(i3)).intValue()));
        }
        int i4 = this.l;
        int i5 = Integer.MIN_VALUE;
        if (i4 == Integer.MIN_VALUE) {
            l1Var = null;
        } else {
            int i6 = xc.i(ga1Var.r, i4, ga1Var.p);
            if (i6 < 0 || (obj = ga1Var.q[i6]) == kr1.e) {
                obj = null;
            }
            l1Var = (l1) obj;
        }
        po poVar = o;
        po poVar2 = p;
        Chip chip = this.i;
        int i7 = -1;
        if (i == 1 || i == 2) {
            WeakHashMap weakHashMap = pm1.a;
            boolean z = chip.getLayoutDirection() == 1;
            poVar2.getClass();
            int i8 = ga1Var.r;
            ArrayList arrayList2 = new ArrayList(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                arrayList2.add((l1) ga1Var.c(i9));
            }
            Collections.sort(arrayList2, new k50(z, poVar));
            if (i == 1) {
                i2 = 0;
                int size = arrayList2.size();
                if (l1Var != null) {
                    size = arrayList2.indexOf(l1Var);
                }
                int i10 = size - 1;
                obj2 = i10 >= 0 ? arrayList2.get(i10) : null;
            } else {
                if (i != 2) {
                    t0.k("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                    return false;
                }
                int size2 = arrayList2.size();
                int lastIndexOf = (l1Var == null ? -1 : arrayList2.lastIndexOf(l1Var)) + 1;
                i2 = 0;
                obj2 = lastIndexOf < size2 ? arrayList2.get(lastIndexOf) : null;
            }
            l1Var2 = (l1) obj2;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                t0.k("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            Rect rect2 = new Rect();
            int i11 = this.l;
            if (i11 != Integer.MIN_VALUE) {
                n(i11).f(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = chip.getWidth();
                int height = chip.getHeight();
                if (i == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i == 33) {
                    rect2.set(0, height, width, height);
                } else if (i == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        t0.k("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i != 130) {
                    t0.k("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    return false;
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            poVar2.getClass();
            int i12 = ga1Var.r;
            Rect rect4 = new Rect();
            l1Var2 = null;
            for (int i13 = 0; i13 < i12; i13++) {
                l1 l1Var3 = (l1) ga1Var.c(i13);
                if (l1Var3 != l1Var) {
                    poVar.getClass();
                    l1Var3.f(rect4);
                    if (sc.D(i, rect2, rect4)) {
                        if (sc.D(i, rect2, rect3) && !sc.i(i, rect2, rect4, rect3)) {
                            if (!sc.i(i, rect2, rect3, rect4)) {
                                int F = sc.F(i, rect2, rect4);
                                int H = sc.H(i, rect2, rect4);
                                int i14 = (H * H) + (F * 13 * F);
                                int F2 = sc.F(i, rect2, rect3);
                                int H2 = sc.H(i, rect2, rect3);
                                if (i14 >= (H2 * H2) + (F2 * 13 * F2)) {
                                }
                            }
                        }
                        rect3.set(rect4);
                        l1Var2 = l1Var3;
                    }
                }
            }
            i2 = 0;
        }
        l1 l1Var4 = l1Var2;
        if (l1Var4 != null) {
            int i15 = ga1Var.r;
            int i16 = i2;
            while (true) {
                if (i16 >= i15) {
                    break;
                }
                if (ga1Var.q[i16] == l1Var4) {
                    i7 = i16;
                    break;
                }
                i16++;
            }
            i5 = ga1Var.p[i7];
        }
        return s(i5);
    }

    public final l1 n(int i) {
        if (i != -1) {
            return k(i);
        }
        Chip chip = this.i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(chip);
        l1 l1Var = new l1(obtain);
        WeakHashMap weakHashMap = pm1.a;
        chip.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            t0.r("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            l1Var.a.addChild(chip, ((Integer) arrayList.get(i2)).intValue());
        }
        return l1Var;
    }

    public abstract boolean o(int i, int i2);

    public abstract void q(int i, l1 l1Var);

    public final boolean s(int i) {
        int i2;
        Chip chip = this.i;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        r(i, true);
        t(i, 8);
        return true;
    }

    public final void t(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            obtain = AccessibilityEvent.obtain(i2);
            l1 n2 = n(i);
            obtain.getText().add(n2.g());
            AccessibilityNodeInfo accessibilityNodeInfo = n2.a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                t0.r("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                return;
            } else {
                obtain.setClassName(accessibilityNodeInfo.getClassName());
                obtain.setSource(view, i);
                obtain.setPackageName(view.getContext().getPackageName());
            }
        } else {
            obtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }

    public void p(l1 l1Var) {
    }

    public void r(int i, boolean z) {
    }
}
