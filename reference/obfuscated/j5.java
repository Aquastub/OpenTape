package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.owner.tapee.R;
import com.sun.jna.Function;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class j5 extends b8 implements DialogInterface {
    public final h5 u;

    public j5(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, f(contextThemeWrapper, i));
        this.u = new h5(getContext(), this, getWindow());
    }

    public static int f(Context context, int i) {
        if (((i >>> 24) & Function.USE_VARARGS) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final Button e(int i) {
        h5 h5Var = this.u;
        if (i == -3) {
            return h5Var.o;
        }
        if (i == -2) {
            return h5Var.l;
        }
        if (i == -1) {
            return h5Var.i;
        }
        h5Var.getClass();
        return null;
    }

    @Override // defpackage.b8, defpackage.rk, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        h5 h5Var = this.u;
        h5Var.b.setContentView(h5Var.z);
        Context context = h5Var.a;
        Window window = h5Var.c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = h5Var.g;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !h5.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (h5Var.h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (h5Var.f != null) {
                ((LinearLayout.LayoutParams) ((dk0) viewGroup.getLayoutParams())).weight = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup b = h5.b(findViewById6, findViewById3);
        ViewGroup b2 = h5.b(findViewById7, findViewById4);
        ViewGroup b3 = h5.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        h5Var.r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        h5Var.r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b2.findViewById(android.R.id.message);
        h5Var.v = textView;
        if (textView != null) {
            CharSequence charSequence = h5Var.e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                h5Var.r.removeView(h5Var.v);
                if (h5Var.f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) h5Var.r.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(h5Var.r);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(h5Var.f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) b3.findViewById(android.R.id.button1);
        h5Var.i = button;
        y1 y1Var = h5Var.F;
        button.setOnClickListener(y1Var);
        boolean isEmpty = TextUtils.isEmpty(h5Var.j);
        Button button2 = h5Var.i;
        if (isEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText(h5Var.j);
            h5Var.i.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) b3.findViewById(android.R.id.button2);
        h5Var.l = button3;
        button3.setOnClickListener(y1Var);
        boolean isEmpty2 = TextUtils.isEmpty(h5Var.m);
        Button button4 = h5Var.l;
        if (isEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(h5Var.m);
            h5Var.l.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) b3.findViewById(android.R.id.button3);
        h5Var.o = button5;
        button5.setOnClickListener(y1Var);
        boolean isEmpty3 = TextUtils.isEmpty(h5Var.p);
        Button button6 = h5Var.o;
        if (isEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(h5Var.p);
            h5Var.o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = h5Var.i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = h5Var.l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = h5Var.o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            b3.setVisibility(8);
        }
        if (h5Var.w != null) {
            b.addView(h5Var.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            h5Var.t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(h5Var.d) || !h5Var.D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                h5Var.t.setVisibility(8);
                b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                h5Var.u = textView2;
                textView2.setText(h5Var.d);
                Drawable drawable = h5Var.s;
                if (drawable != null) {
                    h5Var.t.setImageDrawable(drawable);
                } else {
                    h5Var.u.setPadding(h5Var.t.getPaddingLeft(), h5Var.t.getPaddingTop(), h5Var.t.getPaddingRight(), h5Var.t.getPaddingBottom());
                    h5Var.t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (b == null || b.getVisibility() == 8) ? 0 : 1;
        boolean z3 = b3.getVisibility() != 8;
        if (!z3 && (findViewById = b2.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = h5Var.r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = (h5Var.e == null && h5Var.f == null) ? null : b.findViewById(R.id.titleDividerNoCustom);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = b2.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = h5Var.f;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.p, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.q);
        }
        if (!z2) {
            View view2 = h5Var.f;
            if (view2 == null) {
                view2 = h5Var.r;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = pm1.a;
                view2.setScrollIndicators(i2 | i3, 3);
                if (findViewById11 != null) {
                    b2.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    b2.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = h5Var.f;
        if (alertController$RecycleListView2 == null || (listAdapter = h5Var.x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = h5Var.y;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.u.r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.u.r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.b8, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h5 h5Var = this.u;
        h5Var.d = charSequence;
        TextView textView = h5Var.u;
        if (textView != null) {
            textView.setText(charSequence);
        }
        h5Var.c.setTitle(charSequence);
    }
}
