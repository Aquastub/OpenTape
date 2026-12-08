package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.owner.tapee.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class pm1 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final dm1 e = new dm1();

    public static gn1 a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        gn1 gn1Var = (gn1) a.get(view);
        if (gn1Var != null) {
            return gn1Var;
        }
        gn1 gn1Var2 = new gn1(view);
        a.put(view, gn1Var2);
        return gn1Var2;
    }

    public static void b(View view, hq1 hq1Var) {
        WindowInsets f = hq1Var.f();
        if (f != null) {
            WindowInsets a2 = Build.VERSION.SDK_INT >= 30 ? mm1.a(view, f) : em1.a(view, f);
            if (a2.equals(f)) {
                return;
            }
            hq1.g(view, a2);
        }
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = om1.d;
        om1 om1Var = (om1) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (om1Var == null) {
            om1Var = new om1();
            om1Var.a = null;
            om1Var.b = null;
            om1Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, om1Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = om1Var.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = om1.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (om1Var.a == null) {
                            om1Var.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = om1.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                om1Var.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    om1Var.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a2 = om1Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (om1Var.b == null) {
                    om1Var.b = new SparseArray();
                }
                om1Var.b.put(keyCode, new WeakReference(a2));
            }
        }
        return a2 != null;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return lm1.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = km1.a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(g8 g8Var) {
        return Build.VERSION.SDK_INT >= 31 ? nm1.a(g8Var) : (String[]) g8Var.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void h(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                obtain.setContentChangeTypes(i);
                if (z) {
                    obtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            obtain2.setContentChangeTypes(i);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    public static jn i(g8 g8Var, jn jnVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + jnVar + ", view=" + g8Var.getClass().getSimpleName() + "[" + g8Var.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return nm1.b(g8Var, jnVar);
        }
        if (((gf1) g8Var.getTag(R.id.tag_on_receive_content_listener)) == null) {
            return g8Var.b(jnVar);
        }
        jn a2 = gf1.a(g8Var, jnVar);
        if (a2 == null) {
            return null;
        }
        return g8Var.b(a2);
    }

    public static void j(View view, int i) {
        ArrayList f = f(view);
        for (int i2 = 0; i2 < f.size(); i2++) {
            if (((f1) f.get(i2)).a() == i) {
                f.remove(i2);
                return;
            }
        }
    }

    public static void k(View view, f1 f1Var, v1 v1Var) {
        f1 f1Var2 = new f1(null, f1Var.b, null, v1Var, f1Var.c);
        View.AccessibilityDelegate d2 = d(view);
        x0 x0Var = d2 == null ? null : d2 instanceof w0 ? ((w0) d2).a : new x0(d2);
        if (x0Var == null) {
            x0Var = new x0();
        }
        m(view, x0Var);
        j(view, f1Var2.a());
        f(view).add(f1Var2);
        h(view, 0);
    }

    public static void l(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            lm1.b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void m(View view, x0 x0Var) {
        if (x0Var == null && (d(view) instanceof w0)) {
            x0Var = new x0();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(x0Var == null ? null : x0Var.b);
    }

    public static void n(View view, CharSequence charSequence) {
        new cm1(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).f(view, charSequence);
        dm1 dm1Var = e;
        if (charSequence == null) {
            dm1Var.p.remove(view);
            view.removeOnAttachStateChangeListener(dm1Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(dm1Var);
        } else {
            dm1Var.p.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(dm1Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(dm1Var);
            }
        }
    }
}
