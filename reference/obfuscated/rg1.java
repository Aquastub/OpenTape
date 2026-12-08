package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.owner.tapee.R;
import com.superwall.sdk.billing.GoogleBillingWrapperKt;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class rg1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static rg1 A;
    public static rg1 z;
    public final View p;
    public final CharSequence q;
    public final int r;
    public final qg1 s;
    public final qg1 t;
    public int u;
    public int v;
    public sg1 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v0, types: [qg1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [qg1] */
    public rg1(View view, CharSequence charSequence) {
        final int i = 0;
        this.s = new Runnable(this) { // from class: qg1
            public final /* synthetic */ rg1 q;

            {
                this.q = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                rg1 rg1Var = this.q;
                switch (i2) {
                    case 0:
                        rg1Var.c(false);
                        break;
                    default:
                        rg1Var.a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.t = new Runnable(this) { // from class: qg1
            public final /* synthetic */ rg1 q;

            {
                this.q = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i2;
                rg1 rg1Var = this.q;
                switch (i22) {
                    case 0:
                        rg1Var.c(false);
                        break;
                    default:
                        rg1Var.a();
                        break;
                }
            }
        };
        this.p = view;
        this.q = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = qm1.a;
        this.r = Build.VERSION.SDK_INT >= 28 ? g9.l(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.y = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(rg1 rg1Var) {
        rg1 rg1Var2 = z;
        if (rg1Var2 != null) {
            rg1Var2.p.removeCallbacks(rg1Var2.s);
        }
        z = rg1Var;
        if (rg1Var != null) {
            rg1Var.p.postDelayed(rg1Var.s, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        rg1 rg1Var = A;
        View view = this.p;
        if (rg1Var == this) {
            A = null;
            sg1 sg1Var = this.w;
            if (sg1Var != null) {
                View view2 = sg1Var.b;
                if (view2.getParent() != null) {
                    ((WindowManager) sg1Var.a.getSystemService("window")).removeView(view2);
                }
                this.w = null;
                this.y = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (z == this) {
            b(null);
        }
        view.removeCallbacks(this.t);
    }

    public final void c(boolean z2) {
        int height;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.p;
        if (view.isAttachedToWindow()) {
            b(null);
            rg1 rg1Var = A;
            if (rg1Var != null) {
                rg1Var.a();
            }
            A = this;
            this.x = z2;
            sg1 sg1Var = new sg1(view.getContext());
            this.w = sg1Var;
            int i6 = this.u;
            int i7 = this.v;
            boolean z3 = this.x;
            View view2 = sg1Var.b;
            ViewParent parent = view2.getParent();
            Context context = sg1Var.a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            sg1Var.c.setText(this.q);
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            WindowManager.LayoutParams layoutParams = sg1Var.d;
            layoutParams.token = applicationWindowToken;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i6 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i7 + dimensionPixelOffset2;
                i = i7 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z3 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i5 = 1;
            } else {
                Rect rect = sg1Var.e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = i6;
                    i3 = i;
                    i4 = 0;
                    i5 = 1;
                } else {
                    Resources resources = context.getResources();
                    i5 = 1;
                    i2 = i6;
                    i3 = i;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i4 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = sg1Var.g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = sg1Var.f;
                view.getLocationOnScreen(iArr2);
                int i8 = iArr2[i4] - iArr[i4];
                iArr2[i4] = i8;
                iArr2[i5] = iArr2[i5] - iArr[i5];
                layoutParams.x = (i8 + i2) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, i4);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i9 = iArr2[i5];
                int i10 = ((i9 + i3) - dimensionPixelOffset3) - measuredHeight;
                int i11 = i9 + height + dimensionPixelOffset3;
                if (z3) {
                    if (i10 >= 0) {
                        layoutParams.y = i10;
                    } else {
                        layoutParams.y = i11;
                    }
                } else if (measuredHeight + i11 <= rect.height()) {
                    layoutParams.y = i11;
                } else {
                    layoutParams.y = i10;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.x) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = pm1.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i5) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = GoogleBillingWrapperKt.PRODUCTS_QUERY_TIMEOUT_MS;
                }
                j2 = j - longPressTimeout;
            }
            qg1 qg1Var = this.t;
            view.removeCallbacks(qg1Var);
            view.postDelayed(qg1Var, j2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (java.lang.Math.abs(r5 - r3.v) <= r2) goto L30;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onHover(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            sg1 r4 = r3.w
            r0 = 0
            if (r4 == 0) goto La
            boolean r4 = r3.x
            if (r4 == 0) goto La
            goto L6f
        La:
            android.view.View r4 = r3.p
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L25
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L25
            goto L6f
        L25:
            int r1 = r5.getAction()
            r2 = 7
            if (r1 == r2) goto L38
            r4 = 10
            if (r1 == r4) goto L31
            goto L6f
        L31:
            r4 = 1
            r3.y = r4
            r3.a()
            return r0
        L38:
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L6f
            sg1 r4 = r3.w
            if (r4 != 0) goto L6f
            float r4 = r5.getX()
            int r4 = (int) r4
            float r5 = r5.getY()
            int r5 = (int) r5
            boolean r1 = r3.y
            if (r1 != 0) goto L66
            int r1 = r3.u
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.r
            if (r1 > r2) goto L66
            int r1 = r3.v
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r1 <= r2) goto L6f
        L66:
            r3.u = r4
            r3.v = r5
            r3.y = r0
            b(r3)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg1.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.u = view.getWidth() / 2;
        this.v = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
