package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.google.protobuf.DescriptorProtos;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class dl0 implements h91 {
    public static final Method P;
    public static final Method Q;
    public al0 C;
    public View D;
    public AdapterView.OnItemClickListener E;
    public AdapterView.OnItemSelectedListener F;
    public final Handler K;
    public Rect M;
    public boolean N;
    public final m8 O;
    public final Context p;
    public ListAdapter q;
    public ww r;
    public int u;
    public int v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final int s = -2;
    public int t = -2;
    public final int w = 1002;
    public int A = 0;
    public final int B = DescriptorProtos.Edition.EDITION_MAX_VALUE;
    public final zk0 G = new zk0(this, 1);
    public final cl0 H = new cl0(this);
    public final bl0 I = new bl0(this);
    public final zk0 J = new zk0(this, 0);
    public final Rect L = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                P = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                Q = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public dl0(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.p = context;
        this.K = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sz0.o, i, 0);
        this.u = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.v = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.x = true;
        }
        obtainStyledAttributes.recycle();
        m8 m8Var = new m8(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, sz0.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            m8Var.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        m8Var.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : vs.H(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.O = m8Var;
        m8Var.setInputMethodMode(1);
    }

    @Override // defpackage.h91
    public final boolean a() {
        return this.O.isShowing();
    }

    public final int b() {
        return this.u;
    }

    public final void d(int i) {
        this.u = i;
    }

    @Override // defpackage.h91
    public final void dismiss() {
        m8 m8Var = this.O;
        m8Var.dismiss();
        m8Var.setContentView(null);
        this.r = null;
        this.K.removeCallbacks(this.G);
    }

    public final Drawable f() {
        return this.O.getBackground();
    }

    public final void i(int i) {
        this.v = i;
        this.x = true;
    }

    public final int l() {
        if (this.x) {
            return this.v;
        }
        return 0;
    }

    public void m(ListAdapter listAdapter) {
        al0 al0Var = this.C;
        if (al0Var == null) {
            this.C = new al0(this);
        } else {
            ListAdapter listAdapter2 = this.q;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(al0Var);
            }
        }
        this.q = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.C);
        }
        ww wwVar = this.r;
        if (wwVar != null) {
            wwVar.setAdapter(this.q);
        }
    }

    @Override // defpackage.h91
    public final ww n() {
        return this.r;
    }

    public final void o(Drawable drawable) {
        this.O.setBackgroundDrawable(drawable);
    }

    public ww p(Context context, boolean z) {
        return new ww(context, z);
    }

    public final void q(int i) {
        Drawable background = this.O.getBackground();
        if (background == null) {
            this.t = i;
            return;
        }
        Rect rect = this.L;
        background.getPadding(rect);
        this.t = rect.left + rect.right + i;
    }

    @Override // defpackage.h91
    public final void show() {
        int i;
        int paddingBottom;
        ww wwVar;
        ww wwVar2 = this.r;
        Context context = this.p;
        m8 m8Var = this.O;
        if (wwVar2 == null) {
            ww p = p(context, !this.N);
            this.r = p;
            p.setAdapter(this.q);
            this.r.setOnItemClickListener(this.E);
            this.r.setFocusable(true);
            this.r.setFocusableInTouchMode(true);
            this.r.setOnItemSelectedListener(new yk0(this));
            this.r.setOnScrollListener(this.I);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.F;
            if (onItemSelectedListener != null) {
                this.r.setOnItemSelectedListener(onItemSelectedListener);
            }
            m8Var.setContentView(this.r);
        }
        Drawable background = m8Var.getBackground();
        Rect rect = this.L;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.x) {
                this.v = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = m8Var.getMaxAvailableHeight(this.D, this.v, m8Var.getInputMethodMode() == 2);
        int i3 = this.s;
        if (i3 == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i4 = this.t;
            int a = this.r.a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), maxAvailableHeight);
            paddingBottom = a + (a > 0 ? this.r.getPaddingBottom() + this.r.getPaddingTop() + i : 0);
        }
        boolean z = m8Var.getInputMethodMode() == 2;
        m8Var.setWindowLayoutType(this.w);
        if (m8Var.isShowing()) {
            if (this.D.isAttachedToWindow()) {
                int i5 = this.t;
                if (i5 == -1) {
                    i5 = -1;
                } else if (i5 == -2) {
                    i5 = this.D.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i6 = this.t;
                    if (z) {
                        m8Var.setWidth(i6 == -1 ? -1 : 0);
                        m8Var.setHeight(0);
                    } else {
                        m8Var.setWidth(i6 == -1 ? -1 : 0);
                        m8Var.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                m8Var.setOutsideTouchable(true);
                int i7 = i5;
                View view = this.D;
                int i8 = this.u;
                int i9 = this.v;
                int i10 = i7 < 0 ? -1 : i7;
                if (i3 < 0) {
                    i3 = -1;
                }
                m8Var.update(view, i8, i9, i10, i3);
                return;
            }
            return;
        }
        int i11 = this.t;
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = this.D.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        m8Var.setWidth(i11);
        m8Var.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = P;
            if (method != null) {
                try {
                    method.invoke(m8Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            v9.n(m8Var);
        }
        m8Var.setOutsideTouchable(true);
        m8Var.setTouchInterceptor(this.H);
        if (this.z) {
            m8Var.setOverlapAnchor(this.y);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = Q;
            if (method2 != null) {
                try {
                    method2.invoke(m8Var, this.M);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            v9.m(m8Var, this.M);
        }
        m8Var.showAsDropDown(this.D, this.u, this.v, this.A);
        this.r.setSelection(-1);
        if ((!this.N || this.r.isInTouchMode()) && (wwVar = this.r) != null) {
            wwVar.setListSelectionHidden(true);
            wwVar.requestLayout();
        }
        if (this.N) {
            return;
        }
        this.K.post(this.J);
    }
}
